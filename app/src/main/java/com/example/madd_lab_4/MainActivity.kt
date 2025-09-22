package com.example.madd_lab_4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var etTodo: EditText
    private lateinit var btnAdd: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TodoAdapter

    private val todoList = mutableListOf<TodoModel>()
    private var idCounter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTodo = findViewById(R.id.etTodo)
        btnAdd = findViewById(R.id.btnAdd)
        recyclerView = findViewById(R.id.recyclerView)

        adapter = TodoAdapter(todoList,
            onDelete = { id -> deleteTodo(id) },
            onUpdate = { id, newText -> updateTodo(id, newText) }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAdd.setOnClickListener {
            val text = etTodo.text.toString()
            if (text.isNotEmpty()) {
                todoList.add(TodoModel(idCounter++, text))
                adapter.notifyDataSetChanged()
                etTodo.text.clear()
            }
        }
    }

    private fun deleteTodo(id: Int) {
        val item = todoList.find { it.id == id }
        todoList.remove(item)
        adapter.notifyDataSetChanged()
    }

    private fun updateTodo(id: Int, newText: String) {
        val item = todoList.find { it.id == id }
        item?.title = newText
        adapter.notifyDataSetChanged()
    }
}