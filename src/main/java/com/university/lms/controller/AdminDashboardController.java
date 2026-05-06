package com.university.lms.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import com.university.lms.model.Book;
import com.university.lms.service.LibraryService;

public class AdminDashboardController {

    @FXML
    private TextField bookTitleField;
    
    @FXML
    private TextField bookAuthorField;

    @FXML
    private TextField bookIsbnField;

    @FXML
    private TextField bookPriceField;

    @FXML
    private TextField bookCopiesField;

    @FXML
    private TableView<Book> bookTable;

    @FXML
    private TableColumn<Book, String> titleColumn;
    @FXML
    private TableColumn<Book, String> authorColumn;
    @FXML
    private TableColumn<Book, String> isbnColumn;
    @FXML
    private TableColumn<Book, Double> priceColumn;
    @FXML
    private TableColumn<Book, Integer> copiesColumn;

    private ObservableList<Book> bookList = FXCollections.observableArrayList();
    private LibraryService libraryService;

    // Dependency Injection method (called manually or via a framework)
    public void setLibraryService(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @FXML
    public void initialize() {
        // Map Book properties to TableColumns
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        isbnColumn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        copiesColumn.setCellValueFactory(new PropertyValueFactory<>("availableCopies"));

        // Set the data source
        bookTable.setItems(bookList);

        // Add some dummy data so you can see it working immediately
        bookList.add(new Book("The Lord of the Rings", "J.R.R. Tolkien", "978-0544003415", 25.99, 5));
        bookList.add(new Book("Clean Code", "Robert C. Martin", "978-0132350884", 40.00, 3));
    }

    @FXML
    private void handleAddBook() {
        String title = bookTitleField.getText();
        String author = bookAuthorField.getText();
        String isbn = bookIsbnField.getText();
        
        try {
            double price = Double.parseDouble(bookPriceField.getText());
            int copies = Integer.parseInt(bookCopiesField.getText());
            
            if (title != null && !title.trim().isEmpty() && author != null && !author.trim().isEmpty()) {
                Book newBook = new Book(title, author, isbn, price, copies);
                
                // Add to UI list
                bookList.add(newBook);
                
                // Clear input fields
                bookTitleField.clear();
                bookAuthorField.clear();
                bookIsbnField.clear();
                bookPriceField.clear();
                bookCopiesField.clear();
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format for price or copies.");
        }
    }

    @FXML
    private void handleDeleteBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            bookList.remove(selected);
        }
    }
}
