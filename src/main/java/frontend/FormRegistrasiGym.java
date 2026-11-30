package frontend;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import backend.MemberController;
import backend.MemberGym;

public class FormRegistrasiGym extends JFrame {

    private JTextField txtName;
    private JTextField txtAge;
    private JComboBox<String> cmbPackage;
    private JButton btnSave; // Di jobsheet lupa dideklarasiin

    public FormRegistrasiGym() {
        setTitle("Gym Member Registration Form");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        initComponents();
    }

    private void initComponents() {

        // ============================
        // TITLE PANEL
        // ============================
        JLabel title = new JLabel("GYM REGISTRATION FORM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(title, BorderLayout.NORTH);

        // ============================
        // FORM PANEL
        // ============================
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Spacing antar komponen
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblName = new JLabel("Full Name:");
        JLabel lblAge = new JLabel("Age:");
        JLabel lblPackage = new JLabel("Gym Package:");

        txtName = new JTextField(20);
        txtAge = new JTextField(20);
        String[] packageList = {"Monthly", "Yearly", "VIP"};
        cmbPackage = new JComboBox<>(packageList);

        btnSave = new JButton("Save");
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Event Listener Tombol Save
        btnSave.addActionListener(e -> saveData());

        // === ROW 1 (Name) ===
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(lblName, gbc);
        gbc.gridx = 1;
        formPanel.add(txtName, gbc);

        // === ROW 2 (Age) ===
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(lblAge, gbc);
        gbc.gridx = 1;
        formPanel.add(txtAge, gbc);

        // === ROW 3 (Package) ===
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(lblPackage, gbc);
        gbc.gridx = 1;
        formPanel.add(cmbPackage, gbc);

        // === ROW 4 (Button) ===
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2; // Tombol memanjang 2 kolom
        gbc.fill = GridBagConstraints.CENTER;
        formPanel.add(btnSave, gbc);

        add(formPanel, BorderLayout.CENTER);
    }

    private void saveData() {
        try {
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String packageType = cmbPackage.getSelectedItem().toString();

            // Bikin objek Model
            MemberGym member = new MemberGym(name, age, packageType);
            
            // Panggil Controller untuk simpan ke Database
            boolean successful = MemberController.saveMember(member);

            if (successful) {
                JOptionPane.showMessageDialog(this, "Data saved successfully!");
                // Bersihkan form setelah simpan (opsional)
                txtName.setText("");
                txtAge.setText("");
                cmbPackage.setSelectedIndex(0);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save data!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Typo dari jobsheet udah dibenerin di sini
        SwingUtilities.invokeLater(() -> new FormRegistrasiGym().setVisible(true));
    }
}