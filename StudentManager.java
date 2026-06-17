import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentManager extends JFrame 
{

    private ArrayList<Student> studentList = new ArrayList<>();
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> studentJList = new JList<>(listModel);

    private JTextField idField = new JTextField(5);
    private JTextField nameField = new JTextField(10);

    public StudentManager() {
        setTitle("Student Manager");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Top input panel
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Set");
        JButton deleteButton = new JButton("Delete");

        inputPanel.add(addButton);
        inputPanel.add(updateButton);
        inputPanel.add(deleteButton);

        // Add scrollable list
        JScrollPane scrollPane = new JScrollPane(studentJList);

        // Add panels to frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        studentJList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int index = studentJList.getSelectedIndex();
                if (index >= 0) {
                    Student s = studentList.get(index);
                    idField.setText(String.valueOf(s.getId()));
                    nameField.setText(s.getName());
                }
            }
        });

        setVisible(true);
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();

            Student s = new Student(id, name);
            studentList.add(s);
            listModel.addElement(s.toString());

            clearFields();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID");
        }
    }

    private void updateStudent() {
        int index = studentJList.getSelectedIndex();
        if (index >= 0) {
            String newName = nameField.getText();
            Student s = studentList.get(index);
            s.setName(newName);
            listModel.set(index, s.toString());

            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a student to update.");
        }
    }

    private void deleteStudent() {
        int index = studentJList.getSelectedIndex();
        if (index >= 0) {
            studentList.remove(index);
            listModel.remove(index);

            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a student to delete.");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
    }

    public static void main(String[] args) {
        new StudentManager();
    }
}
