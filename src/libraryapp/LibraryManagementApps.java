package libraryapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LibraryManagementApps extends javax.swing.JFrame {

    private BookCollection collection;
    private JTextArea displayArea;
    private JTextField idField, titleField, authorField;

    public LibraryManagementApps() {
        initComponents();
        customUI();   // <-- we add our GUI here
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }

    // -------------------------------
    // ⭐ YOUR CUSTOM GUI STARTS HERE
    // -------------------------------
    private void customUI() {

        setTitle("Library Management System");
        setSize(600, 400);
        setLayout(new BorderLayout());

        collection = new BookCollection();

        // ----- TOP PANEL (input fields) -----
        JPanel top = new JPanel();
        top.setLayout(new GridLayout(3, 2));

        top.add(new JLabel("Book ID:"));
        idField = new JTextField();
        top.add(idField);

        top.add(new JLabel("Title:"));
        titleField = new JTextField();
        top.add(titleField);

        top.add(new JLabel("Author:"));
        authorField = new JTextField();
        top.add(authorField);

        add(top, BorderLayout.NORTH);

        // ----- CENTER AREA (text display) -----
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // ----- BOTTOM BUTTONS -----
        JPanel bottom = new JPanel();

        JButton addBtn = new JButton("Add Book");
        JButton showBtn = new JButton("Show All Books");
        JButton borrowBtn = new JButton("Borrow Book");

        bottom.add(addBtn);
        bottom.add(showBtn);
        bottom.add(borrowBtn);

        add(bottom, BorderLayout.SOUTH);

        // ----- BUTTON ACTIONS -----
        addBtn.addActionListener(e -> addBook());
        showBtn.addActionListener(e -> showBooks());
        borrowBtn.addActionListener(e -> borrowBook());
    }

    private void addBook() {
        try {
            int id = Integer.parseInt(idField.getText());
            String title = titleField.getText();
            String author = authorField.getText();

            collection.addBook(new Book(id, title, author));
            displayArea.setText("Book Added Successfully!");
        } catch (Exception ex) {
            displayArea.setText("Error: " + ex.getMessage());
        }
    }

    private void showBooks() {
        displayArea.setText(collection.toString());
    }

    private void borrowBook() {
        try {
            int id = Integer.parseInt(idField.getText());
            Book b = collection.getBook(id);
            b.borrow();
            displayArea.setText("Borrowed: " + b.getTitle());
        } catch (NumberFormatException | BookNotAvailableException | InvalidBookIdException ex) {
            displayArea.setText("Error: " + ex.getMessage());
        }
    }
}
