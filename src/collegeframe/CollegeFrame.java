package collegeframe;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class CollegeFrame extends JFrame {

    private JSlider slider;
    private JList<String> collegeList;
    private JToggleButton toggleButton;
    private JMenuBar menuBar;
    private JMenu fileMenu,editMenu,exportMenu, viewMenu;
    private JMenuItem openFile,newFile,saveFile,exitFile, cut, copy, paste;

    public CollegeFrame() {

        JPanel panel = new JPanel();
//        panel.setBorder(BorderFactory.createTitledBorder(null,"CollegeForm", TitledBorder.CENTER, TitledBorder.TOP));
//        panel.setBorder(BorderFactory.createLineBorder(Color.blue, 3));
//        panel.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
//        panel.setBorder(BorderFactory.createRaisedBevelBorder());
//        panel.setBorder(BorderFactory.createLoweredBevelBorder());
//        panel.setBorder(BorderFactory.createEtchedBorder());
//        panel.setBorder(BorderFactory.createDashedBorder(Color.blue,3, 5));



        panel.setLayout(null);

        slider = new JSlider(0, 100, 50);
        slider.setPaintLabels(true);
        slider.setPaintTicks(true);
        slider.setMajorTickSpacing(20);
        slider.setBounds(100, 100, 120, 80);
        panel.add(slider);

        String[] collegeName = {
                "CAB",
                "Swoyambhu",
                "Patan",
                "Aschol"
        };

        collegeList = new JList<>(collegeName);
        collegeList.setBounds(100, 200, 120, 80);
        panel.add(collegeList);

        toggleButton = new JToggleButton("DarkMode");
        toggleButton.setBounds(100, 300, 120, 50);
        panel.add(toggleButton);

        menuBar = new JMenuBar();
        fileMenu =  new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F); // alt + F

        openFile = new JMenuItem("Open");
        newFile = new JMenuItem("New");
        saveFile = new JMenuItem("Save");
        exitFile = new JMenuItem("Exit");

        exportMenu = new JMenu("Export");
        JMenuItem pdfFile = new JMenuItem("PDF Export");
        JMenuItem csvFile = new JMenuItem("CSV Export");
        exportMenu.add(pdfFile);
        exportMenu.add(csvFile);
        fileMenu.add(openFile);
        fileMenu.add(newFile);
        fileMenu.add(saveFile);
        fileMenu.add(exportMenu);
        saveFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        fileMenu.addSeparator();
        fileMenu.add(exitFile);

        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");
        editMenu = new JMenu("Edit");
        editMenu.setMnemonic(KeyEvent.VK_E); // alt + E
        editMenu.add(copy);
        editMenu.add(cut);
        editMenu.add(paste);

        viewMenu = new JMenu("View");
        viewMenu.setMnemonic(KeyEvent.VK_V); // alt + v
        JRadioButtonMenuItem lightModeRadio =  new JRadioButtonMenuItem("Light Moode");
        JRadioButtonMenuItem darkModeRadio =  new JRadioButtonMenuItem("Dark Moode");
        ButtonGroup group = new ButtonGroup();
        group.add(lightModeRadio);
        group.add(darkModeRadio);
        viewMenu.add(lightModeRadio);
        viewMenu.add(darkModeRadio);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(viewMenu);

        setJMenuBar(menuBar);

        add(panel);

        setTitle("collegeframe");
        setSize(300, 500);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CollegeFrame());
    }
}