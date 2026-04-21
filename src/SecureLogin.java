import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SecureLogin extends JFrame implements ActionListener {
    
    // Components
    private JLabel usernameLabel, passwordLabel, titleLabel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton applyButton, resetButton, quitButton;
    private JTextField outputUsernameField, outputPasswordField;
    private JPanel mainPanel, inputPanel, outputPanel, buttonPanel;
    
    // Colors
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color WARNING_COLOR = new Color(241, 196, 15);
    private final Color BG_COLOR = new Color(236, 240, 241);
    private final Color PANEL_BG = Color.WHITE;
    
    public SecureLogin() {
        // Setup JFrame
        setTitle("Secure Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 580);
        setLocationRelativeTo(null);
        
        // Main panel
        mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(BG_COLOR);
        
        // Create panels
        JPanel titlePanel = createTitlePanel();
        inputPanel = createInputPanel();
        outputPanel = createOutputPanel();
        buttonPanel = createButtonPanel();
        
        // Assemble
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(inputPanel, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);
        bottomPanel.add(outputPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        add(mainPanel);
        
        setVisible(true);
    }
    
    private JPanel createTitlePanel() {
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BorderLayout());
        
        titleLabel = new JLabel("🔐 SECURE LOGIN SYSTEM", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 24));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        JLabel subtitleLabel = new JLabel("Please enter your credentials", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Dialog", Font.PLAIN, 12));
        subtitleLabel.setForeground(Color.GRAY);
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        titlePanel.add(textPanel, BorderLayout.CENTER);
        
        return titlePanel;
    }
    
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(PANEL_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(15),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        usernameLabel = new JLabel("👤 Username:");
        usernameLabel.setFont(new Font("Dialog", Font.BOLD, 14));
        usernameLabel.setForeground(PRIMARY_COLOR);
        panel.add(usernameLabel, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        usernameField = new JTextField(15);
        usernameField.setFont(new Font("Dialog", Font.PLAIN, 14));
        usernameField.setBorder(createStyledBorder());
        usernameField.setPreferredSize(new Dimension(200, 35));
        panel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        passwordLabel = new JLabel("🔒 Password:");
        passwordLabel.setFont(new Font("Dialog", Font.BOLD, 14));
        passwordLabel.setForeground(PRIMARY_COLOR);
        panel.add(passwordLabel, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.7;
        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Dialog", Font.PLAIN, 14));
        passwordField.setBorder(createStyledBorder());
        passwordField.setPreferredSize(new Dimension(200, 35));
        panel.add(passwordField, gbc);
        
        return panel;
    }
    
    private JPanel createOutputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 248, 250));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                "📋 Entered Information",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Dialog", Font.BOLD, 12),
                PRIMARY_COLOR
            ),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Output Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        JLabel outUserLabel = new JLabel("Username:");
        outUserLabel.setFont(new Font("Dialog", Font.BOLD, 13));
        outUserLabel.setForeground(new Color(85, 85, 85));
        panel.add(outUserLabel, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        outputUsernameField = new JTextField();
        outputUsernameField.setEditable(false);
        outputUsernameField.setFont(new Font("Dialog", Font.PLAIN, 13));
        outputUsernameField.setBackground(Color.WHITE);
        outputUsernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panel.add(outputUsernameField, gbc);
        
        // Output Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JLabel outPassLabel = new JLabel("Password:");
        outPassLabel.setFont(new Font("Dialog", Font.BOLD, 13));
        outPassLabel.setForeground(new Color(85, 85, 85));
        panel.add(outPassLabel, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.7;
        outputPasswordField = new JTextField();
        outputPasswordField.setEditable(false);
        outputPasswordField.setFont(new Font("Dialog", Font.PLAIN, 13));
        outputPasswordField.setBackground(Color.WHITE);
        outputPasswordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panel.add(outputPasswordField, gbc);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        // Apply Button
        applyButton = createStyledButton("✓ APPLY", SUCCESS_COLOR);
        applyButton.setPreferredSize(new Dimension(120, 40));
        applyButton.addActionListener(this);
        
        // Reset Button
        resetButton = createStyledButton("⟳ RESET", WARNING_COLOR);
        resetButton.setPreferredSize(new Dimension(120, 40));
        resetButton.addActionListener(this);
        
        // Quit Button
        quitButton = createStyledButton("✗ QUIT", DANGER_COLOR);
        quitButton.setPreferredSize(new Dimension(120, 40));
        quitButton.addActionListener(this);
        
        panel.add(applyButton);
        panel.add(resetButton);
        panel.add(quitButton);
        
        return panel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(bgColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(bgColor.brighter());
                } else {
                    g2.setColor(bgColor);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        
        button.setFont(new Font("Dialog", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private Border createStyledBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == applyButton) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            
            outputUsernameField.setText(username);
            outputPasswordField.setText(password);
            
            if (!username.isEmpty() && !password.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "✅ Login information saved successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } else if (e.getSource() == resetButton) {
            usernameField.setText("");
            passwordField.setText("");
            outputUsernameField.setText("");
            outputPasswordField.setText("");
            usernameField.requestFocus();
            
            JOptionPane.showMessageDialog(this, 
                "🔄 All fields have been cleared!", 
                "Reset Complete", 
                JOptionPane.PLAIN_MESSAGE);
            
        } else if (e.getSource() == quitButton) {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }
    
    // Custom rounded border class
    class RoundedBorder implements Border {
        private int radius;
        
        RoundedBorder(int radius) {
            this.radius = radius;
        }
        
        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius+1, this.radius+1, this.radius+2, this.radius);
        }
        
        public boolean isBorderOpaque() {
            return true;
        }
        
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(200, 200, 200));
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("🚀 Starting Secure Login Application...");
        
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new SecureLogin();
        });
    }
}