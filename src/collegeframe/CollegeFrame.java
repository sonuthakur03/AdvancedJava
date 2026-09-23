package collegeframe;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class CollegeFrame extends JFrame {

    // Swing components used in the application
    private JSlider slider;
    private JList<String> collegeList;
    private JToggleButton toggleButton;

    // Menu components
    private JMenuBar menuBar;
    private JMenu fileMenu, editMenu, exportMenu, viewMenu;
    private JMenuItem openFile, newFile, saveFile, exitFile, cut, copy, paste;

    public CollegeFrame() {

        // Create the main panel that will contain all components
        JPanel panel = new JPanel();
        /**

         * Different types of borders that can be applied to a JPanel.
         * Uncomment any one of these to see the effect.

        // panel.setBorder(BorderFactory.createTitledBorder(
        //         null, "CollegeForm",
        //         TitledBorder.CENTER, TitledBorder.TOP));
        // panel.setBorder(BorderFactory.createLineBorder(Color.blue, 3));
        // panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        // panel.setBorder(BorderFactory.createRaisedBevelBorder());
        // panel.setBorder(BorderFactory.createLoweredBevelBorder());
        // panel.setBorder(BorderFactory.createEtchedBorder());
        // panel.setBorder(BorderFactory.createDashedBorder(Color.blue, 3, 5));
        */

        // Null layout allows us to manually set the position and size of components
        panel.setLayout(null);

        // -------------------- JSlider --------------------

        // Create a slider with minimum 0, maximum 100 and initial value 50
        slider = new JSlider(0, 100, 50);

        // Display numerical labels below the slider
        slider.setPaintLabels(true);

        // Display tick marks on the slider
        slider.setPaintTicks(true);

        // Add a major tick after every 20 units
        slider.setMajorTickSpacing(20);

        // Set the position and size: x, y, width, height
        slider.setBounds(100, 100, 120, 80);

        // Add the slider to the main panel
        panel.add(slider);

        // -------------------- JList --------------------

        // Array containing the names of colleges
        String[] collegeName = {
                "CAB",
                "Swoyambhu",
                "Patan",
                "Aschol"
        };

        // Create a JList using the college names
        collegeList = new JList<>(collegeName);

        // Set the position and size of the list
        collegeList.setBounds(100, 200, 120, 80);

        // Add the list to the panel
        panel.add(collegeList);

        // -------------------- JToggleButton --------------------

        // Create a toggle button for Dark Mode
        toggleButton = new JToggleButton("DarkMode");

        // Set the position and size of the button
        toggleButton.setBounds(100, 300, 120, 50);

        // Add the toggle button to the panel
        panel.add(toggleButton);

        // ==================== MENU BAR ====================

        // Create the menu bar
        menuBar = new JMenuBar();

        // -------------------- File Menu --------------------

        // Create the File menu
        fileMenu = new JMenu("File");

        // Set mnemonic so Alt + F opens the File menu
        fileMenu.setMnemonic(KeyEvent.VK_F);

        // Create File menu items
        openFile = new JMenuItem("Open");
        newFile = new JMenuItem("New");
        saveFile = new JMenuItem("Save");
        exitFile = new JMenuItem("Exit");

        // -------------------- Export Submenu --------------------

        // Create an Export submenu inside the File menu
        exportMenu = new JMenu("Export");

        // Create export options
        JMenuItem pdfFile = new JMenuItem("PDF Export");
        JMenuItem csvFile = new JMenuItem("CSV Export");

        // Add export options to the Export submenu
        exportMenu.add(pdfFile);
        exportMenu.add(csvFile);

        // Add File menu items
        fileMenu.add(openFile);
        fileMenu.add(newFile);
        fileMenu.add(saveFile);

        // Add Export submenu to File menu
        fileMenu.add(exportMenu);

        // Add Ctrl + S keyboard shortcut to Save
        saveFile.setAccelerator(
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_S,
                        InputEvent.CTRL_DOWN_MASK
                )
        );

        // Add a separator line before the Exit option
        fileMenu.addSeparator();

        // Add Exit option
        fileMenu.add(exitFile);

        // -------------------- Edit Menu --------------------

        // Create Edit menu items
        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");

        // Create the Edit menu
        editMenu = new JMenu("Edit");

        // Set mnemonic so Alt + E opens the Edit menu
        editMenu.setMnemonic(KeyEvent.VK_E);

        // Add editing options
        editMenu.add(copy);
        editMenu.add(cut);
        editMenu.add(paste);

        // -------------------- View Menu --------------------

        // Create the View menu
        viewMenu = new JMenu("View");

        // Set mnemonic so Alt + V opens the View menu
        viewMenu.setMnemonic(KeyEvent.VK_V);

        // Create radio button menu items for theme selection
        JRadioButtonMenuItem lightModeRadio =
                new JRadioButtonMenuItem("Light Mode");

        JRadioButtonMenuItem darkModeRadio =
                new JRadioButtonMenuItem("Dark Mode");

        // ButtonGroup allows only one radio option to be selected at a time
        ButtonGroup group = new ButtonGroup();

        group.add(lightModeRadio);
        group.add(darkModeRadio);

        // Add theme options to View menu
        viewMenu.add(lightModeRadio);
        viewMenu.add(darkModeRadio);

        // -------------------- Add Menus to Menu Bar --------------------

        // Add File, Edit and View menus to the menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(viewMenu);

        // Attach the menu bar to the JFrame
        setJMenuBar(menuBar);

        /**
        // Display a message dialog to inform the user that the data has been saved
        // JOptionPane.showMessageDialog(null, "Data is saved", "Message", JOptionPane.INFORMATION_MESSAGE);

        // Enter name using dialog box
        // JOptionPane.showInputDialog("Enter your name: ");

        // Display a message using confirmation dialog
        // JOptionPane.showConfirmDialog(null, "Do you want to save?","Save", JOptionPane.YES_NO_OPTION);

        // Display a dialog box that allows the user to choose one subject from the given options
        // String options[] = {"Java", "DSA","Network"};
        // JOptionPane.showOptionDialog(null,"Choose one subject", "My Subject" ,JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options,options[1] );

        // Display a file chooser to choose a file from device
        // JFileChooser filechooser = new JFileChooser();
        // filechooser.showOpenDialog(null);
         */

        // Display a choose to choose a color with JColorChooser
        // TODO : Color chooser hernu xa
        JColorChooser colorChooser = new JColorChooser();

        // Add the main panel to the JFrame
        add(panel);

        // ==================== FRAME SETTINGS ====================

        // Set the title of the window
        setTitle("collegeframe");

        // Set window size: width = 300, height = 500
        setSize(300, 500);

        // Prevent the user from resizing the window
        setResizable(false);

        // Position the window at the center of the screen
        setLocationRelativeTo(null);

        // Close the application when the window is closed
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Make the window visible
        setVisible(true);
    }

    public static void main(String[] args) {

        // Start the Swing GUI on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> new CollegeFrame());
    }
}