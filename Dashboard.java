
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.util.ArrayList;

public class Dashboard extends JFrame {

    private final Color green = new Color(24, 130, 95);
    private final Color darkGreen = new Color(20, 75, 58);
    private final Color lightGreen = new Color(220, 242, 228);
    private final Color background = new Color(242, 248, 244);
    private final Color white = Color.WHITE;
    private final Color red = new Color(190, 55, 55);

    private HospitalData data;
    private JPanel content;

    private JLabel patientCount;
    private JLabel doctorCount;
    private JLabel appointmentCount;

    public Dashboard() {

        data = HospitalData.load();

        setTitle("MediCare | Admin Dashboard");
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildInterface();
    }

    // MAIN INTERFACE

    private void buildInterface() {

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(background);

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(darkGreen);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(
            BorderFactory.createEmptyBorder(25, 15, 20, 15)
        );

        JLabel logo = new JLabel("  MEDICARE");
        logo.setForeground(white);
        logo.setFont(new Font("Arial", Font.BOLD, 27));

        JLabel adminLabel = new JLabel("  ADMIN PANEL");
        adminLabel.setForeground(new Color(185, 220, 200));
        adminLabel.setFont(new Font("Arial", Font.PLAIN, 13));

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(adminLabel);
        sidebar.add(Box.createVerticalStrut(45));

        JButton dashboardButton = menuButton("Dashboard");
        JButton patientButton = menuButton("Patients");
        JButton doctorButton = menuButton("Doctors");
        JButton appointmentButton = menuButton("Appointments");
        JButton logoutButton = menuButton("Logout");

        sidebar.add(dashboardButton);
        sidebar.add(patientButton);
        sidebar.add(doctorButton);
        sidebar.add(appointmentButton);

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(logoutButton);

        content = new JPanel(new BorderLayout());
        content.setBackground(background);
        content.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        dashboardButton.addActionListener(e -> showHome());
        patientButton.addActionListener(e -> showPatients());
        doctorButton.addActionListener(e -> showDoctors());
        appointmentButton.addActionListener(e -> showAppointments());

        logoutButton.addActionListener(e -> {

            int answer = JOptionPane.showConfirmDialog(
                this,
                "Do you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
            );

            if (answer == JOptionPane.YES_OPTION) {
                new MediCare().setVisible(true);
                dispose();
            }
        });

        main.add(sidebar, BorderLayout.WEST);
        main.add(content, BorderLayout.CENTER);

        setContentPane(main);

        showHome();
    }

    // SIDEBAR BUTTONS

    private JButton menuButton(String name) {

        JButton button = new JButton(name);

        button.setUI(new BasicButtonUI());

        button.setMaximumSize(new Dimension(205, 48));
        button.setPreferredSize(new Dimension(205, 48));

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(darkGreen);
        button.setBackground(lightGreen);

        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 10)
        );

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(175, 225, 195));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(lightGreen);
            }
        });

        return button;
    }

    // PAGE HEADING

    private JLabel heading(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.BOLD, 28));
        label.setForeground(darkGreen);

        return label;
    }

    // DASHBOARD CARDS

    private JPanel createCard(String title, JLabel count, String symbol) {

        JPanel card = new JPanel(new BorderLayout(10, 10));

        card.setBackground(white);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 230, 220)
                ),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            )
        );

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.BOLD, 15));
        name.setForeground(Color.GRAY);

        JLabel icon = new JLabel(symbol);
        icon.setFont(new Font("Arial", Font.BOLD, 28));
        icon.setForeground(green);

        count.setFont(new Font("Arial", Font.BOLD, 35));
        count.setForeground(darkGreen);

        card.add(name, BorderLayout.NORTH);
        card.add(count, BorderLayout.CENTER);
        card.add(icon, BorderLayout.EAST);

        return card;
    }

    // HOME DASHBOARD

    private void showHome() {

        content.removeAll();
        content.setLayout(new BorderLayout(20, 25));

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(background);

        JLabel title = heading("Hospital Dashboard");

        JLabel subtitle = new JLabel(
            "Welcome to your hospital administration panel"
        );

        subtitle.setForeground(Color.GRAY);

        top.add(title);
        top.add(Box.createVerticalStrut(8));
        top.add(subtitle);

        patientCount = new JLabel();
        doctorCount = new JLabel();
        appointmentCount = new JLabel();

        JPanel cards = new JPanel(new GridLayout(1, 3, 18, 18));
        cards.setBackground(background);

        cards.add(
            createCard("Total Patients", patientCount, "P")
        );

        cards.add(
            createCard("Total Doctors", doctorCount, "D")
        );

        cards.add(
            createCard("Appointments", appointmentCount, "A")
        );

        JPanel actions = new JPanel(new GridLayout(1, 3, 15, 15));
        actions.setBackground(background);
        actions.setBorder(
            BorderFactory.createEmptyBorder(25, 0, 25, 0)
        );

        JButton addPatient = actionButton("+ Add Patient");
        JButton addDoctor = actionButton("+ Add Doctor");
        JButton addAppointment = actionButton("+ Book Appointment");

        actions.add(addPatient);
        actions.add(addDoctor);
        actions.add(addAppointment);

        addPatient.addActionListener(e -> addRecord("Patient"));
        addDoctor.addActionListener(e -> addRecord("Doctor"));
        addAppointment.addActionListener(
            e -> addRecord("Appointment")
        );

        JPanel welcome = new JPanel(new BorderLayout());
        welcome.setBackground(white);

        welcome.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel welcomeText = new JLabel(
            "<html><h2 style='color:#14503a'>Care begins here.</h2>" +
            "<p style='font-size:14px;color:#666'>" +
            "Manage your hospital operations from one place.</p>" +
            "<p style='font-size:14px;color:#666'>" +
            "Patient, doctor and appointment records are saved " +
            "automatically on this computer.</p></html>"
        );

        welcome.add(welcomeText, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(background);

        center.add(cards, BorderLayout.NORTH);
        center.add(actions, BorderLayout.CENTER);
        center.add(welcome, BorderLayout.SOUTH);

        content.add(top, BorderLayout.NORTH);
        content.add(center, BorderLayout.CENTER);

        updateCounts();

        content.revalidate();
        content.repaint();
    }

    // GREEN ACTION BUTTONS

    private JButton actionButton(String text) {

        JButton button = new JButton(text);

        button.setUI(new BasicButtonUI());

        button.setBackground(green);
        button.setForeground(white);

        button.setFont(new Font("Arial", Font.BOLD, 14));

        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(40, 165, 120));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(green);
            }
        });

        return button;
    }

    // UPDATE DASHBOARD COUNTS

    private void updateCounts() {

        if (patientCount != null) {
            patientCount.setText(
                String.valueOf(data.patients.size())
            );

            doctorCount.setText(
                String.valueOf(data.doctors.size())
            );

            appointmentCount.setText(
                String.valueOf(data.appointments.size())
            );
        }
    }

    // PATIENT PAGE

    private void showPatients() {

        showRecords(
            "Patient Management",
            new String[]{
                "Patient ID", "Name", "Age",
                "Gender", "Phone", "Disease"
            },
            data.patients,
            "Patient"
        );
    }

    // DOCTOR PAGE

    private void showDoctors() {

        showRecords(
            "Doctor Management",
            new String[]{
                "Doctor ID", "Name",
                "Specialization", "Phone"
            },
            data.doctors,
            "Doctor"
        );
    }

    // APPOINTMENT PAGE

    private void showAppointments() {

        showRecords(
            "Appointment Management",
            new String[]{
                "Appointment ID", "Patient",
                "Doctor", "Date", "Time", "Status"
            },
            data.appointments,
            "Appointment"
        );
    }

    // COMMON RECORD MANAGEMENT PAGE

    private void showRecords(
        String title,
        String[] columns,
        ArrayList<String[]> records,
        String type
    ) {

        content.removeAll();
        content.setLayout(new BorderLayout(15, 15));

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setBackground(background);

        JLabel pageTitle = heading(title);

        JTextField search = new JTextField();
        search.setPreferredSize(new Dimension(250, 40));
        search.setFont(new Font("Arial", Font.PLAIN, 14));

        search.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(200, 220, 205)
                ),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            )
        );

        top.add(pageTitle, BorderLayout.WEST);
        top.add(search, BorderLayout.EAST);

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (String[] record : records) {
            model.addRow(record);
        }

        JTable table = new JTable(model);

        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        table.setSelectionBackground(lightGreen);
        table.setSelectionForeground(darkGreen);

        table.setGridColor(new Color(225, 235, 228));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();

        header.setPreferredSize(new Dimension(100, 42));

        header.setDefaultRenderer(
            (tbl, value, isSelected, hasFocus, row, column) -> {

                JLabel label = new JLabel(value.toString());

                label.setOpaque(true);
                label.setBackground(darkGreen);
                label.setForeground(white);

                label.setFont(
                    new Font("Arial", Font.BOLD, 13)
                );

                label.setHorizontalAlignment(
                    SwingConstants.CENTER
                );

                label.setBorder(
                    BorderFactory.createEmptyBorder(5, 8, 5, 8)
                );

                return label;
            }
        );

        TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        search.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {

                private void filter() {

                    String text = search.getText().trim();

                    if (text.isEmpty()) {
                        sorter.setRowFilter(null);
                    } else {
                        sorter.setRowFilter(
                            RowFilter.regexFilter(
                                "(?i)" +
                                java.util.regex.Pattern.quote(text)
                            )
                        );
                    }
                }

                public void insertUpdate(
                    javax.swing.event.DocumentEvent e
                ) {
                    filter();
                }

                public void removeUpdate(
                    javax.swing.event.DocumentEvent e
                ) {
                    filter();
                }

                public void changedUpdate(
                    javax.swing.event.DocumentEvent e
                ) {
                    filter();
                }
            }
        );

        JScrollPane scroll = new JScrollPane(table);

        scroll.setBorder(
            BorderFactory.createLineBorder(
                new Color(215, 230, 220)
            )
        );

        // TABLE ACTION BUTTONS

        JButton add = actionButton("+ Add New");
        JButton edit = actionButton("Edit Selected");

        JButton delete = new JButton("Delete Selected");

        delete.setUI(new BasicButtonUI());
        delete.setBackground(red);
        delete.setForeground(white);

        delete.setFont(new Font("Arial", Font.BOLD, 14));

        delete.setOpaque(true);
        delete.setContentAreaFilled(true);
        delete.setBorderPainted(false);
        delete.setFocusPainted(false);

        delete.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        delete.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 12, 5)
        );

        buttons.setBackground(background);

        buttons.add(add);
        buttons.add(edit);
        buttons.add(delete);

        // ADD RECORD

        add.addActionListener(e -> addRecord(type));

        // EDIT RECORD

        edit.addActionListener(e -> {

            int selected = table.getSelectedRow();

            if (selected == -1) {
                message("Please select a record to edit.");
                return;
            }

            int row = table.convertRowIndexToModel(selected);

            editRecord(type, records, model, row);
        });

        // DELETE RECORD

        delete.addActionListener(e -> {

            int selected = table.getSelectedRow();

            if (selected == -1) {
                message("Please select a record to delete.");
                return;
            }

            int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this record?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (answer == JOptionPane.YES_OPTION) {

                int row = table.convertRowIndexToModel(selected);

                records.remove(row);
                model.removeRow(row);

                data.save();
                updateCounts();

                message("Record deleted successfully!");
            }
        });

        content.add(top, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);

        content.revalidate();
        content.repaint();
    }

    // ADD RECORD

    private void addRecord(String type) {

        String[] values = showForm(type, null);

        if (values == null) {
            return;
        }

        ArrayList<String[]> records = getRecords(type);

        for (String[] record : records) {
            if (record[0].equalsIgnoreCase(values[0])) {
                message("This ID already exists. Use another ID.");
                return;
            }
        }

        records.add(values);

        data.save();
        updateCounts();

        refreshPage(type);

        message(type + " added successfully!");
    }

    // EDIT RECORD

    private void editRecord(
        String type,
        ArrayList<String[]> records,
        DefaultTableModel model,
        int row
    ) {

        String[] oldValues = records.get(row).clone();

        String[] newValues = showForm(type, oldValues);

        if (newValues == null) {
            return;
        }

        for (int i = 0; i < records.size(); i++) {

            if (i != row &&
                records.get(i)[0].equalsIgnoreCase(newValues[0])) {

                message("This ID already exists.");
                return;
            }
        }

        records.set(row, newValues);

        model.removeRow(row);
        model.insertRow(row, newValues);

        data.save();
        updateCounts();

        message(type + " updated successfully!");
    }

    // ADD / EDIT FORM

    private String[] showForm(String type, String[] oldValues) {

        String[] labels;
        String[] values;

        if (type.equals("Patient")) {

            labels = new String[]{
                "Patient ID", "Name", "Age",
                "Gender", "Phone", "Disease"
            };

            values = new String[]{
                "", "", "", "Male", "", ""
            };

        } else if (type.equals("Doctor")) {

            labels = new String[]{
                "Doctor ID", "Name",
                "Specialization", "Phone"
            };

            values = new String[]{
                "", "", "", ""
            };

        } else {

            labels = new String[]{
                "Appointment ID", "Patient",
                "Doctor", "Date", "Time", "Status"
            };

            values = new String[]{
                "", "", "", "", "", "Scheduled"
            };
        }

        if (oldValues != null) {
            values = oldValues.clone();
        }

        JPanel form = new JPanel(
            new GridLayout(labels.length, 2, 12, 14)
        );

        JTextField[] fields = new JTextField[labels.length];

        JComboBox<String> genderBox = null;
        JComboBox<String> statusBox = null;

        for (int i = 0; i < labels.length; i++) {

            JLabel label = new JLabel(labels[i] + ":");

            label.setFont(
                new Font("Arial", Font.BOLD, 13)
            );

            form.add(label);

            if (type.equals("Patient") && i == 3) {

                genderBox = new JComboBox<>(
                    new String[]{"Male", "Female", "Other"}
                );

                genderBox.setSelectedItem(values[i]);

                form.add(genderBox);

            } else if (type.equals("Appointment") && i == 5) {

                statusBox = new JComboBox<>(
                    new String[]{
                        "Scheduled", "Completed", "Cancelled"
                    }
                );

                statusBox.setSelectedItem(values[i]);

                form.add(statusBox);

            } else {

                fields[i] = new JTextField(values[i]);

                fields[i].setPreferredSize(
                    new Dimension(200, 30)
                );

                form.add(fields[i]);
            }
        }

        int result = JOptionPane.showConfirmDialog(
            this,
            form,
            (oldValues == null ? "Add " : "Edit ") + type,
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return null;
        }

        String[] output = new String[labels.length];

        for (int i = 0; i < labels.length; i++) {

            if (type.equals("Patient") && i == 3) {

                output[i] = genderBox.getSelectedItem().toString();

            } else if (type.equals("Appointment") && i == 5) {

                output[i] = statusBox.getSelectedItem().toString();

            } else {

                output[i] = fields[i].getText().trim();
            }
        }

        for (int i = 0; i < output.length; i++) {

            if (output[i].isEmpty()) {
                message("Please fill all the fields.");
                return null;
            }
        }

        if (type.equals("Patient")) {

            try {
                int age = Integer.parseInt(output[2]);

                if (age < 0 || age > 120) {
                    message("Enter a valid age.");
                    return null;
                }

            } catch (NumberFormatException e) {
                message("Age must be a number.");
                return null;
            }
        }

        return output;
    }

    // GET RECORD LIST

    private ArrayList<String[]> getRecords(String type) {

        if (type.equals("Patient")) {
            return data.patients;
        }

        if (type.equals("Doctor")) {
            return data.doctors;
        }

        return data.appointments;
    }

    // REFRESH CURRENT PAGE

    private void refreshPage(String type) {

        if (type.equals("Patient")) {
            showPatients();

        } else if (type.equals("Doctor")) {
            showDoctors();

        } else {
            showAppointments();
        }
    }

    // MESSAGE BOX

    private void message(String text) {

        JOptionPane.showMessageDialog(
            this,
            text,
            "MediCare",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
