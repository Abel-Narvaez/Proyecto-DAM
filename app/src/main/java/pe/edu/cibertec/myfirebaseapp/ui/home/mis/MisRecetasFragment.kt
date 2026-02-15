package pe.edu.cibertec.myfirebaseapp.ui.home.mis

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import pe.edu.cibertec.myfirebaseapp.R
import pe.edu.cibertec.myfirebaseapp.databinding.FragmentMisRecetasBinding

class MisRecetasFragment : Fragment(R.layout.fragment_mis_recetas) {

    private var _binding: FragmentMisRecetasBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: MisRecetasAdapter
    private lateinit var vm: MisRecetasViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentMisRecetasBinding.bind(view)

        vm = ViewModelProvider(this)[MisRecetasViewModel::class.java]

        adapter = MisRecetasAdapter(
            onRead = { id ->
                // TODO navegar a leer
            },
            onContinue = { id ->
                // TODO navegar a continuar
            }
        )

        binding.rvRecipes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRecipes.adapter = adapter

        vm.state.observe(viewLifecycleOwner) { state ->
            binding.progress.visibility = if (state.loading) View.VISIBLE else View.GONE

            if (state.error != null) {
                binding.txtError.visibility = View.VISIBLE
                binding.txtError.text = state.error
            } else {
                binding.txtError.visibility = View.GONE
            }

            adapter.submitList(state.items)
        }

        vm.loadMyRecipes()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
