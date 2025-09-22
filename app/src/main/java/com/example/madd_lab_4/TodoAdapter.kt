package com.example.madd_lab_4

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TodoAdapter(
    private val todoList: MutableList<TodoModel>,
    private val onDelete: (Int) -> Unit,
    private val onUpdate: (Int, String) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    inner class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val todoText: TextView = itemView.findViewById(R.id.tvTodo)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
        val btnUpdate: Button = itemView.findViewById(R.id.btnUpdate)
        val etUpdate: EditText = itemView.findViewById(R.id.etUpdate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo = todoList[position]
        holder.todoText.text = todo.title

        // Delete action
        holder.btnDelete.setOnClickListener {
            onDelete(todo.id)
        }

        // Update action
        holder.btnUpdate.setOnClickListener {
            val newText = holder.etUpdate.text.toString()
            if (newText.isNotEmpty()) {
                onUpdate(todo.id, newText)
                holder.etUpdate.text.clear()
            }
        }
    }

    override fun getItemCount(): Int = todoList.size
}