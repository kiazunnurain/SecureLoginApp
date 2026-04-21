public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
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
    

if (!username.isEmpty() && !password.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "✅ Login information saved successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }



             // Show reset confirmation
            JOptionPane.showMessageDialog(this, 
                "🔄 All fields have been cleared!", 
                "Reset Complete", 
                JOptionPane.PLAIN_MESSAGE);

int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );