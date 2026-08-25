package com.example.mvvmdemo.presentation.ui.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mvvmdemo.databinding.ItemLanguageBinding
import com.example.mvvmdemo.domain.model.Language

class LanguageAdapter(
    private var languages: List<Language>,
    private val onItemClick: (Language) -> Unit
) : RecyclerView.Adapter<LanguageAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemLanguageBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLanguageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val language = languages[position]

        holder.binding.apply {
            tvTitle.text = language.title
            tvCode.text = language.code

            llMain.setOnClickListener { onItemClick(language) }
        }
    }

    override fun getItemCount() = languages.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newLanguages: List<Language>) {
        languages = newLanguages
        notifyDataSetChanged()
    }
}
