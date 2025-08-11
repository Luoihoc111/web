package Loginform;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class LoginForm extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JButton loginButton;
    private JButton resetButton;
    private JLabel statusLabel;
    
    // Dữ liệu mẫu cho demo - trong thực tế sẽ kết nối database
    private Map<String, UserAccount> userDatabase;
    
    public LoginForm() {
        initializeUserDatabase();
        setupUI();
    }
    
    private void initializeUserDatabase() {
        userDatabase = new HashMap<>();
        // Dữ liệu mẫu
        userDatabase.put("director", new UserAccount("director", "123456", "Giam doc", "Nguyễn Văn A"));
        userDatabase.put("manager1", new UserAccount("manager1", "123456", "Trưởng phòng", "Trần Thị B"));
        userDatabase.put("deputy1", new UserAccount("deputy1", "123456", "Phó phòng", "Lê Văn C"));
        userDatabase.put("employee1", new UserAccount("employee1", "123456", "Nhân viên", "Phạm Thị D"));
        userDatabase.put("employee2", new UserAccount("employee2", "123456", "Nhân viên", "Hoàng Văn E"));
    }
    
    private void setupUI() {
        setTitle("Hệ Thống Quản Lý Dự Án - Đăng Nhập");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel chính
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245));
        
        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        
        // Form Panel
        JPanel formPanel = createFormPanel();
        
        // Button Panel
        JPanel buttonPanel = createButtonPanel();
        
        // Status Panel
        JPanel statusPanel = createStatusPanel();
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Set focus vào username field
        SwingUtilities.invokeLater(() -> usernameField.requestFocus());
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 73, 94));
        headerPanel.setPreferredSize(new Dimension(0, 80));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("HỆ THỐNG QUẢN LÝ DỰ ÁN");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel subtitleLabel = new JLabel("Đăng nhập để truy cập hệ thống");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(189, 195, 199));
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setBackground(new Color(52, 73, 94));
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);
        
        headerPanel.add(titlePanel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel usernameLabel = new JLabel("Tên đăng nhập:");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        formPanel.add(usernameLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 12));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        JLabel passwordLabel = new JLabel("Mật khẩu:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 12));
        formPanel.add(passwordLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 12));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        formPanel.add(passwordField, gbc);
        
        // Role
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        JLabel roleLabel = new JLabel("Chức vụ:");
        roleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        formPanel.add(roleLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        String[] roles = {"Chọn chức vụ", "Giám đốc", "Trưởng phòng", "Phó phòng", "Nhân viên"};
        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setFont(new Font("Arial", Font.PLAIN, 12));
        roleComboBox.setBackground(Color.WHITE);
        roleComboBox.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));
        formPanel.add(roleComboBox, gbc);
        
        // Status Label
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        formPanel.add(statusLabel, gbc);
        
        // Demo accounts info
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 5, 10, 5);
        JLabel demoLabel = new JLabel("<html><center><b>Tài khoản demo:</b><br/>" +
            "director/123456 (Giám đốc)<br/>" +
            "manager1/123456 (Trưởng phòng)<br/>" +
            "deputy1/123456 (Phó phòng)<br/>" +
            "employee1/123456 (Nhân viên)</center></html>");
        demoLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        demoLabel.setForeground(new Color(127, 140, 141));
        formPanel.add(demoLabel, gbc);
        
        return formPanel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        loginButton = new JButton("Đăng nhập");
        loginButton.setFont(new Font("Arial", Font.BOLD, 12));
        loginButton.setPreferredSize(new Dimension(120, 35));
        loginButton.setBackground(new Color(52, 152, 219));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBorder(BorderFactory.createEmptyBorder());
        loginButton.setFocusPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        resetButton = new JButton("Làm mới");
        resetButton.setFont(new Font("Arial", Font.BOLD, 12));
        resetButton.setPreferredSize(new Dimension(120, 35));
        resetButton.setBackground(new Color(149, 165, 166));
        resetButton.setForeground(Color.WHITE);
        resetButton.setBorder(BorderFactory.createEmptyBorder());
        resetButton.setFocusPainted(false);
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Event handlers
        loginButton.addActionListener(new LoginActionListener());
        resetButton.addActionListener(e -> resetForm());
        
        // Enter key để đăng nhập
        getRootPane().setDefaultButton(loginButton);
        
        buttonPanel.add(loginButton);
        buttonPanel.add(resetButton);
        
        return buttonPanel;
    }
    
    private JPanel createStatusPanel() {
        JPanel statusPanel = new JPanel();
        statusPanel.setBackground(new Color(245, 245, 245));
        statusPanel.setPreferredSize(new Dimension(0, 30));
        return statusPanel;
    }
    
    private void resetForm() {
        usernameField.setText("");
        passwordField.setText("");
        roleComboBox.setSelectedIndex(0);
        statusLabel.setText(" ");
        statusLabel.setForeground(Color.BLACK);
        usernameField.requestFocus();
    }
    
    private void showMessage(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setForeground(isError ? Color.RED : new Color(39, 174, 96));
    }
    
    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String selectedRole = (String) roleComboBox.getSelectedItem();
            
            // Validation
            if (username.isEmpty()) {
                showMessage("Vui lòng nhập tên đăng nhập!", true);
                usernameField.requestFocus();
                return;
            }
            
            if (password.isEmpty()) {
                showMessage("Vui lòng nhập mật khẩu!", true);
                passwordField.requestFocus();
                return;
            }
            
            if (selectedRole.equals("Chọn chức vụ")) {
                showMessage("Vui lòng chọn chức vụ!", true);
                roleComboBox.requestFocus();
                return;
            }
            
            // Authenticate
            UserAccount user = userDatabase.get(username);
            if (user == null) {
                showMessage("Tên đăng nhập không tồn tại!", true);
                return;
            }
            
            if (!user.getPassword().equals(password)) {
                showMessage("Mật khẩu không chính xác!", true);
                passwordField.selectAll();
                passwordField.requestFocus();
                return;
            }
            
            if (!user.getRole().equals(selectedRole)) {
                showMessage("Chức vụ không khớp với tài khoản!", true);
                return;
            }
            
            // Login successful
            showMessage("Đăng nhập thành công! Chào mừng " + user.getFullName(), false);
            
            // Delay và chuyển đến màn hình chính
            Timer timer = new Timer(1500, evt -> {
                dispose();
                openMainSystem(user);
            });
            timer.setRepeats(false);
            timer.start();
        }
    }
    
    private void openMainSystem(UserAccount user) {
        SwingUtilities.invokeLater(() -> {
            JFrame mainFrame = new JFrame("Hệ Thống Quản Lý Dự Án - " + user.getRole());
            mainFrame.setSize(800, 600);
            mainFrame.setLocationRelativeTo(null);
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            JPanel panel = new JPanel(new BorderLayout());
            
            JLabel welcomeLabel = new JLabel("<html><center><h2>Chào mừng " + user.getFullName() + "</h2>" +
                "<p>Chức vụ: " + user.getRole() + "</p>" +
                "<p>Hệ thống quản lý dự án đã sẵn sàng!</p></center></html>");
            welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
            welcomeLabel.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 20));
            
            JButton logoutButton = new JButton("Đăng xuất");
            logoutButton.setPreferredSize(new Dimension(100, 30));
            logoutButton.addActionListener(e -> {
                mainFrame.dispose();
                new LoginForm().setVisible(true);
            });
            
            JPanel bottomPanel = new JPanel();
            bottomPanel.add(logoutButton);
            
            panel.add(welcomeLabel, BorderLayout.CENTER);
            panel.add(bottomPanel, BorderLayout.SOUTH);
            
            mainFrame.add(panel);
            mainFrame.setVisible(true);
        });
    }
    
    // Inner class cho User Account
    private static class UserAccount {
        private String username;
        private String password;
        private String role;
        private String fullName;
        
        public UserAccount(String username, String password, String role, String fullName) {
            this.username = username;
            this.password = password;
            this.role = role;
            this.fullName = fullName;
        }
        
        // Getters
        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getRole() { return role; }
        public String getFullName() { return fullName; }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}