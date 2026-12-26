import android.content.Context
import android.os.BatteryManager
import androidx.compose.runtime.Composable
import androidx.core.content.ContextCompat.getSystemService

data class Battery(
    val carga: Int,
    val corriente: Int,
    val corrienteMedia: Int
)

@Composable
fun rememberBatteryState(context:Context):Battery{
    val current = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager

    val carga: Int = current?.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY) ?: -1
    val corriente: Int = current?.getIntProperty(BatteryManager.BATTERY_PROPERTY_CURRENT_NOW)?:0
    val corrienteMedia: Int = current?.getIntProperty(BatteryManager.BATTERY_PROPERTY_CURRENT_AVERAGE) ?: 0

    return Battery(carga,corriente,corrienteMedia)

}


