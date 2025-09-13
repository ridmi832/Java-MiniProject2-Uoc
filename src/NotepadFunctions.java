import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NotepadFunctions extends JFrame {

    private JTextArea textArea;
    private java.io.File currentFile;

    public NotepadFunctions() {

        setTitle("Notepad");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Create text area with scroll
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);

        // Create menu bar
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        newItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setText("");
                currentFile = null; // Reset current file
                setTitle("Notepad - Untitled"); // Update window title
            }
        });
        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(NotepadFunctions.this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    try {
                        currentFile = fileChooser.getSelectedFile(); // Store the current file
                        java.util.Scanner scanner = new java.util.Scanner(currentFile);
                        StringBuilder content = new StringBuilder();
                        while (scanner.hasNextLine()) {
                            content.append(scanner.nextLine());
                            if (scanner.hasNextLine()) {
                                content.append("\n");
                            }
                        }
                        scanner.close();
                        textArea.setText(content.toString());
                        setTitle("Notepad - " + currentFile.getName()); // Update window title
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(NotepadFunctions.this,
                                "Error opening file: " + ex.getMessage());
                    }
                }
            }
        });
        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentFile == null) {
                    // If no file is currently open, act like Save As
                    JFileChooser fileChooser = new JFileChooser();
                    int result = fileChooser.showSaveDialog(NotepadFunctions.this);
                    if (result == JFileChooser.APPROVE_OPTION) {
                        currentFile = fileChooser.getSelectedFile();
                        // Add .txt extension if not present
                        String fileName = currentFile.getName();
                        if (!fileName.contains(".")) {
                            currentFile = new java.io.File(currentFile.getPath() + ".txt");
                        }
                    } else {
                        return; // User cancelled
                    }
                }

                // Save to current file (no dialog shown if file already exists)
                try {
                    java.io.FileWriter writer = new java.io.FileWriter(currentFile);
                    writer.write(textArea.getText());
                    writer.close();
                    setTitle("Notepad - " + currentFile.getName());
                    // Don't show success message for regular save - just like real Notepad
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(NotepadFunctions.this,
                            "Error saving file: " + ex.getMessage());
                }
            }
        });

        JMenuItem saveAsItem = new JMenuItem("Save As");
        saveAsItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                // Set current directory to where current file is, if exists
                if (currentFile != null) {
                    fileChooser.setCurrentDirectory(currentFile.getParentFile());
                }
                int result = fileChooser.showSaveDialog(NotepadFunctions.this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    try {
                        java.io.File file = fileChooser.getSelectedFile();
                        // Add .txt extension if not present
                        String fileName = file.getName();
                        if (!fileName.contains(".")) {
                            file = new java.io.File(file.getPath() + ".txt");
                        }
                        java.io.FileWriter writer = new java.io.FileWriter(file);
                        writer.write(textArea.getText());
                        writer.close();
                        currentFile = file; // Update current file reference
                        setTitle("Notepad - " + currentFile.getName());
                        JOptionPane.showMessageDialog(NotepadFunctions.this,
                                "File saved as: " + file.getName());
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(NotepadFunctions.this,
                                "Error saving file: " + ex.getMessage());
                    }
                }
            }
        });

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator(); // Add a line separator
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator(); // Add another line separator
        fileMenu.add(exitItem);

        // Edit Menu - Cut, Copy, Paste
        JMenu editMenu = new JMenu("Edit");

        JMenuItem cutItem = new JMenuItem("Cut");
        cutItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.cut();
            }
        });

        JMenuItem copyItem = new JMenuItem("Copy");
        copyItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.copy();
            }
        });

        JMenuItem pasteItem = new JMenuItem("Paste");
        pasteItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.paste();
            }
        });

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                        NotepadFunctions.this,
                        "Notepad Application\nMade by: G.P. Ridmika Hemachandra\nStudent ID: 2022s19648",
                        "About Notepad",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
        helpMenu.add(aboutItem);

        //  Font and Color chooser
        JMenu formatMenu = new JMenu("Style");

        JMenuItem fontItem = new JMenuItem("Font");
        fontItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Simple font chooser - just a few options
                String[] fontOptions = {"Arial", "Times New Roman", "Courier New", "Comic Sans MS"};
                String selectedFont = (String) JOptionPane.showInputDialog(
                        NotepadFunctions.this,
                        "Select a font:",
                        "Font Chooser",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        fontOptions,
                        "Arial"
                );

                if (selectedFont != null) {
                    Font currentFont = textArea.getFont();
                    Font newFont = new Font(selectedFont, Font.PLAIN, currentFont.getSize());
                    textArea.setFont(newFont);
                }
            }
        });

        JMenuItem colorItem = new JMenuItem("Text Color");
        colorItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Color newColor = JColorChooser.showDialog(
                        NotepadFunctions.this,
                        "Choose text color",
                        textArea.getForeground()
                );
                if (newColor != null) {
                    textArea.setForeground(newColor);
                }
            }
        });

        formatMenu.add(fontItem);
        formatMenu.add(colorItem);

        // Add all menus to the menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);
        menuBar.add(formatMenu);

        setJMenuBar(menuBar);

        // Center the window on screen
        setLocationRelativeTo(null);
    }
}