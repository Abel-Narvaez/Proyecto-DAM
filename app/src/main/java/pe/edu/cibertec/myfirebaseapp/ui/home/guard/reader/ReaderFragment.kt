package pe.edu.cibertec.myfirebaseapp.ui.home.guard.reader

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.navigation.navOptions
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import pe.edu.cibertec.myfirebaseapp.R
import pe.edu.cibertec.myfirebaseapp.databinding.FragmentReaderBinding

class ReaderFragment : Fragment(R.layout.fragment_reader) {

    private var _binding: FragmentReaderBinding? = null
    private val binding get() = _binding!!

    private val args: ReaderFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentReaderBinding.bind(view)

        val recipeId = args.recipeId
        // aquí luego cargas la receta

        binding.btnLogout.setOnClickListener {
            signOutAndGoToLogin()
        }
    }

    private fun signOutAndGoToLogin() {
        // 1) Firebase (si lo usas con Google)
        FirebaseAuth.getInstance().signOut()

        // 2) Google Sign-Out (usa la misma config base)
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .build()

        val googleClient = GoogleSignIn.getClient(requireContext(), gso)

        googleClient.signOut().addOnCompleteListener {
            // 3) Navegar a Login limpiando back stack
            val options = navOptions {
                // ✅ AJUSTA ESTO:
                // Opción A (recomendada): popUpTo el nav_graph
                popUpTo(R.id.nav_graph) { inclusive = true }

                // Si tu proyecto NO tiene id nav_graph, usa opción B:
                // popUpTo(R.id.loginFragment) { inclusive = true }
            }
            findNavController().navigate(R.id.loginFragment, null, options)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
