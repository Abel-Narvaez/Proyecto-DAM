package pe.edu.cibertec.myfirebaseapp.ui.home

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import pe.edu.cibertec.myfirebaseapp.R
import pe.edu.cibertec.myfirebaseapp.databinding.FragmentHomeBinding
import pe.edu.cibertec.myfirebaseapp.ui.home.adapter.RecipeAdapter

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: HomeViewModel

    private val adapter by lazy {
        RecipeAdapter(
            onRead = { recipeId ->
                val action =
                    HomeFragmentDirections
                        .actionHomeFragmentToDetailFragment(recipeId)
                findNavController().navigate(action)
            },
            onContinue = { recipeId ->
                if (::viewModel.isInitialized && viewModel.isLoggedIn()) {
                    goContinue(recipeId)
                } else {
                    if (::viewModel.isInitialized) {
                        viewModel.setPendingContinue(recipeId)
                    }
                    val action =
                        HomeFragmentDirections
                            .actionHomeFragmentToLoginFragment(returnRoute = "continue")
                    findNavController().navigate(action)
                }
            }
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]

        // ===== 1) RecyclerView =====
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())

        // ===== 2) Observar UI State =====
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collectLatest { state ->
                state.error?.let { msg ->
                    Toast.makeText(requireContext(), msg, Toast.LENGTH_LONG).show()
                }
                adapter.submitList(state.items)
            }
        }

        // ===== 3) Continuación pendiente =====
        val pending = viewModel.consumePendingContinue()
        if (pending != null && viewModel.isLoggedIn()) {
            goContinue(pending)
        }
    }

    private fun goContinue(recipeId: String) {
        val action = HomeFragmentDirections.actionHomeFragmentToDetailFragment(recipeId)
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
