package com.example.orderup.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.orderup.Screens.MenuPupusasBebidas
import com.example.orderup.Screens.MiOrden
import com.example.orderup.routes.Routes

@Composable
fun Navigation() {

    val backStack = rememberNavBackStack(Routes.Menu)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Routes.Menu> {
                MenuPupusasBebidas() {
                    backStack.add(Routes.Detail(it.toString()))
                }
            }

            entry<Routes.Detail> {
                MiOrden() {
                    backStack.removeLastOrNull()
                }
            }

        }
    )
}