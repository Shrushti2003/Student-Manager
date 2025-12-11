import javax.swing.*;
import java.awt.*;

public class StudentManagerUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Student Manager");
            frame.setSize(400, 400);
            frame.setLayout(new GridLayout(6, 1, 10, 10));
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JButton addBtn = new JButton("Add Student");
            JButton viewBtn = new JButton("View Students");
            JButton updateBtn = new JButton("Update Student");
            JButton deleteBtn = new JButton("Delete Student");
            JButton exitBtn = new JButton("Exit");

            frame.add(addBtn);
            frame.add(viewBtn);
            frame.add(updateBtn);
            frame.add(deleteBtn);
            frame.add(exitBtn);

            addBtn.addActionListener(e -> {
                JTextField idField = new JTextField();
                JTextField nameField = new JTextField();
                JTextField emailField = new JTextField();
                JTextField courseField = new JTextField();

                Object[] fields = {
                    "ID:", idField,
                    "Name:", nameField,
                    "Email:", emailField,
                    "Course:", courseField
                };

                int result = JOptionPane.showConfirmDialog(null, fields, "Enter Student Details", JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    StudentManagerDB.insertStudent(idField.getText(), nameField.getText(), emailField.getText(), courseField.getText());
                    JOptionPane.showMessageDialog(frame, "Student added successfully!");
                }
            });

            viewBtn.addActionListener(e -> {
                String allStudents = StudentManagerDB.getAllStudents();
                JOptionPane.showMessageDialog(frame, allStudents.isEmpty() ? "No data found." : allStudents);
            });

            updateBtn.addActionListener(e -> {
                JTextField idField = new JTextField();
                JTextField nameField = new JTextField();
                JTextField emailField = new JTextField();
                JTextField courseField = new JTextField();

                Object[] fields = {
                    "ID (to update):", idField,
                    "New Name:", nameField,
                    "New Email:", emailField,
                    "New Course:", courseField
                };

                int result = JOptionPane.showConfirmDialog(null, fields, "Update Student Details", JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    StudentManagerDB.updateStudentById(idField.getText(), nameField.getText(), emailField.getText(), courseField.getText());
                    JOptionPane.showMessageDialog(frame, "Student updated successfully!");
                }
            });

            deleteBtn.addActionListener(e -> {
                String id = JOptionPane.showInputDialog(frame, "Enter ID of student to delete:");
                if (id != null && !id.trim().isEmpty()){
                    StudentManagerDB.deleteStudentById(id.trim());
                    JOptionPane.showMessageDialog(frame, "Student deleted successfully!");
                }
            });

            exitBtn.addActionListener(e -> System.exit(0));

            frame.setVisible(true);
        });
    }
}
    
    
        