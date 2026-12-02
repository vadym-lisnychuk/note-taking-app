import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.*;

public class MainWindow extends JFrame
{
    // Default Values
    private static final int windowWidth = 1000;
    private static final int windowHeight = 600;
    private static final String windowTitle = "Note Taking App by Group 5 SWE 3133";
    
    // Main window components
    private JPanel mainPanel;
    private JPanel sideBarPanel;
    private JTextArea textArea;

    private JList SideList;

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
        mainPanel.setBackground(Color.DARK_GRAY);
        
        // sidebar and its properties
        sideBarPanel = new JPanel();
        sideBarPanel.setPreferredSize(new Dimension(185, 600));
        sideBarPanel.setBackground(Color.LIGHT_GRAY);

        
        // adding everything together
        this.add(mainPanel, BorderLayout.CENTER);
        this.add(sideBarPanel, BorderLayout.WEST);
        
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

    public void setSideList(){
        
    }
}