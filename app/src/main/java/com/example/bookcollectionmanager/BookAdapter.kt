// Student ID: 2024eb02530
package com.example.bookcollectionmanager

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * BookAdapter - RecyclerView adapter for displaying book items in a list.
 * Each item shows a numbered badge, the book title, and the author name
 * in a Material Design card layout.
 *
 * Student ID: 2024eb02530
 */
class BookAdapter(private val bookList: List<Book>) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    /**
     * ViewHolder class that holds references to the views in each item layout.
     */
    class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewBookNumber: TextView = itemView.findViewById(R.id.textViewBookNumber)
        val textViewTitle: TextView = itemView.findViewById(R.id.textViewTitle)
        val textViewAuthor: TextView = itemView.findViewById(R.id.textViewAuthor)
    }

    /**
     * Creates new ViewHolder instances for the RecyclerView.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    /**
     * Binds data from the book list to the ViewHolder at the given position.
     */
    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = bookList[position]
        holder.textViewBookNumber.text = (position + 1).toString()
        holder.textViewTitle.text = book.title
        holder.textViewAuthor.text = book.author
    }

    /**
     * Returns the total number of books in the list.
     */
    override fun getItemCount(): Int = bookList.size
}
