package org.majestic;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import java.sql.*;
import java.util.List;

public class DatabaseInstaller extends JFrame {
    
    private JComboBox<String> dbTypeCombo;
    private JTextField hostField;
    private JTextField portField;
    private JTextField databaseField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    
    private JButton testConnectionBtn;
    private JButton installBtn;
    
    private JProgressBar progressBar;
    private JTextArea logArea;
    private JLabel statusLabel;
    
    private final boolean createDatabaseChk = true;
    
    private static final String[] DB_TYPES = {"MariaDB", "MySQL"};
    private static final int[] DEFAULT_PORTS = {3306, 3306};
    
    public DatabaseInstaller() {
        initializeUI();
        setupEventHandlers();
    }
    
    private void initializeUI() {
        setTitle("Database Installer - Instalador de Banco de Dados");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 650);
        setLocationRelativeTo(null);
        setResizable(true);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(45, 45, 45));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Database Installer");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JPanel connectionPanel = createConnectionPanel();
        
        JPanel logPanel = createLogPanel();
        
        JPanel buttonPanel = createButtonPanel();
        
        JPanel bottomContainer = new JPanel(new BorderLayout(0, 10));
        bottomContainer.setOpaque(false);
        bottomContainer.add(logPanel, BorderLayout.CENTER);
        bottomContainer.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(connectionPanel, BorderLayout.CENTER);
        mainPanel.add(bottomContainer, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createConnectionPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 8));
        panel.setBorder(createStyledBorder("Configuração do Banco de Dados"));
        panel.setBackground(new Color(55, 55, 55));
        
        panel.add(createStyledLabel("Tipo:"));
        dbTypeCombo = new JComboBox<>(DB_TYPES);
        dbTypeCombo.setPreferredSize(new Dimension(150, 30));
        styleComponent(dbTypeCombo);
        panel.add(dbTypeCombo);
        
        panel.add(createStyledLabel("Host:"));
        hostField = new JTextField("localhost");
        styleComponent(hostField);
        panel.add(hostField);
        
        panel.add(createStyledLabel("Porta:"));
        portField = new JTextField("3306");
        styleComponent(portField);
        panel.add(portField);
        
        panel.add(createStyledLabel("Database:"));
        databaseField = new JTextField("testdb");
        styleComponent(databaseField);
        panel.add(databaseField);
        
        panel.add(createStyledLabel("Usuário:"));
        usernameField = new JTextField("root");
        styleComponent(usernameField);
        panel.add(usernameField);
        
        panel.add(createStyledLabel("Senha:"));
        passwordField = new JPasswordField();
        styleComponent(passwordField);
        panel.add(passwordField);
        
        return panel;
    }
    
    private JPanel createLogPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(createStyledBorder("Log de Instalação"));
        panel.setBackground(new Color(55, 55, 55));
        
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(new Color(35, 35, 35));
        logArea.setForeground(Color.WHITE);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        logArea.setText("Pronto para iniciar a instalação...\n");
        
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setPreferredSize(new Dimension(0, 150));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        panel.add(scrollPane, BorderLayout.CENTER);
        
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("Aguardando...");
        styleComponent(progressBar);
        panel.add(progressBar, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(45, 45, 45));
        
        statusLabel = new JLabel("Status: Pronto");
        statusLabel.setForeground(Color.WHITE);
        panel.add(statusLabel, BorderLayout.WEST);
        
        JPanel buttonContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonContainer.setOpaque(false);
        
        testConnectionBtn = new JButton("Testar Conexão");
        testConnectionBtn.setPreferredSize(new Dimension(150, 35));
        styleButton(testConnectionBtn, new Color(70, 130, 180));
        buttonContainer.add(testConnectionBtn);
        
        installBtn = new JButton("Instalar Database");
        installBtn.setPreferredSize(new Dimension(150, 35));
        styleButton(installBtn, new Color(60, 179, 113));
        buttonContainer.add(installBtn);
        
        panel.add(buttonContainer, BorderLayout.EAST);
        
        return panel;
    }
    
    private TitledBorder createStyledBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(title);
        border.setTitleColor(Color.WHITE);
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 12));
        border.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        return border;
    }
    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return label;
    }
    
    private void styleComponent(JComponent component) {
        component.setBackground(new Color(70, 70, 70));
        component.setForeground(Color.WHITE);
        component.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
        
        if (component instanceof JTextField || component instanceof JPasswordField) {
            component.setPreferredSize(new Dimension(0, 30));
        }
        
        if (component instanceof JCheckBox) {
            component.setOpaque(false);
            ((JCheckBox) component).setFocusPainted(false);
        }
        
        if (component instanceof JProgressBar) {
            component.setForeground(new Color(60, 179, 113));
            component.setBackground(new Color(35, 35, 35));
        }
    }
    
    private void styleButton(JButton button, Color backgroundColor) {
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        Color originalColor = backgroundColor;
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor.brighter());
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor);
            }
        });
    }
    
    private void setupEventHandlers() {
        dbTypeCombo.addActionListener(e -> {
            int selectedIndex = dbTypeCombo.getSelectedIndex();
            portField.setText(String.valueOf(DEFAULT_PORTS[selectedIndex]));
        });
        
        testConnectionBtn.addActionListener(e -> testConnection());
        
        installBtn.addActionListener(e -> installDatabase());
    }
    
    private void testConnection() {
        SwingUtilities.invokeLater(() -> {
            testConnectionBtn.setEnabled(false);
            statusLabel.setText("Status: Testando conexão...");
            logArea.append("Testando conexão com o banco de dados...\n");
        });
        
        SwingWorker<Boolean, String> worker = new SwingWorker<Boolean, String>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                try {
                    Connection conn = createConnection();
                    if (conn != null) {
                        conn.close();
                        publish("Conexão estabelecida com sucesso!");
                        return true;
                    }
                } catch (Exception e) {
                    publish("Erro na conexão: " + e.getMessage());
                    return false;
                }
                return false;
            }
            
            @Override
            protected void process(List<String> chunks) {
                for (String message : chunks) {
                    logArea.append(message + "\n");
                    logArea.setCaretPosition(logArea.getDocument().getLength());
                }
            }
            
            @Override
            protected void done() {
                try {
                    boolean success = get();
                    statusLabel.setText(success ? "Status: Conexão OK" : "Status: Erro na conexão");
                    statusLabel.setForeground(success ? Color.GREEN : Color.RED);
                } catch (Exception e) {
                    statusLabel.setText("Status: Erro na conexão");
                    statusLabel.setForeground(Color.RED);
                }
                testConnectionBtn.setEnabled(true);
            }
        };
        worker.execute();
    }
    
    private Connection createConnection() throws SQLException {
        String dbType = (String) dbTypeCombo.getSelectedItem();
        String host = hostField.getText();
        String port = portField.getText();
        String database = databaseField.getText();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        String url = buildConnectionUrl(dbType, host, port, database);
        
        return DriverManager.getConnection(url, username, password);
    }
    
    private String buildConnectionUrl(String dbType, String host, String port, String database) {
        return switch (dbType) {
            case "MySQL", "MariaDB" -> "jdbc:mysql://" + host + ":" + port + "/" + database +
                    "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
            default -> throw new IllegalArgumentException("Tipo de banco não suportado: " + dbType);
        };
    }
    
    private String buildConnectionUrlWithoutDatabase(String dbType, String host, String port) {
        return switch (dbType) {
            case "MySQL", "MariaDB" -> "jdbc:mysql://" + host + ":" + port +
                    "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
            default -> throw new IllegalArgumentException("Tipo de banco não suportado: " + dbType);
        };
    }
    
    private void installDatabase() {
        File sqlFolder = new File("sql");
        if (!sqlFolder.exists() || !sqlFolder.isDirectory()) {
            JOptionPane.showMessageDialog(this, 
                "Pasta 'sql' não encontrada! Crie a pasta e adicione os arquivos .sql",
                "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        File[] sqlFiles = sqlFolder.listFiles((dir, name) -> name.toLowerCase().endsWith(".sql"));
        if (sqlFiles == null || sqlFiles.length == 0) {
            JOptionPane.showMessageDialog(this, 
                "Nenhum arquivo .sql encontrado na pasta 'sql'!",
                "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        SwingUtilities.invokeLater(() -> {
            installBtn.setEnabled(false);
            testConnectionBtn.setEnabled(false);
            progressBar.setValue(0);
            progressBar.setString("Iniciando instalação...");
            statusLabel.setText("Status: Instalando...");
            statusLabel.setForeground(Color.ORANGE);
            logArea.setText("");
        });
        
        SwingWorker<Boolean, String> worker = new SwingWorker<Boolean, String>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                try {
                    publish("Iniciando instalação do banco de dados...");
                    publish("Arquivos encontrados: " + sqlFiles.length);
                    
                    publish("Verificando/criando database...");
                    createDatabaseIfNotExists();
                    
                    Connection conn = createConnection();
                    
                    if (sqlFiles.length > 10) {
                        conn.setAutoCommit(false);
                        publish("Modo de performance otimizada ativado para " + sqlFiles.length + " arquivos");
                    }
                    
                    int batchSize = Math.max(1, sqlFiles.length / 20);
                    int warningCount = 0;
                    
                    for (int i = 0; i < sqlFiles.length; i++) {
                        File sqlFile = sqlFiles[i];
                        
                        if (sqlFiles.length <= 20 || i % Math.max(1, sqlFiles.length / 20) == 0) {
                            publish("[" + (i + 1) + "/" + sqlFiles.length + "] Executando: " + sqlFile.getName());
                        }
                        
                        String sqlContent = Files.readString(sqlFile.toPath());
                        try {
                            executeSqlScript(conn, sqlContent, sqlFile.getName());
                        } catch (SQLException e) {
                            if (e.getMessage().contains("AVISO")) {
                                warningCount++;
                                continue;
                            }
                            throw e;
                        }
                        
                        if (sqlFiles.length > 10 && (i + 1) % batchSize == 0) {
                            conn.commit();
                        }
                        
                        int progress = (int) ((double) (i + 1) / sqlFiles.length * 100);
                        setProgress(progress);
                        
                        if (sqlFiles.length > 50) {
                            if (i % 10 == 0) Thread.sleep(50);
                        } else if (sqlFiles.length > 20) {
                            Thread.sleep(100);
                        } else {
                            Thread.sleep(200);
                        }
                    }
                    
                    if (sqlFiles.length > 10) {
                        conn.commit();
                        conn.setAutoCommit(true);
                    }
                    
                    conn.close();
                    
                    if (warningCount > 0) {
                        publish("\nInstalação concluída com " + warningCount + " aviso(s)!");
                        publish("Avisos são normais para objetos que já existem no banco.");
                    } else {
                        publish("\nInstalação concluída com sucesso!");
                    }
                    return true;
                    
                } catch (Exception e) {
                    publish("\nErro durante a instalação: " + e.getMessage());
                    e.printStackTrace();
                    return false;
                }
            }
            
            @Override
            protected void process(List<String> chunks) {
                for (String message : chunks) {
                    logArea.append(message + "\n");
                    logArea.setCaretPosition(logArea.getDocument().getLength());
                }
            }
            
            @Override
            protected void done() {
                try {
                    boolean success = get();
                    progressBar.setValue(100);
                    progressBar.setString(success ? "Instalação Concluída!" : "Instalação Falhou");
                    statusLabel.setText(success ? "Status: Instalação Concluída" : "Status: Erro na instalação");
                    statusLabel.setForeground(success ? Color.GREEN : Color.RED);
                    
                    if (success) {
                        JOptionPane.showMessageDialog(DatabaseInstaller.this,
                            "Database instalado com sucesso!",
                            "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (Exception e) {
                    statusLabel.setText("Status: Erro na instalação");
                    statusLabel.setForeground(Color.RED);
                }
                installBtn.setEnabled(true);
                testConnectionBtn.setEnabled(true);
            }
        };
        
        worker.addPropertyChangeListener(evt -> {
            if ("progress".equals(evt.getPropertyName())) {
                progressBar.setValue((Integer) evt.getNewValue());
                progressBar.setString("Progresso: " + evt.getNewValue() + "%");
            }
        });
        
        worker.execute();
    }
    
    private void createDatabaseIfNotExists() throws SQLException {
        String dbType = (String) dbTypeCombo.getSelectedItem();
        String host = hostField.getText();
        String port = portField.getText();
        String database = databaseField.getText();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        // Connect without specifying database
        String url = buildConnectionUrlWithoutDatabase(dbType, host, port);
        
        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement stmt = conn.createStatement()) {
            
            String createDbSql = "CREATE DATABASE IF NOT EXISTS `" + database + "` " +
                               "DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
            stmt.execute(createDbSql);
        }
    }
    
    private void dropExistingTables(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            ResultSet tables = conn.getMetaData().getTables(null, null, "%", new String[]{"TABLE"});
            
            stmt.execute("SET FOREIGN_KEY_CHECKS = 0");
            
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                stmt.execute("DROP TABLE IF EXISTS `" + tableName + "`");
            }
            
            stmt.execute("SET FOREIGN_KEY_CHECKS = 1");
            
            tables.close();
        }
    }
    
    private void executeSqlScript(Connection conn, String sqlContent, String fileName) throws SQLException {
        if (sqlContent.contains("DELIMITER")) {
            executeComplexSqlScript(conn, sqlContent, fileName);
        } else {
            String[] statements = sqlContent.split(";");
            
            for (String statement : statements) {
                statement = statement.trim();
                if (!statement.isEmpty() && !statement.startsWith("--")) {
                    try (Statement stmt = conn.createStatement()) {
                        stmt.execute(statement);
                    } catch (SQLException e) {
                        System.err.println("Erro ao executar comando em " + fileName + ": " + e.getMessage());
                        System.err.println("Comando: " + statement);
                        throw e;
                    }
                }
            }
        }
    }
    
    private void executeComplexSqlScript(Connection conn, String sqlContent, String fileName) throws SQLException {
        sqlContent = removeMultiLineComments(sqlContent);
        
        String[] lines = sqlContent.split("\n");
        StringBuilder currentStatement = new StringBuilder();
        String delimiter = ";";
        
        for (String line : lines) {
            line = line.trim();
            
            if (line.isEmpty() || line.startsWith("--")) {
                continue;
            }
            
            if (line.toUpperCase().startsWith("DELIMITER")) {
                if (!currentStatement.isEmpty()) {
                    String stmt = currentStatement.toString().trim();
                    if (!stmt.isEmpty()) {
                        executeStatement(conn, stmt, fileName);
                    }
                    currentStatement.setLength(0);
                }
                
                String[] parts = line.split("\\s+");
                if (parts.length > 1) {
                    delimiter = parts[1];
                }
                continue;
            }
            
            currentStatement.append(line).append("\n");
            
            if (line.endsWith(delimiter)) {
                String statement = currentStatement.toString();
                int lastDelimiterIndex = statement.lastIndexOf(delimiter);
                if (lastDelimiterIndex >= 0) {
                    statement = statement.substring(0, lastDelimiterIndex).trim();
                    
                    if (!statement.isEmpty()) {
                        executeStatement(conn, statement, fileName);
                    }
                }
                currentStatement.setLength(0);
            }
        }
        
        if (!currentStatement.isEmpty()) {
            String statement = currentStatement.toString().trim();
            if (!statement.isEmpty()) {
                if (statement.endsWith(delimiter)) {
                    statement = statement.substring(0, statement.length() - delimiter.length()).trim();
                }
                if (!statement.isEmpty()) {
                    executeStatement(conn, statement, fileName);
                }
            }
        }
    }
    
    private void executeStatement(Connection conn, String statement, String fileName) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(statement);
        } catch (SQLException e) {
            String errorMessage = e.getMessage().toLowerCase();
            
            if (isSkippableError(errorMessage)) {
                String warningMsg = "AVISO em " + fileName + ": " + e.getMessage();
                System.out.println(warningMsg);
                return;
            }
            
            System.err.println("Erro ao executar comando em " + fileName + ": " + e.getMessage());
            System.err.println("Comando: " + statement);
            throw e;
        }
    }
    
    private boolean isSkippableError(String errorMessage) {
        return errorMessage.contains("table") && errorMessage.contains("already exists") ||
               errorMessage.contains("procedure") && errorMessage.contains("already exists") ||
               errorMessage.contains("function") && errorMessage.contains("already exists") ||
               errorMessage.contains("trigger") && errorMessage.contains("already exists") ||
               errorMessage.contains("index") && errorMessage.contains("already exists") ||
               errorMessage.contains("view") && errorMessage.contains("already exists") ||
               errorMessage.contains("database") && errorMessage.contains("already exists") ||
               errorMessage.contains("duplicate entry") ||
               errorMessage.contains("doesn't exist") && errorMessage.contains("drop");
    }
    
    private String removeMultiLineComments(String sql) {
        return sql.replaceAll("/\\*[\\s\\S]*?\\*/", "");
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new DatabaseInstaller().setVisible(true);
        });
    }
}