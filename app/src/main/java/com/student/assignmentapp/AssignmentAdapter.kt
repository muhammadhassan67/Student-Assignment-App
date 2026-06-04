package com.student.assignmentapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AssignmentAdapter(
    private val assignments: MutableList<Assignment>,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<AssignmentAdapter.AssignmentViewHolder>() {

    inner class AssignmentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvSubject: TextView = itemView.findViewById(R.id.tvSubject)
        val tvDueDate: TextView = itemView.findViewById(R.id.tvDueDate)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AssignmentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_assignment, parent, false)
        return AssignmentViewHolder(view)
    }

    override fun onBindViewHolder(holder: AssignmentViewHolder, position: Int) {
        val assignment = assignments[position]

        // Item animation
        val animation = AnimationUtils.loadAnimation(
            holder.itemView.context, R.anim.item_animation
        )
        holder.itemView.startAnimation(animation)

        holder.tvTitle.text = assignment.title
        holder.tvSubject.text = "📚 ${assignment.subject}"
        holder.tvDueDate.text = "📅 Due: ${assignment.dueDate}"
        holder.tvStatus.text = assignment.status

        if (assignment.status == "Completed") {
            holder.tvStatus.setBackgroundColor(
                holder.itemView.context.getColor(R.color.blue_mid)
            )
            holder.tvStatus.text = "✅ Completed"
        } else {
            holder.tvStatus.setBackgroundColor(
                holder.itemView.context.getColor(R.color.blue_accent)
            )
            holder.tvStatus.text = "⏳ Pending"
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(position)
        }
    }

    override fun getItemCount(): Int = assignments.size

    fun deleteItem(position: Int) {
        assignments.removeAt(position)
        notifyItemRemoved(position)
    }
}