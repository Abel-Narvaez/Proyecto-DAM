package pe.edu.cibertec.myfirebaseapp.ui.home.mis

import androidx.recyclerview.widget.RecyclerView
import pe.edu.cibertec.myfirebaseapp.databinding.ItemRecipeBinding

class MisRecetasViewHolder(
    private val binding: ItemRecipeBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(
        item: RecipeUi,
        onRead: (String) -> Unit,
        onContinue: (String) -> Unit
    ) {
        binding.txtTitle.text = item.title
        binding.txtPreview.text = item.description

        binding.btnRead.setOnClickListener { onRead(item.id) }
        binding.btnContinue.setOnClickListener { onContinue(item.id) }
    }
}
