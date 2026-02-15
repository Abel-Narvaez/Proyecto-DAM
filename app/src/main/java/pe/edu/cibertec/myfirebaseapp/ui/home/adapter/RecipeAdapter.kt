package pe.edu.cibertec.myfirebaseapp.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import pe.edu.cibertec.myfirebaseapp.databinding.ItemRecipeBinding
import pe.edu.cibertec.myfirebaseapp.ui.home.model.RecipeUiModel

class RecipeAdapter(
    private val onRead: (String) -> Unit,
    private val onContinue: (String) -> Unit
) : ListAdapter<RecipeUiModel, RecipeAdapter.RecipeViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecipeViewHolder {
        val binding = ItemRecipeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RecipeViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: RecipeViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position), onRead, onContinue)
    }

    class RecipeViewHolder(
        private val binding: ItemRecipeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(
            item: RecipeUiModel,
            onRead: (String) -> Unit,
            onContinue: (String) -> Unit
        ) {
            binding.txtTitle.text = item.title
            binding.txtPreview.text = item.preview

            binding.btnRead.setOnClickListener {
                onRead(item.id)
            }

            binding.btnContinue.setOnClickListener {
                onContinue(item.id)
            }
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<RecipeUiModel>() {
            override fun areItemsTheSame(
                oldItem: RecipeUiModel,
                newItem: RecipeUiModel
            ): Boolean = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: RecipeUiModel,
                newItem: RecipeUiModel
            ): Boolean = oldItem == newItem
        }
    }
}
