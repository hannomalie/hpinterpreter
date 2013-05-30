package main;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.beans.PropertyChangeListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.swing.Action;
import javax.swing.JCheckBox;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextPane;
import javax.swing.JTree;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.LineBorder;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultCaret;
import javax.swing.text.Document;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyleContext;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;

import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;
import exceptions.SyntaxErrorException;

public class InterpreterGUI {
	JFrame mainFrame = new JFrame();
	JPanel mainPanel = new JPanel();
	JMenuBar menuBar = new JMenuBar();
	JMenu fileMenu = new JMenu("File");
	JMenu codeMenu = new JMenu("Code");
	JMenu consoleMenu = new JMenu("Console");
	JMenuItem fileOpenMenuItem = new JMenuItem("Open");
	JMenuItem parseMenuItem = new JMenuItem("Parse");
	JMenuItem runMenuItem = new JMenuItem("Run");
	JMenuItem clearEnvironmentMenuItem = new JMenuItem("Clear Environment");
	JMenuItem clearConsoleMenuItem = new JMenuItem("Clear");
	JCheckBoxMenuItem debugEnabled = new JCheckBoxMenuItem("Debug");
	JTextPane editor = new JTextPane();
	JPanel editorMainPane = new JPanel(new GridLayout(1, 0, 10, 10));
	JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
	JScrollPane editorPane = new JScrollPane(editor, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
	JTextPane console = new JTextPane();
	JScrollPane consolePane = new JScrollPane(console);
	JTree ast = new JTree(new DefaultMutableTreeNode());
	JTabbedPane tapPane = new JTabbedPane();
	JTable globalEnvironmentTable = new JTable();
	JScrollPane astPane = new JScrollPane(ast, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	JFileChooser fileChooser = new JFileChooser();
	List<TextHighlighter> highliters = new ArrayList<>();
	BracketHighlighter bracketHighlighter = new BracketHighlighter(null, Color.LIGHT_GRAY);

	SchemeUtility schemeUtility = SchemeUtility.getInstance();
	
	public InterpreterGUI() {
		schemeUtility.resetEnvironment();

		tapPane.addTab("AST", astPane);
		tapPane.addTab("Global Env.", globalEnvironmentTable);

		for (String kw: SchemeUtility.keywords) {
			highliters.add(new TextHighlighter(kw, Color.LIGHT_GRAY));
		}
		
		mainFrame.setSize(800, 600);
		mainFrame.setTitle("HPInterpreter for Scheme");
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.add(mainPanel);
		mainPanel.setLayout(new BorderLayout(10,10));
		mainPanel.add(menuBar, BorderLayout.PAGE_START);

		menuBar.add(fileMenu);
		menuBar.add(codeMenu);
		menuBar.add(consoleMenu);
		fileMenu.add(fileOpenMenuItem);
		fileOpenMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, ActionEvent.CTRL_MASK));
		fileOpenMenuItem.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				fileChooser.showOpenDialog(mainFrame);
				

					File file = fileChooser.getSelectedFile();

					BufferedReader br;
					try {
						br = new BufferedReader(new FileReader(file.getPath()));
						StringBuilder sb = new StringBuilder();
						String line = br.readLine();
						while (line != null) {
						    sb.append(line);
						    sb.append("\n");
				            line = br.readLine();
						}
						String script = sb.toString();
						editor.setText(script);
						br.close();
					} catch (IOException e) {
						// TODO Auto-generated catch block
//						e.printStackTrace();
					}
					
			}
		});

		codeMenu.add(parseMenuItem);
		parseMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.CTRL_MASK));
		parseMenuItem.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
		    	SchemeList result = new SchemeList();
		    	result = schemeUtility.parse(editor.getText());
				JTree newAst = schemeUtility.convert(result);
				ast.setModel(newAst.getModel());
				expandAll(ast);
			}
		});
		codeMenu.add(runMenuItem);
		runMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, ActionEvent.CTRL_MASK));
		runMenuItem.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					schemeUtility.interpret(editor.getText());
					
					recreateGlobalEnvironmentTab();
					tapPane.setSelectedIndex(1);
				} catch (SymbolException | InvalidParameterCountException | InvalidDataTypeException | ReservedKeyWordException e1) {
					System.err.println(e1.toString());
					return;
				} catch (IndexOutOfBoundsException e2) {
					System.out.println(new SyntaxErrorException("the dark side of the force..", new Integer(0)).getMessage());
					return;
				}
				System.out.println("Interpreted successfully...");
			}
		});
		debugEnabled.addItemListener(new ItemListener() {
			
			@Override
			public void itemStateChanged(ItemEvent e) {
				if(e.getStateChange() == ItemEvent.SELECTED) {
					schemeUtility.setDebug(true);
					System.out.println("Debug enabled...");
				} else {
					schemeUtility.setDebug(false);
					System.out.println("Debug disabled...");
				}
			}
		});
		consoleMenu.add(debugEnabled);
		consoleMenu.add(clearConsoleMenuItem);
		clearConsoleMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.ALT_MASK));
		clearConsoleMenuItem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				console.setText("");
			}
		});
		
		codeMenu.add(clearEnvironmentMenuItem);
		clearEnvironmentMenuItem.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				schemeUtility.resetEnvironment();
				recreateGlobalEnvironmentTab();
				tapPane.setSelectedIndex(1);
			}
		});
		
		editorPane.setBorder(new LineBorder(Color.black, 1));
		editorMainPane.setPreferredSize(new Dimension(400, 400));
		TextLineNumber tln = new TextLineNumber(editor);
		editorPane.setRowHeaderView( tln );
		editorMainPane.add(editorPane);
		editor.addCaretListener(new CaretListener() {
			
			@Override
			public void caretUpdate(CaretEvent arg0) {

				editor.getHighlighter().removeAllHighlights();
				for (TextHighlighter h : highliters) {
					try {
						String content = editor.getDocument().getText(0, editor.getDocument().getLength());
						int curr = 0;
						while(curr < content.length()) {
							String rest = content.substring(curr);
							
							if(rest.startsWith(h.pattern)) {
								int from = curr;
								int to = curr + h.pattern.length();
								editor.getHighlighter().addHighlight(from, to, h.highliter);
							}
							
							curr++;
						}
					} catch (Exception e) {
					}
				}
				try {
					String content = editor.getDocument().getText(0, editor.getDocument().getLength());
					BracketResult res = schemeUtility.getCorrespondingBracket(content, editor.getCaretPosition());

					editor.getHighlighter().addHighlight(res.first, res.first+1, bracketHighlighter.highliter);
					editor.getHighlighter().addHighlight(res.second, res.second+1, bracketHighlighter.highliter);
				} catch (Exception e) {
					// TODO: handle exception
				}
				
			}
		});
		editor.getDocument().addDocumentListener(new DocumentListener() {
			
			@Override
			public void removeUpdate(DocumentEvent arg0) {
				editor.getHighlighter().removeAllHighlights();
				for (TextHighlighter h : highliters) {
					try {
						String content = editor.getDocument().getText(0, editor.getDocument().getLength());
						int curr = 0;
						while(curr < content.length()) {
							String rest = content.substring(curr);
							
							if(rest.startsWith(h.pattern)) {
								int from = curr;
								int to = curr + h.pattern.length();
								editor.getHighlighter().addHighlight(from, to, h.highliter);
							}
							
							curr++;
						}
					} catch (Exception e) {
					}
				}
			}
			
			@Override
			public void insertUpdate(DocumentEvent arg0) {
				editor.getHighlighter().removeAllHighlights();
				for (TextHighlighter h : highliters) {
					try {
						String content = editor.getDocument().getText(0, editor.getDocument().getLength());
						int curr = 0;
						while(curr < content.length()) {
							String rest = content.substring(curr);
							
							if(rest.startsWith(h.pattern)) {
								int from = curr;
								int to = curr + h.pattern.length();
								editor.getHighlighter().addHighlight(from, to, h.highliter);
							}
							
							curr++;
						}
					} catch (Exception e) {
					}
				}
			}
			
			@Override
			public void changedUpdate(DocumentEvent arg0) {
				
			}
			
		});
		editor.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, ActionEvent.CTRL_MASK), "autoCompletion");
		editor.getActionMap().put("autoCompletion", new AutoComplete(SchemeUtility.keywords, editor));
		
		consolePane.setPreferredSize(new Dimension(400, 200));
		consolePane.setBorder(new LineBorder(Color.black, 1));
		DefaultCaret caret = (DefaultCaret)console.getCaret();
		caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
		console.setEditable(false);
		
		astPane.setPreferredSize(new Dimension(200, 400));
		astPane.setBorder(new LineBorder(Color.black, 1));
		
		mainPanel.add(consolePane, BorderLayout.PAGE_END);
		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, true);
		splitPane.add(editorMainPane);
		splitPane.add(tapPane);
		mainPanel.add(splitPane);
		//mainPanel.add(editorMainPane, BorderLayout.CENTER);
		//mainPanel.add(astPane, BorderLayout.LINE_END);
		//mainPanel.add(tapPane, BorderLayout.LINE_END);
		redirectSystemStreams();
		mainFrame.setVisible(true);
		

	}
	
	private void recreateGlobalEnvironmentTab() {
		String[] columnNames = {"Key", "Value"};
		Map<String, SchemeExpression> env = schemeUtility.globalEnvironment.getEnv();
		List<String> keys = new ArrayList<String>(env.keySet());
		List<SchemeExpression> expressions = new ArrayList<SchemeExpression>(env.values());
		String[][] values = new String[keys.size()][2];
		
		for (int i = 0; i < keys.size(); i++) {
			values[i][0] = keys.get(i);
			values[i][1] = expressions.get(i).toString();
		}
		
		globalEnvironmentTable = new JTable(values, columnNames);
		globalEnvironmentTable.setEnabled(false);
		tapPane.remove(1);
		tapPane.addTab("Global Env.", new JScrollPane(globalEnvironmentTable));
	}
	
	private void redirectSystemStreams() {
		  OutputStream out = new OutputStream() {
			  StyleContext sc = StyleContext.getDefaultStyleContext();
			    javax.swing.text.AttributeSet aset = sc.addAttribute(SimpleAttributeSet.EMPTY, StyleConstants.Foreground, Color.GREEN);

			    
			    @Override
			    public void write(int b) throws IOException {

			    	Document doc = console.getDocument();
			    	try {
						doc.insertString(doc.getLength(), String.valueOf((char) b), aset);
					} catch (BadLocationException e) {
						e.printStackTrace();
					}
			    }
			 
			    @Override
			    public void write(byte[] b, int off, int len) throws IOException {
			    	Document doc = console.getDocument();
			    	try {
						doc.insertString(doc.getLength(), new String(b, off, len), aset);
					} catch (BadLocationException e) {
						e.printStackTrace();
					}
			    }
			 
			    @Override
			    public void write(byte[] b) throws IOException {
			      write(b, 0, b.length);
			    }
			  };
		  
		  OutputStream outErr = new OutputStream() {
			  StyleContext sc = StyleContext.getDefaultStyleContext();
			    javax.swing.text.AttributeSet aset = sc.addAttribute(SimpleAttributeSet.EMPTY, StyleConstants.Foreground, Color.RED);

			    
			    @Override
			    public void write(int b) throws IOException {
			    	Document doc = console.getDocument();
			    	try {
						doc.insertString(doc.getLength(), String.valueOf((char) b), aset);
					} catch (BadLocationException e) {
						e.printStackTrace();
					}
			    }
			 
			    @Override
			    public void write(byte[] b, int off, int len) throws IOException {
			    	Document doc = console.getDocument();
			    	try {
						doc.insertString(doc.getLength(), new String(b, off, len), aset);
					} catch (BadLocationException e) {
						e.printStackTrace();
					}
			    }
			 
			    @Override
			    public void write(byte[] b) throws IOException {
			      write(b, 0, b.length);
			    }
			  };
		  		 
		  System.setOut(new PrintStream(out, true));
		  System.setErr(new PrintStream(outErr, true));
		}
	
private void expandAll(JTree target) {
	for (int i = 0; i < target.getRowCount(); i++) {
		target.expandRow(i);
	}
}

public boolean isDebug() {
	return debugEnabled.getState();
}

public static void main(String[] args) {
	try {
		UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
	} catch (InstantiationException e) {
		e.printStackTrace();
	} catch (IllegalAccessException e) {
		e.printStackTrace();
	} catch (UnsupportedLookAndFeelException e) {
		e.printStackTrace();
	}
	new InterpreterGUI();
}
}

