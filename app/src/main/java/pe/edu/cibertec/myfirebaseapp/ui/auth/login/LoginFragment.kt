package pe.edu.cibertec.myfirebaseapp.ui.auth.login

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch
import pe.edu.cibertec.myfirebaseapp.R
import pe.edu.cibertec.myfirebaseapp.data.local.SessionManager
import pe.edu.cibertec.myfirebaseapp.data.remote.LoginRequest
import pe.edu.cibertec.myfirebaseapp.data.remote.RetrofitClient
import pe.edu.cibertec.myfirebaseapp.databinding.FragmentLoginBinding

class LoginFragment : Fragment(R.layout.fragment_login) {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentLoginBinding.bind(view)

        binding.btnLogin.setOnClickListener { doLogin() }

        binding.btnGoRegister.setOnClickListener {
            findNavController().navigate(R.id.registerFragment)
        }
    }

    private fun doLogin() {
        val email = binding.edtEmail.text.toString().trim()
        val pass = binding.edtPassword.text.toString()

        if (email.isBlank()) { toast("Escribe tu email"); return }
        if (pass.isBlank()) { toast("Escribe tu password"); return }

        binding.btnLogin.isEnabled = false

        lifecycleScope.launch {
            try {
                val res = RetrofitClient.api.login(LoginRequest(email, pass))

                if (res.ok && !res.token.isNullOrBlank() && res.expiresAt != null) {
                    SessionManager(requireContext()).saveToken(res.token!!, res.expiresAt!!)
                    toast("Login OK ✅")

                    findNavController().navigate(R.id.homeFragment)
                } else {
                    binding.btnLogin.isEnabled = true
                    toast("Error: ${res.error ?: "Credenciales inválidas"}")
                }
            } catch (e: Exception) {
                binding.btnLogin.isEnabled = true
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
