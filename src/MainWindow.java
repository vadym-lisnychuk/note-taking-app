import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.util.List;

import javax.swing.*;

public class MainWindow extends JFrame
{
    // Default Values
    private static final int windowWidth = 1000;
    private static final int windowHeight = 600;
    private static final String windowTitle = "Note Taking App by Group 5 SWE 3133";
    
    // Main window components
    private JPanel mainPanel;
    private MainWindowSidebarList sidebarPanel;
    private JTextArea textArea;

    MainWindow() {
        // setting window size, title, other default properties
        this.setSize(windowWidth, windowHeight);
        this.setLocationRelativeTo(null);
        this.setTitle(windowTitle);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);      
        this.setLayout(new BorderLayout());
        
        textArea = new JTextArea();
        textArea.setPreferredSize(new Dimension(800, 600));

        // part of the main window that is responsible for text area segment
        mainPanel = new JPanel();
        mainPanel.setPreferredSize(new Dimension(800, 600));
        mainPanel.add(textArea);
        mainPanel.setBackground(Color.WHITE);
        

        
        // adding everything together
        this.add(mainPanel, BorderLayout.CENTER);
        
        // IMPORTRANT TO KEEP THE LAST
        this.setVisible(true);
    }
    
    // View method for getting text
    public String getTextAreaContent() {
        return textArea.getText();
    }

    public void setTextAreaContent(String text){
        textArea.setText(text);
    }

    public void setSidebarList(MainWindowSidebarList sb){
        sidebarPanel = sb;
        this.add(sidebarPanel, BorderLayout.WEST);
    }

    public void updateSidebar(List<Note> l){
        sidebarPanel.updateSidebar(l);
    }
}