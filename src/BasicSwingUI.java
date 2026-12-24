
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BasicSwingUI extends JFrame {

    private JLabel statusLabel;

    public BasicSwingUI() {
        setTitle("Basic Java Swing Application");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Create menu bar
        createMenuBar();

        // Create toolbar
        createToolBar();

        // Create navigation panel
        createNavigationPanel();

        // Create main content area
        createMainPanel();

        // Create status bar
        createStatusBar();
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem exitItem = new JMenuItem("Exit");

        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");

        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Basic Java Swing Application",
                "About",
                JOptionPane.INFORMATION_MESSAGE
            )
        );

        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void createToolBar() {
        JToolBar toolBar = new JToolBar();

        JButton newButton = new JButton("New");
        JButton saveButton = new JButton("Save");
        JButton refreshButton = new JButton("Refresh");

        newButton.addActionListener(e ->
            statusLabel.setText("New selected")
        );

        saveButton.addActionListener(e ->
            statusLabel.setText("Save selected")
        );

        refreshButton.addActionListener(e ->
            statusLabel.setText("Refresh selected")
        );

        toolBar.add(newButton);
        toolBar.add(saveButton);
        toolBar.add(refreshButton);

        add(toolBar, BorderLayout.NORTH);
    }

    private void createNavigationPanel() {
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new GridLayout(5, 1, 5, 5));
        navigationPanel.setBorder(
            BorderFactory.createTitledBorder("Navigation")
        );

        String[] options = {
            "Dashboard",
            "Customers",
            "Reports",
            "Settings",
            "Administration"
        };

        for (String option : options) {
            JButton button = new JButton(option);

            button.addActionListener(e ->
                statusLabel.setText(option + " selected")
            );

            navigationPanel.add(button);
        }

        navigationPanel.setPreferredSize(new Dimension(180, 0));

        add(navigationPanel, BorderLayout.WEST);
    }

    private void createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel heading = new JLabel(
            "Application Console",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        JTextArea content = new JTextArea();
        content.setText(
            "This is the main application workspace.\n\n" +
            "You can add tables, forms, charts, or other components here."
        );
        content.setEditable(false);
        content.setFont(new Font("Arial", Font.PLAIN, 15));
        content.setMargin(new Insets(15, 15, 15, 15));

        mainPanel.add(heading, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(content), BorderLayout.CENTER);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        add(mainPanel, BorderLayout.CENTER);
    }

    private void createStatusBar() {
        statusLabel = new JLabel("Ready");
        statusLabel.setBorder(
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );

        add(statusLabel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BasicSwingUI application = new BasicSwingUI();
            application.setVisible(true);
        });
    }
}
