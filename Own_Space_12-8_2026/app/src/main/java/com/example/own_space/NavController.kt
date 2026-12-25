import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavigationHost(){
    val navController = rememberNavController()
    NavHost(navController = navController,startDestination = "Main_Page"){
        composable("Main_Page"){
            Main_Paige(navController = navController)}
        composable("Temperatura"){
            Temperatura(navController = navController)
        }
        composable("App_Flotante"){
            App_Flotante(navController = navController)
        }
    }
}