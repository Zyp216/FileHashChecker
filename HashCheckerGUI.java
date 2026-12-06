import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

public class HashCheckerGUI extends JFrame {
    private JTextField filePathField;
    private JTextField md5Field;
    private JTextField sha256Field;
    private File selectedFile;

    public HashCheckerGUI() {
        setTitle("File Hash Checker (MD5 / SHA256)");
        setSize(620, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 8, 8));
        setLocationRelativeTo(null);

        filePathField = new JTextField();
        filePathField.setEditable(false);
        JButton selectBtn = new JButton("Select File");
        selectBtn.addActionListener(new SelectFileAction());

        add(new JLabel("File Path:"));
        JPanel filePanel = new JPanel(new BorderLayout());
        filePanel.add(filePathField, BorderLayout.CENTER);
        filePanel.add(selectBtn, BorderLayout.EAST);
        add(filePanel);

        add(new JLabel("MD5 Hash:"));
        md5Field = new JTextField();
        md5Field.setEditable(false);
        add(md5Field);

        add(new JLabel("SHA-256 Hash:"));
        sha256Field = new JTextField();
        sha256Field.setEditable(false);
        add(sha256Field);

        JButton calcBtn = new JButton("Calculate Hash");
        calcBtn.addActionListener(new CalcHashAction());
        JButton clearBtn = new JButton("Clear");
        clearBtn.addActionListener(e -> {
            filePathField.setText("");
            md5Field.setText("");
            sha256Field.setText("");
            selectedFile = null;
        });

        add(calcBtn);
        add(clearBtn);
    }

    private class SelectFileAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser chooser = new JFileChooser();
            int ret = chooser.showOpenDialog(null);
            if (ret == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                filePathField.setText(selectedFile.getAbsolutePath());
            }
        }
    }

    private class CalcHashAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (selectedFile == null || !selectedFile.exists()) {
                JOptionPane.showMessageDialog(null, "Please select a valid file first!");
                return;
            }
            try {
                String md5 = computeHash(selectedFile, "MD5");
                String sha256 = computeHash(selectedFile, "SHA-256");
                md5Field.setText(md5);
                sha256Field.setText(sha256);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Hash calculation error: " + ex.getMessage());
            }
        }
    }

    public static String computeHash(File file, String algorithm) throws Exception {
        MessageDigest digest = MessageDigest.getInstance(algorithm);
        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] buffer = new byte[8192];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                digest.update(buffer, 0, len);
            }
        }
        byte[] hashBytes = digest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b & 0xff));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HashCheckerGUI().setVisible(true);
        });
    }
}

