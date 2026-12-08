
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("NoteYourSelf - Personal Notes");

        frame.setSize(900, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Tieu de
        JLabel title = new JLabel("NoteYourSelf - My Notes");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        // Danh sach ghi chu
        DefaultListModel<String> noteModel =
                new DefaultListModel<>();

        JList<String> noteList = new JList<>(noteModel);

        JScrollPane listScroll =
                new JScrollPane(noteList);

        listScroll.setPreferredSize(new Dimension(220, 0));

        // O nhap tieu de
        JTextField titleInput = new JTextField();

        // O nhap noi dung
        JTextArea contentInput = new JTextArea();

        contentInput.setLineWrap(true);
        contentInput.setWrapStyleWord(true);

        JScrollPane contentScroll =
                new JScrollPane(contentInput);

        // Khu vuc tieu de ghi chu
        JPanel titlePanel = new JPanel(new BorderLayout(5, 5));

        titlePanel.add(
                new JLabel("Note Title:"),
                BorderLayout.NORTH
        );

        titlePanel.add(titleInput, BorderLayout.CENTER);

        // Khu vuc noi dung
        JPanel contentPanel = new JPanel(new BorderLayout(5, 5));

        contentPanel.add(
                new JLabel("Content:"),
                BorderLayout.NORTH
        );

        contentPanel.add(contentScroll, BorderLayout.CENTER);

        // Khu vuc soan thao
        JPanel editor = new JPanel(new BorderLayout(5, 10));

        editor.add(titlePanel, BorderLayout.NORTH);
        editor.add(contentPanel, BorderLayout.CENTER);

        // Cac nut chuc nang
        JButton addButton = new JButton("Add Note");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");

        JPanel buttons = new JPanel();

        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);

// Chuc nang Add Note
        addButton.addActionListener(e -> {

            String noteTitle = titleInput.getText().trim();
            String noteContent = contentInput.getText().trim();

            // Kiem tra du lieu
            if (noteTitle.isEmpty() || noteContent.isEmpty()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please enter both title and content!"
                );

                return;
            }

            // Them ghi chu vao danh sach
            noteModel.addElement(noteTitle);

            // Xoa noi dung sau khi them
            titleInput.setText("");
            contentInput.setText("");

            // Thong bao thanh cong
            JOptionPane.showMessageDialog(
                    frame,
                    "Note added successfully!"
            );
        });

        // Khu vuc ben phai
        JPanel rightPanel = new JPanel(new BorderLayout(5, 10));

        rightPanel.add(editor, BorderLayout.CENTER);
        rightPanel.add(buttons, BorderLayout.SOUTH);

        // Bo cuc chinh
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(listScroll, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        frame.add(mainPanel);

        frame.setVisible(true);
    }
}
