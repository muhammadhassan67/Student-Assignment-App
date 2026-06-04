package com.student.assignmentapp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddAssignmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_assignment)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etSubject = findViewById<EditText>(R.id.etSubject)
        val etDueDate = findViewById<EditText>(R.id.etDueDate)
        val spinnerStatus = findViewById<Spinner>(R.id.spinnerStatus)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        // Spinner setup
        val statusList = listOf("Pending", "Completed")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerStatus.adapter = adapter

        // Back button
        btnBack.setOnClickListener {
            finish()
        }

        // Save button
        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val subject = etSubject.text.toString().trim()
            val dueDate = etDueDate.text.toString().trim()
            val status = spinnerStatus.selectedItem.toString()

            if (title.isEmpty() || subject.isEmpty() || dueDate.isEmpty()) {
                Toast.makeText(this, "Please fill all fields!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent()
            intent.putExtra("title", title)
            intent.putExtra("subject", subject)
            intent.putExtra("dueDate", dueDate)
            intent.putExtra("status", status)
            setResult(RESULT_OK, intent)
            finish()
        }
    }
}