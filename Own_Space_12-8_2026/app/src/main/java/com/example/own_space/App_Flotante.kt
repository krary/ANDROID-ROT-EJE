import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController

@Composable
fun App_Flotante(navController: NavController){
    val context = LocalContext.current
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:40.4168,-3.7038"))
     context.startActivity(intent)
     navController.navigate("Main_Page")
}