package pe.edu.cibertec.myfirebaseapp.ui.home.publico

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import pe.edu.cibertec.myfirebaseapp.R
import pe.edu.cibertec.myfirebaseapp.core.utils.AuthManager
import pe.edu.cibertec.myfirebaseapp.ui.home.adapter.RecipeAdapter

class PublicoFragment : Fragment(R.layout.fragment_publico) {

    private lateinit var adapter: RecipeAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ✅ Adapter SOLO para emitir clicks
        adapter = RecipeAdapter(
            onRead = { recipeId ->
                goToReader(recipeId)
            },
            onContinue = { recipeId ->
                goToReader(recipeId)
            }
        )

        // ❗ NO conectamos RecyclerView aquí
        // ❗ NO usamos IDs
        // ❗ NO usamos lifecycleScope
        // ❗ NO usamos binding
    }

    /**
     * 🔑 LEER → si logueado entra a Reader
     * 🔑 si NO → Login recordando el artículo
     */
    private fun goToReader(recipeId: String) {

        val navController = findNavController()

        if (AuthManager.isLoggedIn()) {
            navController.navigate(
                R.id.readerFragment,
                Bundle().apply {
                    putString("recipeId", recipeId)
                }
            )
        } else {
            navController.navigate(
                R.id.loginFragment,
                Bundle().apply {
                    putInt("returnDestinationId", R.id.readerFragment)
                    putString("returnRecipeId", recipeId)
                }
            )
        }
    }
}
