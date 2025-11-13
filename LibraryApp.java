import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class LibraryApp {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();

        JFrame frame = new JFrame("Library System");
        frame.setSize(600, 500);
        frame.setLayout(null);

        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField searchField = new JTextField();
        JTextArea display = new JTextArea();
        display.setEditable(false);

        JButton addBtn = new JButton("Add Book");
        JButton issueBtn = new JButton("Issue Book");
        JButton returnBtn = new JButton("Return Book");
        JButton searchBtn = new JButton("Search");

        titleField.setBounds(50, 30, 200, 30);
        authorField.setBounds(270, 30, 200, 30);
        addBtn.setBounds(480, 30, 100, 30);
        issueBtn.setBounds(50, 70, 120, 30);
        returnBtn.setBounds(180, 70, 120, 30);
        searchField.setBounds(310, 70, 160, 30);
        searchBtn.setBounds(480, 70, 100, 30);
        display.setBounds(50, 120, 500, 300);

        frame.add(titleField);
        frame.add(authorField);
        frame.add(addBtn);
        frame.add(issueBtn);
        frame.add(returnBtn);
        frame.add(searchField);
        frame.add(searchBtn);
        frame.add(display);

        addBtn.addActionListener(e -> {
            String title = titleField.getText();
            String author = authorField.getText();
            if (!title.isEmpty() && !author.isEmpty()) {
                manager.addBook(new Book(title, author));
                display.setText("Book added!\n\n" + getBooksText(manager.getBooks()));
            }
        });

        issueBtn.addActionListener(e -> {
            String title = titleField.getText();
            if (manager.issueBook(title)) {
                display.setText("Book issued!\n\n" + getBooksText(manager.getBooks()));
            } else {
                display.setText("Book not available!\n\n" + getBooksText(manager.getBooks()));
            }
        });

        returnBtn.addActionListener(e -> {
            String title = titleField.getText();
            if (manager.returnBook(title)) {
                display.setText("Book returned!\n\n" + getBooksText(manager.getBooks()));
            } else {
                display.setText("Book not found or not issued.\n\n" + getBooksText(manager.getBooks()));
            }
        });

        searchBtn.addActionListener(e -> {
            String keyword = searchField.getText();
            List<Book> result = manager.search(keyword);
            display.setText("Search Results:\n\n" + getBooksText(result));
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private static String getBooksText(List<Book> books) {
        StringBuilder sb = new StringBuilder();
        for (Book book : books) {
            sb.append(book).append("\n");
        }
        return sb.toString();
    }
}
