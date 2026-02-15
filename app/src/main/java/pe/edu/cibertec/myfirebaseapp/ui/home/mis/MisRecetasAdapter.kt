package pe.edu.cibertec.myfirebaseapp.ui.home.mis

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import pe.edu.cibertec.myfirebaseapp.databinding.ItemRecipeBinding

class MisRecetasAdapter(
    private val onRead: (String) -> Unit,
    private val onContinue: (String) -> Unit
) : ListAdapter<RecipeUi, MisRecetasViewHolder>(DiffCallback) {

    object DiffCallback : DiffUtil.ItemCallback<RecipeUi>() {
        override fun areItemsTheSame(oldItem: RecipeUi, newItem: RecipeUi): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: RecipeUi, newItem: RecipeUi): Boolean =
            oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MisRecetasViewHolder {
        val binding = ItemRecipeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MisRecetasViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MisRecetasViewHolder, position: Int) {
        holder.bind(getItem(position), onRead, onContinue)
    }
}
