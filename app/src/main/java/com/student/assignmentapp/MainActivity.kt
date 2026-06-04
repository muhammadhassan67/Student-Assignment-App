package com.student.assignmentapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AssignmentAdapter
    private val assignmentList = mutableListOf<Assignment>()
    private val filteredList = mutableListOf<Assignment>()
    private var idCounter = 0
    private var currentFilter = "All"

    private lateinit var tvTotal: TextView
    private lateinit var tvPending: TextView
    private lateinit var tvCompleted: TextView
    private lateinit var etSearch: EditText
    private lateinit var btnAll: Button
    private lateinit var btnFilterPending: Button
    private lateinit var btnFilterCompleted: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Views
        tvTotal = findViewById(R.id.tvTotal)
        tvPending = findViewById(R.id.tvPending)
        tvCompleted = findViewById(R.id.tvCompleted)
        etSearch = findViewById(R.id.etSearch)
        btnAll = findViewById(R.id.btnAll)
        btnFilterPending = findViewById(R.id.btnFilterPending)
        btnFilterCompleted = findViewById(R.id.btnFilterCompleted)

        // RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = AssignmentAdapter(filteredList) { position ->
            val item = filteredList[position]
            assignmentList.remove(item)
            adapter.deleteItem(position)
            updateStats()
            applyFilter()
        }
        recyclerView.adapter = adapter

        // FAB animation + click
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)
        val pulseAnim = AnimationUtils.loadAnimation(this, R.anim.pulse)
        fabAdd.startAnimation(pulseAnim)
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddAssignmentActivity::class.java)
            startActivityForResult(intent, 1)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }

        // Search
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                applyFilter()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Filter Buttons
        btnAll.setOnClickListener {
            currentFilter = "All"
            updateFilterButtons()
            applyFilter()
        }

        btnFilterPending.setOnClickListener {
            currentFilter = "Pending"
            updateFilterButtons()
            applyFilter()
        }

        btnFilterCompleted.setOnClickListener {
            currentFilter = "Completed"
            updateFilterButtons()
            applyFilter()
        }

        // Slide up animation on start
        val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up)
        recyclerView.startAnimation(slideUp)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            val title = data.getStringExtra("title") ?: ""
            val subject = data.getStringExtra("subject") ?: ""
            val dueDate = data.getStringExtra("dueDate") ?: ""
            val status = data.getStringExtra("status") ?: "Pending"

            val assignment = Assignment(idCounter++, title, subject, dueDate, status)
            assignmentList.add(assignment)
            updateStats()
            applyFilter()
        }
    }

    private fun applyFilter() {
        val query = etSearch.text.toString().trim().lowercase()
        filteredList.clear()

        val tempList = when (currentFilter) {
            "Pending" -> assignmentList.filter { it.status == "Pending" }
            "Completed" -> assignmentList.filter { it.status == "Completed" }
            else -> assignmentList.toList()
        }

        if (query.isEmpty()) {
            filteredList.addAll(tempList)
        } else {
            filteredList.addAll(tempList.filter {
                it.title.lowercase().contains(query) ||
                        it.subject.lowercase().contains(query)
            })
        }

        adapter.notifyDataSetChanged()
    }

    private fun updateFilterButtons() {
        val activeColor = getColor(R.color.navy_blue)
        val inactiveColor = getColor(R.color.border_color)
        val activeText = getColor(R.color.white)
        val inactiveText = getColor(R.color.navy_blue)

        btnAll.backgroundTintList = android.content.res.ColorStateList.valueOf(
            if (currentFilter == "All") activeColor else inactiveColor)
        btnAll.setTextColor(if (currentFilter == "All") activeText else inactiveText)

        btnFilterPending.backgroundTintList = android.content.res.ColorStateList.valueOf(
            if (currentFilter == "Pending") activeColor else inactiveColor)
        btnFilterPending.setTextColor(if (currentFilter == "Pending") activeText else inactiveText)

        btnFilterCompleted.backgroundTintList = android.content.res.ColorStateList.valueOf(
            if (currentFilter == "Completed") activeColor else inactiveColor)
        btnFilterCompleted.setTextColor(if (currentFilter == "Completed") activeText else inactiveText)
    }

    private fun updateStats() {
        tvTotal.text = assignmentList.size.toString()
        tvPending.text = assignmentList.count { it.status == "Pending" }.toString()
        tvCompleted.text = assignmentList.count { it.status == "Completed" }.toString()
    }
}