import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Library extends JPanel {
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public Library() {
        setLayout(new BorderLayout());

        // Initialize table model and JTable
        String[] columnNames = {"Title", "Author", "ISBN", "Genre", "Availability"};
        tableModel = new DefaultTableModel(columnNames, 0);
        bookTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        // Add search components
        JPanel searchPanel = new JPanel();
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchBooks();
            }
        });

        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // Add components to the main panel
        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void searchBooks() {
        String query = searchField.getText().toLowerCase();
        // Implement search logic here
        // For now, just show a message dialog (replace this with actual search)
        if (query.isEmpty()) {
            showErrorDialog("Please enter a search term.");
        } else {
            // Search logic goes here (e.g., filter the table)
            JOptionPane.showMessageDialog(this, "Searching for: " + query);
        }
    }

    private void showConfirmationDialog(String message) {
        int response = JOptionPane.showConfirmDialog(this, message, "Confirm", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            // Proceed with action (e.g., delete book)
        }
    }

    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Method to add a book to the table
    public void addBook(String title, String author, String isbn, String genre, boolean available) {
        tableModel.addRow(new Object[]{title, author, isbn, genre, available ? "Yes" : "No"});
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Book List");
        Library bookListPanel = new Library();

        // Sample data
        bookListPanel.addBook("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", "Fiction", true);
        bookListPanel.addBook("1984", "George Orwell", "9780451524935", "Dystopian", false);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(bookListPanel);
        frame.setSize(600, 400);
        frame.setVisible(true);
    }
}