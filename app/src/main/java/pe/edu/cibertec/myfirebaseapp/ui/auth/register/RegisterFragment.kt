package pe.edu.cibertec.myfirebaseapp.ui.auth.register

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch
import pe.edu.cibertec.myfirebaseapp.R
import pe.edu.cibertec.myfirebaseapp.data.remote.RegisterRequest
import pe.edu.cibertec.myfirebaseapp.data.remote.RetrofitClient
import pe.edu.cibertec.myfirebaseapp.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment(R.layout.fragment_register) {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentRegisterBinding.bind(view)

        binding.btnRegister.setOnClickListener { doRegister() }

        binding.btnGoLogin.setOnClickListener {
            findNavController().navigate(R.id.loginFragment)
        }
    }

    private fun doRegister() {
        val email = binding.edtEmail.text.toString().trim()
        val pass1 = binding.edtPassword.text.toString()
        val pass2 = binding.edtPassword2.text.toString()

        if (email.isBlank()) { toast("Escribe tu email"); return }
        if (pass1.length < 8) { toast("Password mínimo 8 caracteres"); return }
        if (pass1 != pass2) { toast("Las passwords no coinciden"); return }

        binding.btnRegister.isEnabled = false

        lifecycleScope.launch {
            try {
                val res = RetrofitClient.api.register(
                    RegisterRequest(email = email, password = pass1)
                )

                if (res.ok) {
                    toast("Cuenta creada ✅ Ahora inicia sesión")
                    findNavController().navigate(R.id.loginFragment)
                } else {
                    binding.btnRegister.isEnabled = true
                    toast("Error: ${res.error ?: "desconocido"}")
                }
            } catch (e: Exception) {
                binding.btnRegister.isEnabled = true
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
