package ao.co.isptec.aplm.geskitinfo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ao.co.isptec.aplm.geskitinfo.ui.navigation.Screen
import ao.co.isptec.aplm.geskitinfo.ui.screens.*
import ao.co.isptec.aplm.geskitinfo.ui.theme.GesKitInfoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GesKitInfoTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    GesKitMainApp()
                }
            }
        }
    }
}

@Composable
fun GesKitMainApp(
    initialScreen: Screen = Screen.HOME
) {
    var currentScreen by remember { mutableStateOf(initialScreen) }

    Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
        when (screen) {
            Screen.AUTH -> AuthScreen(onNavigateTo = { currentScreen = it })
            Screen.REGISTER -> RegisterScreen(onNavigateTo = { currentScreen = it })
            Screen.HOME -> HomeScreen(onNavigateTo = { currentScreen = it })
            Screen.HISTORY -> HistoryScreen(onNavigateTo = { currentScreen = it })
            Screen.CREATE_REQUEST -> CreateRequestScreen(onNavigateTo = { currentScreen = it })
            Screen.REQUEST_CODE -> RequestCodeScreen(onNavigateTo = { currentScreen = it })
            Screen.CONFIRM_PICKUP -> ConfirmPickupScreen(onNavigateTo = { currentScreen = it })
            Screen.RECEIPT -> ReceiptScreen(onNavigateTo = { currentScreen = it })
            Screen.RETURN_EQUIPMENT -> ReturnEquipmentScreen(onNavigateTo = { currentScreen = it })
            Screen.RECEIVE_RETURN -> ReceiveReturnScreen(onNavigateTo = { currentScreen = it })
            Screen.TRANSFER_RESPONSIBILITY -> TransferResponsibilityScreen(onNavigateTo = { currentScreen = it })
            Screen.LOCATIONS -> LocationsScreen(onNavigateTo = { currentScreen = it })
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GesKitMainAppPreview() {
    GesKitInfoTheme {
        GesKitMainApp(initialScreen = Screen.HOME)
    }
}
