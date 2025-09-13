import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {

                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {

                    System.out.println("Error " + e.getMessage());
                }


                NotepadFunctions notepad = new NotepadFunctions();
                notepad.setVisible(true);
            }
        });
    }
}