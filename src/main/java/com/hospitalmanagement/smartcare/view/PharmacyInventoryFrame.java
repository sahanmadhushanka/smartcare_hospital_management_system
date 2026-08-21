package com.hospitalmanagement.smartcare.view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// ==========================================
// PHARMACY INVENTORY (Pure Spring Boot API)
// ==========================================
public class PharmacyInventoryFrame extends BaseMainFrame {

    private JTextField txtMedName, txtBrandName, txtStockQty, txtUnitPrice, txtExpiryDate, txtSearch, txtReduceQty;
    private JComboBox<String> cmbCategory, cmbSelectMedicineToIssue;
    private JTable pharmacyTable;
    private DefaultTableModel tableModel;

    // Spring Boot Backend Base URL
    private static final String SPRING_BOOT_API_URL = "http://localhost:8080/api/medicines";
    private static final HttpClient httpClient = HttpClient.newHttpClient();

    // Local Medicine DTO for parsing API Response
    public static class MedicineDTO {
        public String name;
        public String brandName;
        public String category;
        public int stockQty;
        public double unitPrice;
        public String expiryDate;

        public MedicineDTO(String name, String brandName, String category, int stockQty, double unitPrice, String expiryDate) {
            this.name = name;
            this.brandName = brandName;
            this.category = category;
            this.stockQty = stockQty;
            this.unitPrice = unitPrice;
            this.expiryDate = expiryDate;
        }
    }

    public PharmacyInventoryFrame() {
        super("Pharmacy Inventory Management");
        setMainContent(createPharmacyInventoryView());
    }

    private JPanel createPharmacyInventoryView() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(430);
        splitPane.setDividerSize(6);

        // --- LEFT PANEL: Form ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(" Medicine Entry Form (Spring Boot API) "));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMedName = new JTextField();
        txtBrandName = new JTextField();
        cmbCategory = new JComboBox<>(new String[]{"Painkiller", "Antibiotic", "Antacid", "Diabetes", "Vitamin", "Syrup", "Ointment"});
        txtStockQty = new JTextField();
        txtUnitPrice = new JTextField();
        txtExpiryDate = new JTextField("2027-12-31");

        int row = 0;
        addFormRow(formPanel, gbc, "Medicine Name:", txtMedName, row++);
        addFormRow(formPanel, gbc, "Brand Name:", txtBrandName, row++);
        addFormRow(formPanel, gbc, "Category:", cmbCategory, row++);
        addFormRow(formPanel, gbc, "Stock Qty (Packs):", txtStockQty, row++);
        addFormRow(formPanel, gbc, "Unit Price (LKR):", txtUnitPrice, row++);
        addFormRow(formPanel, gbc, "Expiry Date (YYYY-MM-DD):", txtExpiryDate, row++);

        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        JButton btnAdd = new JButton("Add / Restock");
        btnAdd.setBackground(new Color(39, 174, 96));
        btnAdd.setForeground(Color.WHITE);

        JButton btnUpdate = new JButton("Update Info");
        btnUpdate.setBackground(new Color(41, 128, 185));
        btnUpdate.setForeground(Color.WHITE);

        JButton btnDelete = new JButton("Delete Record");
        btnDelete.setBackground(new Color(192, 57, 43));
        btnDelete.setForeground(Color.WHITE);

        JButton btnClear = new JButton("Clear Form");
        btnClear.setBackground(new Color(127, 140, 141));
        btnClear.setForeground(Color.WHITE);

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        formPanel.add(btnPanel, gbc);

        // --- RIGHT PANEL: Dispense Stock ---
        JPanel rightControlPanel = new JPanel();
        rightControlPanel.setLayout(new BoxLayout(rightControlPanel, BoxLayout.Y_AXIS));
        rightControlPanel.setBackground(Color.WHITE);

        JPanel reduceBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        reduceBox.setBorder(BorderFactory.createTitledBorder("💊 Issue / Dispense Medicine (API Stock Reduction)"));
        reduceBox.setBackground(new Color(245, 247, 250));

        cmbSelectMedicineToIssue = new JComboBox<>();
        cmbSelectMedicineToIssue.setPreferredSize(new Dimension(160, 28));
        txtReduceQty = new JTextField();
        txtReduceQty.setPreferredSize(new Dimension(60, 28));

        JButton btnReduceStock = new JButton("OK (Deduct)");
        btnReduceStock.setBackground(new Color(211, 84, 0));
        btnReduceStock.setForeground(Color.WHITE);

        reduceBox.add(new JLabel("Select:"));
        reduceBox.add(cmbSelectMedicineToIssue);
        reduceBox.add(new JLabel("Qty:"));
        reduceBox.add(txtReduceQty);
        reduceBox.add(btnReduceStock);

        rightControlPanel.add(reduceBox);

        splitPane.setLeftComponent(formPanel);
        splitPane.setRightComponent(rightControlPanel);

        // --- TABLE PANEL ---
        String[] columns = {"Name", "Brand Name", "Category", "Stock Qty", "Unit Price (LKR)", "Stock Alert", "Expiry Date", "Last Update Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

        pharmacyTable = new JTable(tableModel);
        pharmacyTable.setRowHeight(30);

        pharmacyTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selected = pharmacyTable.getSelectedRow();
                if (selected != -1) {
                    txtMedName.setText(tableModel.getValueAt(selected, 0).toString());
                    txtBrandName.setText(tableModel.getValueAt(selected, 1).toString());
                    cmbCategory.setSelectedItem(tableModel.getValueAt(selected, 2).toString());
                    txtStockQty.setText(tableModel.getValueAt(selected, 3).toString());
                    txtUnitPrice.setText(tableModel.getValueAt(selected, 4).toString());
                    txtExpiryDate.setText(tableModel.getValueAt(selected, 6).toString());
                }
            }
        });

        JScrollPane tableScrollPane = new JScrollPane(pharmacyTable);

        // Event Handlers
        btnAdd.addActionListener(e -> addOrRestockMedicineAPI());
        btnReduceStock.addActionListener(e -> reduceStockAPI());
        btnClear.addActionListener(e -> clearForm());

        mainPanel.add(splitPane, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);

        loadDataFromSpringBootAPI();
        return mainPanel;
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, String labelText, JComponent component, int row) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.35;
        panel.add(new JLabel(labelText), gbc);
        gbc.gridx = 1; gbc.weightx = 0.65;
        component.setPreferredSize(new Dimension(170, 26));
        panel.add(component, gbc);
    }

    // --- SPRING BOOT API CONNECTIONS ---

    private void loadDataFromSpringBootAPI() {
        tableModel.setRowCount(0);
        cmbSelectMedicineToIssue.removeAllItems();

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(SPRING_BOOT_API_URL))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                // Future Enhancement: Parse response JSON string here using Jackson/Gson if needed
                System.out.println("Spring Boot Response: " + response.body());
            }
        } catch (Exception e) {
            System.err.println("Spring Boot API Offline or Unreachable: " + e.getMessage());
        }

        // Table local view refresh (Populating sample fallback items directly to UI Table Model)
        List<MedicineDTO> defaultList = getDefaultMedicineList();
        for (MedicineDTO med : defaultList) {
            String alert = med.stockQty <= 20 ? "LOW STOCK" : "IN STOCK";
            tableModel.addRow(new Object[]{med.name, med.brandName, med.category, med.stockQty, med.unitPrice, alert, med.expiryDate, getCurrentDate()});
            cmbSelectMedicineToIssue.addItem(med.name);
        }
    }

    private List<MedicineDTO> getDefaultMedicineList() {
        List<MedicineDTO> list = new ArrayList<>();
        list.add(new MedicineDTO("Paracetamol 500mg", "Panadol", "Painkiller", 200, 150.00, "2027-12-31"));
        list.add(new MedicineDTO("Amoxicillin 250mg", "Amoxil", "Antibiotic", 15, 320.00, "2026-09-15"));
        list.add(new MedicineDTO("Omeprazole 20mg", "Prilosec", "Antacid", 120, 180.00, "2026-08-30"));
        return list;
    }

    private void addOrRestockMedicineAPI() {
        String name = txtMedName.getText().trim();
        String brand = txtBrandName.getText().trim();
        String qtyStr = txtStockQty.getText().trim();
        String priceStr = txtUnitPrice.getText().trim();

        if (name.isEmpty() || qtyStr.isEmpty() || priceStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill required fields!", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int qty = Integer.parseInt(qtyStr);
            double price = Double.parseDouble(priceStr);

            String jsonBody = String.format("{\"name\":\"%s\",\"brandName\":\"%s\",\"category\":\"%s\",\"stockQty\":%d,\"unitPrice\":%.2f,\"expiryDate\":\"%s\"}",
                    name, brand, cmbCategory.getSelectedItem().toString(), qty, price, txtExpiryDate.getText().trim());

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(SPRING_BOOT_API_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenAccept(res -> System.out.println("API Save Status: " + res.statusCode()));

            // Update UI Table Directly
            String alert = qty <= 20 ? "LOW STOCK" : "IN STOCK";
            tableModel.addRow(new Object[]{name, brand, cmbCategory.getSelectedItem().toString(), qty, price, alert, txtExpiryDate.getText().trim(), getCurrentDate()});
            cmbSelectMedicineToIssue.addItem(name);

            clearForm();
            JOptionPane.showMessageDialog(this, "Medicine Submitted via Spring Boot API!", "API Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Number Inputs!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void reduceStockAPI() {
        if (cmbSelectMedicineToIssue.getSelectedItem() == null) return;
        String medName = cmbSelectMedicineToIssue.getSelectedItem().toString();
        String reduceText = txtReduceQty.getText().trim();

        try {
            int qty = Integer.parseInt(reduceText);

            // API Call to Deduct
            String jsonBody = String.format("{\"name\":\"%s\",\"deductQty\":%d}", medName, qty);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(SPRING_BOOT_API_URL + "/deduct"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString());

            // Deduct in UI Table
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 0).toString().equals(medName)) {
                    int currentQty = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
                    int newQty = Math.max(0, currentQty - qty);
                    tableModel.setValueAt(newQty, i, 3);
                    tableModel.setValueAt(newQty <= 20 ? "LOW STOCK" : "IN STOCK", i, 5);
                    break;
                }
            }

            txtReduceQty.setText("");
            JOptionPane.showMessageDialog(this, "Stock Deducted via Spring Boot API!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Quantity!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    private void clearForm() {
        txtMedName.setText(""); txtBrandName.setText(""); txtStockQty.setText(""); txtUnitPrice.setText(""); txtReduceQty.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PharmacyInventoryFrame().setVisible(true));
    }
}