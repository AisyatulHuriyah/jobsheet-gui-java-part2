package frontend_perpus;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import backend_perpus.Member;
import backend_perpus.MemberController;

public class FormMemberPerpus extends JFrame {

    private JTextField txtName, txtAddress, txtHp, txtEmail;
    private JComboBox<String> cmbType, cmbStatus;
    private JTable table;
    private DefaultTableModel model;

    private int idSelected = -1;

    public FormMemberPerpus() {
        setTitle("Library Member Form");
        setSize(800, 500); // Ukuran diperbesar biar muat kolom baru
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        loadData();
    }

    private void initComponents() {
        // 1. Komponen Input
        JLabel lblName = new JLabel("Name");
        JLabel lblAddress = new JLabel("Address");
        JLabel lblHp = new JLabel("No HP");
        JLabel lblType = new JLabel("Member Type");
        JLabel lblEmail = new JLabel("Email");
        JLabel lblStatus = new JLabel("Status");

        txtName = new JTextField();
        txtAddress = new JTextField();
        txtHp = new JTextField();
        txtEmail = new JTextField();
        
        cmbType = new JComboBox<>(new String[]{"Regular", "Premium", "VIP"});
        cmbStatus = new JComboBox<>(new String[]{"Active", "Inactive"}); // On/Inactive

        // 2. Tombol
        JButton btnSave = new JButton("Save");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnReset = new JButton("Reset");

        // 3. Tabel (Kolom ditambah)
        model = new DefaultTableModel(new String[]{"ID", "Name", "Address", "No HP", "Type", "Email", "Status"}, 0);
        table = new JTable(model);

        // --- EVENT LISTENERS ---
        btnSave.addActionListener(e -> save());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> delete());
        btnReset.addActionListener(e -> resetForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                isiForm();
            }
        });

        // --- LAYOUT --- (Grid diubah jadi 6 baris)
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        formPanel.add(lblName); formPanel.add(txtName);
        formPanel.add(lblAddress); formPanel.add(txtAddress);
        formPanel.add(lblHp); formPanel.add(txtHp);
        formPanel.add(lblType); formPanel.add(cmbType);
        formPanel.add(lblEmail); formPanel.add(txtEmail);
        formPanel.add(lblStatus); formPanel.add(cmbStatus);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnReset);

        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // ==============================
    // LOGIKA CRUD & VALIDASI
    // ==============================

    // Fungsi Validasi Input
    private boolean validateInput(String name, String address, String hp) {
        if (name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name must not be blank!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (address.trim().length() < 10) {
            JOptionPane.showMessageDialog(this, "Address must be at least 10 characters long!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        // Cek apakah No HP isinya hanya angka
        if (!hp.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Phone number must be numeric (numbers only)!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void loadData() {
        model.setRowCount(0);
        ArrayList<Member> list = MemberController.getAll();
        for (Member m : list) {
            model.addRow(new Object[]{
                m.getId(), m.getName(), m.getAddress(), m.getNoHp(), 
                m.getTypeMember(), m.getEmail(), m.getStatus()
            });
        }
    }

    private void save() {
        try {
            String name = txtName.getText();
            String address = txtAddress.getText();
            String hp = txtHp.getText();
            String type = cmbType.getSelectedItem().toString();
            String email = txtEmail.getText();
            String status = cmbStatus.getSelectedItem().toString();

            // Panggil validasi dulu
            if (!validateInput(name, address, hp)) return;

            Member m = new Member(name, address, hp, type, email, status);

            if (MemberController.add(m)) {
                JOptionPane.showMessageDialog(this, "Successfully saved");
                loadData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save data!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void update() {
        if (idSelected == -1) {
            JOptionPane.showMessageDialog(this, "Select data from the table first!");
            return;
        }

        try {
            String name = txtName.getText();
            String address = txtAddress.getText();
            String hp = txtHp.getText();
            String type = cmbType.getSelectedItem().toString();
            String email = txtEmail.getText();
            String status = cmbStatus.getSelectedItem().toString();

            // Panggil validasi dulu
            if (!validateInput(name, address, hp)) return;

            Member m = new Member(idSelected, name, address, hp, type, email, status);

            if (MemberController.update(m)) {
                JOptionPane.showMessageDialog(this, "Successfully updated");
                loadData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update data!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void delete() {
        if (idSelected == -1) {
            JOptionPane.showMessageDialog(this, "Select data from the table first!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this data?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (MemberController.delete(idSelected)) {
                JOptionPane.showMessageDialog(this, "Successfully deleted");
                loadData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete data!");
            }
        }
    }

    private void isiForm() {
        int row = table.getSelectedRow();
        idSelected = Integer.parseInt(model.getValueAt(row, 0).toString());
        txtName.setText(model.getValueAt(row, 1).toString());
        txtAddress.setText(model.getValueAt(row, 2).toString());
        txtHp.setText(model.getValueAt(row, 3).toString());
        cmbType.setSelectedItem(model.getValueAt(row, 4).toString());
        txtEmail.setText(model.getValueAt(row, 5).toString());
        cmbStatus.setSelectedItem(model.getValueAt(row, 6).toString());
    }

    private void resetForm() {
        txtName.setText("");
        txtAddress.setText("");
        txtHp.setText("");
        txtEmail.setText("");
        cmbType.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        idSelected = -1;
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormMemberPerpus().setVisible(true));
    }
}