package pe.edu.cibertec.myfirebaseapp.ui.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import kotlinx.coroutines.launch
import pe.edu.cibertec.myfirebaseapp.R
import pe.edu.cibertec.myfirebaseapp.data.local.SessionManager
import pe.edu.cibertec.myfirebaseapp.data.remote.RetrofitClient
import pe.edu.cibertec.myfirebaseapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var session: SessionManager

    // ✅ Top-level (hamburguesa habilitada)
    private val drawerDestinations = setOf(
        R.id.homeFragment,
        R.id.publicoFragment,
        R.id.misRecetasFragment
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        RetrofitClient.init(this)
        session = SessionManager(this)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHostFragment.navController

        // ✅ BottomNav estilo YouTube:
        // Home y Tú navegan; el botón central (+) es ACCIÓN (nav_create)
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.homeFragment -> {
                    navController.navigate(R.id.homeFragment)
                    true
                }

                R.id.misRecetasFragment -> {
                    navController.navigate(R.id.misRecetasFragment)
                    true
                }

                R.id.nav_create -> {
                    navController.navigate(R.id.createRecipeFragment)

                    // ✅ IMPORTANTE: no “selecciones” el botón central,
                    // regresa la selección al tab actual (o a Home si prefieres)
                    // Aquí lo dejo volviendo a "Tú" si estabas en Tú, o manteniendo el actual:
                    val current = navController.currentDestination?.id
                    binding.bottomNav.menu.findItem(current ?: R.id.homeFragment)?.isChecked = true

                    false
                }

                else -> false
            }
        }


        // ✅ Drawer: navegación secundaria
        binding.navigationView.setNavigationItemSelectedListener { item ->
            if (item.itemId == R.id.nav_logout) {

                lifecycleScope.launch {
                    try {
                        // 1️⃣ Revocar token en backend (POST con Bearer)
                        RetrofitClient.api.logout()
                    } catch (_: Exception) {
                        // Si falla red, igual cerramos sesión local
                    } finally {
                        // 2️⃣ Borrar token local
                        session.clear()

                        // 3️⃣ Ir a Login
                        navController.navigate(R.id.loginFragment)

                        // 4️⃣ Cerrar drawer
                        binding.drawerLayout.closeDrawer(GravityCompat.START)
                    }
                }

                true
            } else {
                val handled =
                    androidx.navigation.ui.NavigationUI.onNavDestinationSelected(item, navController)
                if (handled) binding.drawerLayout.closeDrawer(GravityCompat.START)
                handled
            }
        }

        // ✅ Hamburguesa vs flecha
        appBarConfiguration = AppBarConfiguration(drawerDestinations, binding.drawerLayout)
        setupActionBarWithNavController(navController, appBarConfiguration)

        // ✅ Listener: Drawer / Auth Guard
        navController.addOnDestinationChangedListener { _, destination, args ->

            // A) Drawer enable/disable
            val showDrawer = destination.id in drawerDestinations
            setDrawerEnabled(showDrawer)

            // B) Auth Guard
            if (destination.id == R.id.loginFragment) return@addOnDestinationChangedListener

            val requiresAuth =
                destination.arguments["requiresAuth"]?.defaultValue as? Boolean ?: false

            if (requiresAuth && !session.isTokenValid()) {
                val bundle = Bundle().apply {
                    putInt("returnDestinationId", destination.id)

                    val recipeId = args?.getString("recipeId")
                    if (!recipeId.isNullOrBlank()) {
                        putString("returnRecipeId", recipeId)
                    }
                }
                navController.navigate(R.id.loginFragment, bundle)
            }
        }
    }

    private fun setDrawerEnabled(enabled: Boolean) {
        binding.drawerLayout.setDrawerLockMode(
            if (enabled) DrawerLayout.LOCK_MODE_UNLOCKED
            else DrawerLayout.LOCK_MODE_LOCKED_CLOSED
        )

        if (!enabled) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController =
            (supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment).navController
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}
