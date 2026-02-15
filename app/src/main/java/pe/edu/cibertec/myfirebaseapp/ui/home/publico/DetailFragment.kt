package pe.edu.cibertec.myfirebaseapp.ui.home.publico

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
import pe.edu.cibertec.myfirebaseapp.databinding.FragmentDetailBinding

class DetailFragment : Fragment(R.layout.fragment_detail) {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val args: DetailFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDetailBinding.bind(view)

        binding.txtDetail.text = "Recipe ID: ${args.recipeId}"

        // ✅ Logout correcto: manda a HOME (público)
        binding.btnLogout.setOnClickListener {
            signOutAndGoToHome()
        }
    }

    private fun signOutAndGoToHome() {
        // 1) Firebase logout
        FirebaseAuth.getInstance().signOut()

        // 2) Google logout (config base)
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .build()

        val googleClient = GoogleSignIn.getClient(requireContext(), gso)

        // 3) Cuando termine Google signOut → HOME + limpiar backstack
        googleClient.signOut().addOnCompleteListener {
            val options = navOptions {
                popUpTo(R.id.nav_graph) { inclusive = true }
            }
            findNavController().navigate(R.id.homeFragment, null, options)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
