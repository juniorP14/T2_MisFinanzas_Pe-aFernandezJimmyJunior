package com.example.t2_misfinanzas_peafernandezjimmyjunior

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.creens.ListaGastosScreen
import com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.creens.RegistrarGastoScreen
import com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.theme.T2_MisFinanzas_PeñaFernandezJImmyJuniorTheme
import com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.viewmodel.FinanzasViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: FinanzasViewModel by viewModels {
        FinanzasViewModel.Factory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            T2_MisFinanzas_PeñaFernandezJImmyJuniorTheme {
                val navController = rememberNavController()

                Surface(color = MaterialTheme.colorScheme.background) {
                    NavHost(navController = navController, startDestination = "lista") {
                        composable("lista") {
                            ListaGastosScreen(navController, viewModel)
                        }
                        composable("registrar") {
                            RegistrarGastoScreen(navController, viewModel)
                        }
                    }
                }
            }
        }
    }
}