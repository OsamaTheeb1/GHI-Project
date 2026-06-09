package toylibrary;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class MainFrame extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtCategory;
    private JTextField txtQuantity;
    private JTable table;
    private DefaultTableModel model;

    public MainFrame() {
        setTitle("Small Toy Library Management System");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitle = new JLabel("Small Toy Library Management System");
        lblTitle.setBounds(230, 10, 300, 25);
        add(lblTitle);

        JLabel lblId = new JLabel("Toy ID:");
        lblId.setBounds(30, 60, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(130, 60, 150, 25);
        add(txtId);

        JLabel lblName = new JLabel("Toy Name:");
        lblName.setBounds(30, 100, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(130, 100, 150, 25);
        add(txtName);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(30, 140, 100, 25);
        add(lblCategory);

        txtCategory = new JTextField();
        txtCategory.setBounds(130, 140, 150, 25);
        add(txtCategory);

        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(30, 180, 100, 25);
        add(lblQuantity);

        txtQuantity = new JTextField();
        txtQuantity.setBounds(130, 180, 150, 25);
        add(txtQuantity);

        JButton btnAdd = new JButton("Add Toy");
        btnAdd.setBounds(30, 230, 110, 30);
        add(btnAdd);

        JButton btnDelete = new JButton("Delete Toy");
        btnDelete.setBounds(160, 230, 120, 30);
        add(btnDelete);

        JButton btnDisplay = new JButton("Display");
        btnDisplay.setBounds(30, 280, 110, 30);
        add(btnDisplay);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(160, 280, 120, 30);
        add(btnClear);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(95, 330, 110, 30);
        add(btnExit);

        model = new DefaultTableModel();
        model.addColumn("Toy ID");
        model.addColumn("Toy Name");
        model.addColumn("Category");
        model.addColumn("Quantity");

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(320, 60, 390, 300);
        add(scrollPane);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                addToy();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                deleteToy();
            }
        });

        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                JOptionPane.showMessageDialog(null, "Data displayed in the table");
            }
        });

        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                clearFields();
            }
        });

        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                System.exit(0);
            }
        });
    }

    private void addToy() {
        if (txtId.getText().equals("") || txtName.getText().equals("") ||
            txtCategory.getText().equals("") || txtQuantity.getText().equals("")) {

            JOptionPane.showMessageDialog(null, "Please fill all fields");
        } else {
            model.addRow(new Object[]{
                txtId.getText(),
                txtName.getText(),
                txtCategory.getText(),
                txtQuantity.getText()
            });

            JOptionPane.showMessageDialog(null, "Operation Completed");
            clearFields();
        }
    }

    private void deleteToy() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow >= 0) {
            model.removeRow(selectedRow);
            JOptionPane.showMessageDialog(null, "Operation Completed");
        } else {
            JOptionPane.showMessageDialog(null, "Please select a row to delete");
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtCategory.setText("");
        txtQuantity.setText("");
    }
}
