package pe.edu.cibertec.myfirebaseapp.ui.home.create

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch
import pe.edu.cibertec.myfirebaseapp.R
import pe.edu.cibertec.myfirebaseapp.data.local.SessionManager
import pe.edu.cibertec.myfirebaseapp.data.remote.CreateRecipeRequest
import pe.edu.cibertec.myfirebaseapp.data.remote.RetrofitClient
import pe.edu.cibertec.myfirebaseapp.databinding.FragmentCreateRecipeBinding

class CreateRecipeFragment : Fragment(R.layout.fragment_create_recipe) {

    private var _binding: FragmentCreateRecipeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCreateRecipeBinding.bind(view)

        // Selección por defecto (Privado)
        if (binding.toggleVisibility.checkedButtonId == View.NO_ID) {
            binding.toggleVisibility.check(R.id.btnPrivate)
        }

        binding.btnSave.setOnClickListener { saveRecipe() }
    }

    private fun saveRecipe() {
        val title = binding.edtTitle.text.toString().trim()
        val description = binding.edtDescription.text.toString().trim()

        if (title.isBlank()) {
            toast("Escribe un título")
            return
        }

        val session = SessionManager(requireContext())

        // ✅ Validar token (sesión)
        if (!session.isTokenValid()) {
            toast("Debes iniciar sesión")
            findNavController().navigate(R.id.loginFragment)
            return
        }

        // Visibilidad
        val visibility = when (binding.toggleVisibility.checkedButtonId) {
            R.id.btnPublic -> "public"
            else -> "private"
        }

        binding.btnSave.isEnabled = false

        lifecycleScope.launch {
            try {
                val request = CreateRecipeRequest(
                    title = title,
                    description = description,
                    visibility = visibility,
                    createdAt = System.currentTimeMillis() / 1000
                )

                // ✅ El token viaja en HEADER por interceptor (Authorization: Bearer ...)
                val response = RetrofitClient.api.createRecipe(request)

                if (response.ok) {
                    toast("Receta guardada (ID ${response.id})")
                    findNavController().popBackStack()
                } else {
                    binding.btnSave.isEnabled = true
                    toast("Error: ${response.error ?: "desconocido"}")
                }
            } catch (e: Exception) {
                binding.btnSave.isEnabled = true
                toast("Fallo API: ${e.message}")
            }
        }
    }

    private fun toast(msg: String) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
