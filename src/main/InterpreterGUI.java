package main;

import static main.Util.loadIcon;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.datatransfer.DataFlavor;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.AbstractAction;
import javax.swing.JCheckBoxMenuItem;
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
import javax.swing.border.LineBorder;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultCaret;
import javax.swing.text.Document;
import javax.swing.text.Highlighter;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyleContext;
import javax.swing.tree.DefaultMutableTreeNode;

import main.SchemeEvaluator.Mode;

import org.fife.ui.autocomplete.AutoCompletion;
import org.fife.ui.autocomplete.BasicCompletion;
import org.fife.ui.autocomplete.CompletionProvider;
import org.fife.ui.autocomplete.DefaultCompletionProvider;
import org.fife.ui.rsyntaxtextarea.RSyntaxTextArea;
import org.fife.ui.rsyntaxtextarea.SyntaxConstants;
import org.fife.ui.rtextarea.RTextScrollPane;

import com.alee.extended.panel.WebButtonGroup;
import com.alee.laf.WebLookAndFeel;
import com.alee.laf.button.WebButton;
import com.alee.laf.button.WebToggleButton;
import com.alee.laf.filechooser.WebFileChooser;
import com.alee.managers.tooltip.TooltipManager;
import com.alee.managers.tooltip.TooltipWay;

import datatypes.ParsedList;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;
import exceptions.SyntaxErrorException;

public class InterpreterGUI {
	Thread interpreterThread;
	InfoFrame infoFrame = new InfoFrame();
	JFrame mainFrame = new JFrame();
	JPanel mainPanel = new JPanel();
	JSplitPane horizontalPanel = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, true);
	JSplitPane verticalPanel = new JSplitPane(JSplitPane.VERTICAL_SPLIT, true);
	JMenuBar menuBar = new JMenuBar();
	JMenu fileMenu = new JMenu("File");
	JMenu codeMenu = new JMenu("Code");
	JMenu consoleMenu = new JMenu("Console");
	JMenuItem fileOpenMenuItem = new JMenuItem("Open");
	ActionListener fileOpenMenuActionListener = new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent arg0) {
			//fileChooser.showOpenDialog(mainFrame);
			

				//File file = fileChooser.getSelectedFile();
			if (fileChooser.showOpenDialog(mainFrame) == WebFileChooser.APPROVE_OPTION )
            {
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
//					e.printStackTrace();
				}

            }
		}
	};
	JMenuItem parseMenuItem = new JMenuItem("Parse");
	ActionListener parseMenuItemActionListener = new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent arg0) {
	    	ParsedList result = new SchemeList();
	    	result = schemeUtility.parse(getEditorText());
			JTree newAst = schemeUtility.convert(result);
			ast.setModel(newAst.getModel());
			expandAll(ast);
		}
	};
	JMenuItem runMenuItem = new JMenuItem("Run");
	ActionListener runMenuActionListener = new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			interpreterThread = new Thread(new Runnable() {
				
				@Override
				public void run() {
					try {
						parseMenuItem.doClick();
						schemeUtility.interpret(getEditorText());

						//schemeUtility.interpret(getEditorText());
						
					} catch (SymbolException | InvalidParameterCountException | InvalidDataTypeException | ReservedKeyWordException e1) {
						System.err.println(e1.toString());
						return;
					} catch (IndexOutOfBoundsException e2) {
						System.out.println(new SyntaxErrorException("the dark side of the force..", new Integer(0), new Integer(0)).getMessage());
						return;
					} finally {
						recreateGlobalEnvironmentTab();
						recreateStackTab();
					}

					System.out.println("Interpreted successfully...");
				}
			}, "Test");
			interpreterThread.start();
		}
	};
	JMenuItem clearEnvironmentMenuItem = new JMenuItem("Clear Environment");
	ActionListener clearEnvironmentActionListener = new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent arg0) {
			schemeUtility.resetEnvironment();
			recreateGlobalEnvironmentTab();
			recreateStackTab();
			tabPane.setSelectedIndex(1);
		}
	};
	JMenuItem clearConsoleMenuItem = new JMenuItem("Clear");
	ActionListener clearConsoleActionListener = new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
			console.setText("");
		}
	};
	JCheckBoxMenuItem debugEnabled = new JCheckBoxMenuItem("Debug");
	ItemListener debugItemListener = new ItemListener() {
		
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
	};

	WebButton run = new WebButton(loadIcon("Play Green Button.png"));
	WebButton resume = new WebButton(loadIcon("Play All.png"));
	WebButton stepForward = new WebButton(loadIcon("Play.png"));
	WebToggleButton singleStepModeButton = new WebToggleButton("Singlestep Mode");
	WebToggleButton regularModeButton = new WebToggleButton("Regular Mode");
	WebButton helpButton = new WebButton(loadIcon("Help Blue Button.png"));
	WebButtonGroup modeButtonGroup = new WebButtonGroup(true, singleStepModeButton, regularModeButton);
	//JTextPane editor = new JTextPane();
	RSyntaxTextArea editor = new RSyntaxTextArea();
	RTextScrollPane editorPane = new RTextScrollPane(editor);
	CompletionProvider provider = createCompletionProvider();
	AutoCompletion ac = new AutoCompletion(provider);
	JPanel editorMainPane = new JPanel(new GridLayout(1, 0, 10, 10));
	CaretListener editorCaretListener = new CaretListener() {
		
		@Override
		public void caretUpdate(CaretEvent arg0) {
			
			Highlighter highLiter = editor.getHighlighter();

			highLiter.removeAllHighlights();
			for (TextHighlighter h : highliters) {
				try {
					String content = getDocument().getText(0, getDocument().getLength());
					int curr = 0;
					while(curr < content.length()) {
						String rest = content.substring(curr);
						
						if(rest.startsWith(h.pattern)) {
							int from = curr;
							int to = curr + h.pattern.length();
							highLiter.addHighlight(from, to, h.highliter);
						}
						
						curr++;
					}
				} catch (Exception e) {
				}
			}
			
			List<TextHighlighter> defineHighlighters = new ArrayList<>();
			for (String key: schemeUtility.globalEnvironment.getEnv().keySet()) {
				defineHighlighters.add(new TextHighlighter(key, new Color(176,226,255)));
			}
			for (TextHighlighter h : defineHighlighters) {
				try {
					String content = getDocument().getText(0, getDocument().getLength());
					int curr = 0;
					while(curr < content.length()) {
						String rest = content.substring(curr);
						
						if(rest.startsWith(h.pattern)) {
							int from = curr;
							int to = curr + h.pattern.length();
							highLiter.addHighlight(from, to, h.highliter);
						}
						
						curr++;
					}
				} catch (Exception e) {
				}
			}
			
			try {
				String content = getDocument().getText(0, getDocument().getLength());
				BracketResult res = schemeUtility.getCorrespondingBracket(content, editor.getCaretPosition());

				highLiter.addHighlight(res.first, res.first+1, bracketHighlighter.highliter);
				highLiter.addHighlight(res.second, res.second+1, bracketHighlighter.highliter);
			} catch (Exception e) {
				// TODO: handle exception
			}
			
		}
	};
	DocumentListener editorDocumentListener = new DocumentListener() {
		
		@Override
		public void removeUpdate(DocumentEvent arg0) {
			editor.getHighlighter().removeAllHighlights();
			for (TextHighlighter h : highliters) {
				try {
					String content = getDocument().getText(0, getDocument().getLength());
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
					String content = getDocument().getText(0, getDocument().getLength());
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
		
	};
	//JScrollPane editorPane = new JScrollPane(editor, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
	JTextPane console = new JTextPane();
	JScrollPane consolePane = new JScrollPane(console);
	JTree ast = new JTree(new DefaultMutableTreeNode());
	volatile JTabbedPane tabPane = new JTabbedPane();
	volatile JTable globalEnvironmentTable = new JTable();
//	PropertyChangeListener globalEnvironmentTablePropertyListener = new PropertyChangeListener() {
//		
//		@Override
//		public void propertyChange(PropertyChangeEvent evt) {
//			System.out.println(evt);
//		}
//	};
	volatile JScrollPane globalEnvironmentPane = new JScrollPane(globalEnvironmentTable);
	volatile JTable stackTable = new JTable();
	volatile JScrollPane stackPane = new JScrollPane(stackTable);
	JScrollPane astPane = new JScrollPane(ast, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	//JFileChooser fileChooser = new JFileChooser();
	
	WebFileChooser fileChooser = new WebFileChooser("Open");
	List<TextHighlighter> highliters = new ArrayList<>();
	BracketHighlighter bracketHighlighter = new BracketHighlighter(null, new Color(255,165, 0));
	TableCellListener myTablePropertyChangeListener = new TableCellListener(globalEnvironmentTable, new AbstractAction() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			TableCellListener tcl = (TableCellListener)e.getSource();
	        System.out.println("Row   : " + tcl.getRow());
	        System.out.println("Column: " + tcl.getColumn());
	        System.out.println("Old   : " + tcl.getOldValue());
	        System.out.println("New   : " + tcl.getNewValue());
		}
	});

	SchemeUtility schemeUtility = SchemeUtility.getInstance();
	
	public InterpreterGUI() {
		schemeUtility.resetEnvironment();
		schemeUtility.evaluator.gui = this;
		ac.install(editor);

		//initializeHighlighters();
		
		mainFrame.setSize(1280, 720);
		mainFrame.setTitle("HPInterpreter for Scheme");
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.add(mainPanel);
		mainPanel.setLayout(new BorderLayout(10,10));
		mainPanel.add(menuBar, BorderLayout.PAGE_START);

		menuBar.add(fileMenu);
		menuBar.add(codeMenu);
		menuBar.add(consoleMenu);
		menuBar.add(run);
		menuBar.add(resume);
		menuBar.add(stepForward);
		stepForward.setEnabled(false);
		resume.setEnabled(false);
		menuBar.add(modeButtonGroup);
		helpButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				infoFrame.setVisible(true);
			}
		});
		menuBar.add(helpButton);
		modeButtonGroup.setButtonsDrawFocus(true);
		regularModeButton.setSelected(true);
		regularModeButton.addItemListener(new ItemListener() {
			
			@Override
			public void itemStateChanged(ItemEvent arg0) {
				if(arg0.getStateChange() == ItemEvent.SELECTED) {
					setEvaluatorMode(Mode.Regular);
				}
			}
		});
		singleStepModeButton.addItemListener(new ItemListener() {
			
			@Override
			public void itemStateChanged(ItemEvent arg0) {
				if(arg0.getStateChange() == ItemEvent.SELECTED) {
					setEvaluatorMode(Mode.SingleStep);
				}
			}
		});
		fileMenu.add(fileOpenMenuItem);
		fileOpenMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, ActionEvent.CTRL_MASK));
		fileOpenMenuItem.addActionListener(fileOpenMenuActionListener);
		fileChooser.setMultiSelectionEnabled(false);

		codeMenu.add(parseMenuItem);
		parseMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.CTRL_MASK));
		parseMenuItem.addActionListener(parseMenuItemActionListener);
		codeMenu.add(runMenuItem);
		runMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, ActionEvent.CTRL_MASK));
		runMenuItem.addActionListener(runMenuActionListener);
		debugEnabled.addItemListener(debugItemListener);
		consoleMenu.add(debugEnabled);
		consoleMenu.add(clearConsoleMenuItem);
		clearConsoleMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.ALT_MASK));
		clearConsoleMenuItem.addActionListener(clearConsoleActionListener);
		
		codeMenu.add(clearEnvironmentMenuItem);
		clearEnvironmentMenuItem.addActionListener(clearEnvironmentActionListener);

		stepForward.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				schemeUtility.evaluator.stepRequested = true;
			}
		});

		run.addActionListener(runMenuActionListener);
		resume.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				setEvaluatorMode(Mode.Regular);
			}
		});
		TooltipManager.setTooltip(run, "Run");
		TooltipManager.setTooltip(stepForward, "Step Forward");
		TooltipManager.setTooltip(resume, "Resume");
		TooltipManager.setTooltip(helpButton, "Info about everything");
		TooltipManager.setTooltip(singleStepModeButton, "Awaits a step command for every outstanding instruction");
		TooltipManager.setTooltip(regularModeButton, "Executes the script without interruption");
		TooltipManager.setTooltip(editor, "Drop script file here!", TooltipWay.up);
		tabPane.addTab("AST", astPane);
		tabPane.setPreferredSize(new Dimension(400, 400));
		recreateGlobalEnvironmentTab();
		recreateStackTab();
		tabPane.addTab("Global Env.", globalEnvironmentPane);
		editorPane.setBorder(new LineBorder(Color.black, 1));
		editorPane.setFoldIndicatorEnabled(true);
		editorMainPane.setPreferredSize(new Dimension(400, 400));
		editor.setDropTarget(new DropTarget() {
			public synchronized void drop(DropTargetDropEvent evt) {
		        try {
		            evt.acceptDrop(DnDConstants.ACTION_COPY);
		            List<File> droppedFiles = (List<File>) evt.getTransferable().getTransferData(DataFlavor.javaFileListFlavor);
		            File file = droppedFiles.get(0);
		            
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
		            
		        } catch (Exception ex) {
		            ex.printStackTrace();
		        }
		    }
		});
		//TextLineNumber tln = new TextLineNumber(editor);
		//editorPane.setRowHeaderView( tln );
		editorPane.setPreferredSize(new Dimension(400, 400));
		editorMainPane.add(editorPane);
		//editor.addCaretListener(editorCaretListener);
		getDocument().addDocumentListener(editorDocumentListener);
		//editor.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, ActionEvent.CTRL_MASK), "autoCompletion");
		//editor.getActionMap().put("autoCompletion", new AutoComplete(SchemeUtility.keywords, editor));
		
		consolePane.setPreferredSize(new Dimension(400, 200));
		consolePane.setBorder(new LineBorder(Color.black, 1));
		DefaultCaret caret = (DefaultCaret)console.getCaret();
		caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
		console.setEditable(false);
		console.setBackground(Color.BLACK);
		console.setForeground(Color.WHITE);
		final Font currFont = consolePane.getFont();
		console.setFont(new Font("Courier New", currFont.getStyle(), currFont.getSize()));
		editor.setFont(new Font("Courier New", currFont.getStyle(), currFont.getSize()));
		editor.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_LISP);
		editor.setCodeFoldingEnabled(true);
		editor.setAntiAliasingEnabled(true);
	      
		astPane.setPreferredSize(new Dimension(200, 400));
		astPane.setBorder(new LineBorder(Color.black, 1));
		
		mainPanel.add(verticalPanel);
		horizontalPanel.add(editorMainPane);
		horizontalPanel.add(tabPane);
		verticalPanel.add(horizontalPanel);
		verticalPanel.add(consolePane);
		
		
		redirectSystemStreams();
		mainFrame.setVisible(true);
	}
	
	private DefaultCompletionProvider createCompletionProvider () {
		DefaultCompletionProvider provider = new DefaultCompletionProvider();

		for (String key: schemeUtility.keywords) {
		    provider.addCompletion(new BasicCompletion(provider, key));
		}
    	return provider;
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
//		globalEnvironmentTable.addPropertyChangeListener(globalEnvironmentTablePropertyListener);
		
		tabPane.remove(globalEnvironmentPane);
		globalEnvironmentPane = new JScrollPane(globalEnvironmentTable);
		tabPane.addTab("Global Env.", globalEnvironmentPane);
		myTablePropertyChangeListener = new TableCellListener(globalEnvironmentTable, new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				TableCellListener tcl = (TableCellListener)e.getSource();
				System.out.println(tcl.getKey());
				try {
					schemeUtility.globalEnvironment.update(tcl.getKey(), schemeUtility.parse("(" + tcl.getNewValue().toString() + ")"));
					schemeUtility.debug("The value was successfully updated from " + tcl.getOldValue() + " to " + tcl.getNewValue());
				} catch (SymbolException e1) {
					System.err.println("The given value cannot be applied! Ensure the value can be interpreted!");
				}
			}
		});
	}
	
	public void recreateStackTab() {
		String[] columnNames = {"Number", "Entry"};
		List stack = schemeUtility.evaluator.stack;
		String[][] values = new String[stack.size()][2];
		
		for (int i = 0; i < stack.size(); i++) {
			values[i][0] = String.valueOf(i);
			values[i][1] = stack.get(i).toString();
		}
		stackTable = new JTable(values, columnNames);
		tabPane.remove(stackPane);
		stackPane = new JScrollPane(stackTable);
		tabPane.addTab("Stack", stackPane);
		tabPane.setSelectedIndex(2);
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
	
	private Document getDocument() {
		return editor.getDocument();
	}
	
	private String getEditorText() {
		return editor.getText();
	}
	
	private void initializeHighlighters() {
		for (String kw: SchemeUtility.keywords) {
			highliters.add(new TextHighlighter(kw, new Color(220,220,220)));
		}
	}

	private void setEvaluatorMode(Mode target) {
		schemeUtility.evaluator.mode = target;
		if (target == Mode.Regular) {
			resume.setEnabled(false);
			stepForward.setEnabled(false);
			singleStepModeButton.setSelected(false);
			regularModeButton.setSelected(true);
			schemeUtility.evaluator.stepRequested = true;
		} else if (target == Mode.SingleStep) {
			resume.setEnabled(true);
			stepForward.setEnabled(true);
			singleStepModeButton.setSelected(true);
			regularModeButton.setSelected(false);
			schemeUtility.evaluator.stepRequested = false;
		}
	}

public static void main(String[] args) {
	
	WebLookAndFeel.install();
	new InterpreterGUI();
}
}

