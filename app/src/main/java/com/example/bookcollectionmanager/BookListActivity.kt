// Student ID: 2024eb02530
package com.example.bookcollectionmanager

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bookcollectionmanager.databinding.ActivityBookListBinding

/**
 * BookListActivity - Displays all stored books from the SQLite database.
 * Uses a RecyclerView with BookAdapter to show Book Title and Author Name
 * for each saved book record. Shows an empty state when no books exist.
 *
 * Student ID: 2024eb02530
 */
class BookListActivity : AppCompatActivity() {

    // View Binding for activity_book_list.xml
    private lateinit var binding: ActivityBookListBinding

    // Database helper instance for retrieving book records
    private lateinit var databaseHelper: DatabaseHelper

    // Adapter for the RecyclerView
    private lateinit var bookAdapter: BookAdapter

    // List of books retrieved from the database
    private var bookList = listOf<Book>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize View Binding
        binding = ActivityBookListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize DatabaseHelper
        databaseHelper = DatabaseHelper(this)

        // Set up back button click listener
        binding.buttonBack.setOnClickListener {
            finish()
        }

        // Set up RecyclerView
        setupRecyclerView()

        // Load and display books from the database
        loadBooks()
    }

    override fun onResume() {
        super.onResume()
        // Refresh the book list when the activity resumes
        loadBooks()
    }

    /**
     * Configures the RecyclerView with a LinearLayoutManager
     * and initializes the BookAdapter.
     */
    private fun setupRecyclerView() {
        binding.recyclerViewBooks.layoutManager = LinearLayoutManager(this)
    }

    /**
     * Retrieves all books from the database and updates the RecyclerView.
     * Shows the empty state layout if no books are found,
     * otherwise displays the book list.
     */
    private fun loadBooks() {
        // Retrieve all books from the database
        bookList = databaseHelper.getAllBooks()

        if (bookList.isEmpty()) {
            // Show empty state, hide RecyclerView
            binding.layoutEmptyState.visibility = View.VISIBLE
            binding.recyclerViewBooks.visibility = View.GONE
        } else {
            // Hide empty state, show RecyclerView
            binding.layoutEmptyState.visibility = View.GONE
            binding.recyclerViewBooks.visibility = View.VISIBLE

            // Create and set the adapter with the book list
            bookAdapter = BookAdapter(bookList)
            binding.recyclerViewBooks.adapter = bookAdapter
        }

        // Update the book count in the header
        val countText = if (bookList.size == 1) "1 book" else "${bookList.size} books"
        binding.textViewBookCount.text = countText
    }
}
