import javax.swing.*;
import java.awt.*;

/**
 * Simple Desktop Application
 * Contains: heading, subheading, list, checkbox group
 * Styling: light blue background, brown heading (Times New Roman, 60), dark green subheading (Comic Sans MS, 12)
 */
public class DesktopApplication extends JFrame {

    public DesktopApplication() {
        setTitle("Desktop Application");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(46, 111, 64)); // light blue

        // Main layout
        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel("MY DESKTOP APP", SwingConstants.CENTER);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 60));
        heading.setForeground(new Color(194, 30, 86)); // brown

        // Subheading
        JLabel subHeading = new JLabel("Select your preferences below:", SwingConstants.CENTER);
        subHeading.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
        subHeading.setForeground(new Color(0, 100, 0)); // dark green

        // Panel for checkboxes and list
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new GridLayout(1, 2, 10, 10));

        // Left side: List
        String[] items = {"Item 1", "Item 2", "Item 3", "Item 4"};
        JList<String> list = new JList<>(items);
        list.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(list);
        centerPanel.add(scrollPane);

        // Right side: Checkbox group
        JPanel checkboxPanel = new JPanel();
        checkboxPanel.setOpaque(false);
        checkboxPanel.setLayout(new GridLayout(4, 1));

        JCheckBox cb1 = new JCheckBox("Option A");
        JCheckBox cb2 = new JCheckBox("Option B");
        JCheckBox cb3 = new JCheckBox("Option C");
        JCheckBox cb4 = new JCheckBox("Option D");

        cb1.setOpaque(false);
        cb2.setOpaque(false);
        cb3.setOpaque(false);
        cb4.setOpaque(false);

        checkboxPanel.add(cb1);
        checkboxPanel.add(cb2);
        checkboxPanel.add(cb3);
        checkboxPanel.add(cb4);

        centerPanel.add(checkboxPanel);

        // Add components to frame
        add(heading, BorderLayout.NORTH);
        add(subHeading, BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DesktopApplication::new);
    }
}