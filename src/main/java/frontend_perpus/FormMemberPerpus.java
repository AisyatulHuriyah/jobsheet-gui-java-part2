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

    private JTextField txtName, txtAddress, txtHp;
    private JComboBox<String> cmbType;
    private JTable table;
    private DefaultTableModel model;

    private int idSelected = -1; // Menyimpan ID data yang sedang dipilih di tabel

    public FormMemberPerpus() {
        setTitle("Library Member Form");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        loadData();
    }

    private void initComponents() {
        JLabel lblName = new JLabel("Name");
        JLabel lblAddress = new JLabel("Address");
        JLabel lblHp = new JLabel("No HP");
        JLabel lblType = new JLabel("Member Type");

        txtName = new JTextField();
        txtAddress = new JTextField();
        txtHp = new JTextField();
        cmbType = new JComboBox<>(new String[]{"Regular", "Premium", "VIP"});

        JButton btnSave = new JButton("Save");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnReset = new JButton("Reset");

        model = new DefaultTableModel(new String[]{"ID", "Name", "Address", "No HP", "Type"}, 0);
        table = new JTable(model);

        btnSave.addActionListener(e -> save());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> delete());
        btnReset.addActionListener(e -> resetForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                isiForm();
            }
        });

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        formPanel.add(lblName); formPanel.add(txtName);
        formPanel.add(lblAddress); formPanel.add(txtAddress);
        formPanel.add(lblHp); formPanel.add(txtHp);
        formPanel.add(lblType); formPanel.add(cmbType);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnReset);

        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadData() {
        model.setRowCount(0); // Bersihkan tabel
        ArrayList<Member> list = MemberController.getAll();
        for (Member m : list) {
            model.addRow(new Object[]{
                m.getId(), m.getName(), m.getAddress(), m.getNoHp(), m.getTypeMember()
            });
        }
    }

    private void save() {
        try {
            String name = txtName.getText();
            String address = txtAddress.getText();
            String hp = txtHp.getText();
            String type = cmbType.getSelectedItem().toString();

            Member m = new Member(name, address, hp, type);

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

            Member m = new Member(idSelected, name, address, hp, type);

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
    }

    private void resetForm() {
        txtName.setText("");
        txtAddress.setText("");
        txtHp.setText("");
        cmbType.setSelectedIndex(0);
        idSelected = -1;
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormMemberPerpus().setVisible(true));
    }
}