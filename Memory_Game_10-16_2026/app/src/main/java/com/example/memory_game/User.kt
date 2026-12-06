import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Paint.Align
import android.net.Uri
import android.provider.Settings
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Score
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import kotlin.collections.filter

data class Perfiles(
    val nombre: String,
    val rutaFoto: String)
private const val tag = "print"

val Context.perfil by preferencesDataStore("profile")
val NUM_PERFIL = intPreferencesKey("num_perfil")
val FOTOS_BITMAP = stringPreferencesKey("fotos_bitmap")
val NOMBRE_PERFIL = stringPreferencesKey("name_perfil")


suspend fun nombre_perfilEdit(context: Context,nombre: String){
    context.perfil.edit {
        preferences ->
            preferences[NOMBRE_PERFIL] = nombre
    }
}

suspend fun edit_num_perfil(context: Context,value: Int){
    context.perfil.edit {
        preferences ->
        preferences[NUM_PERFIL] = value
    }
}
suspend fun clearPerfil(context: Context){
    context.perfil.edit{
        preferences->
        preferences.clear()
    }
}
suspend fun editBitmapPerfil(context : Context,bitmap: Bitmap):String{

        var foto = File(context.filesDir,"foto_perfil.jpg")
    FileOutputStream(foto).use {
        outputStream ->
            bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                85,
                outputStream
            )
    }
    return foto.absolutePath
}
suspend fun editPerfil(context: Context,path_foto: String){
     context.perfil.edit {
         preferences ->
         preferences[FOTOS_BITMAP] = path_foto
     }
}



@Composable
fun Usuario() {
    var separador by remember{mutableStateOf(234.dp)}
    var wring by remember{mutableStateOf(false)}
    var numero_toast by remember{mutableStateOf(0)}
    var num_caracteres by remember{mutableStateOf(false)}
    var expanded by remember{mutableStateOf(true)}
    var focusable by remember{mutableStateOf(true)}
    var color_user by remember{mutableStateOf(false)}
    var context = LocalContext.current
    var activity = context as Activity
    var scope = rememberCoroutineScope()
    var bitmap_copy by remember { mutableStateOf<Bitmap?>(null) }
    var permiso = android.Manifest.permission.CAMERA
    val perfiles by context.perfil.data.map {
        preferences ->
        preferences[FOTOS_BITMAP] ?: ""
    }.collectAsState(initial = "perfil")

    val nombre_perfil by context.perfil.data.map {
            preferences ->
        preferences[NOMBRE_PERFIL] ?: "perfil"
    }.collectAsState(initial = "")


        var texto by remember(nombre_perfil){mutableStateOf(
            if(perfiles.isNotBlank()){
                  nombre_perfil
            }
            else{
                "perfil"
            }
        )}


    val numero_perfil by context.perfil.data.map {
        preferences ->
        preferences[NUM_PERFIL] ?: 0
    }.collectAsState(initial = 0)
    val take_picture_launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()) {
            bitmap: Bitmap?->
        if(bitmap != null){
            bitmap_copy = bitmap
            scope.launch {

                val path = editBitmapPerfil(context,bitmap)
                editPerfil(context,path)
                nombre_perfilEdit(context,texto)
            }

            focusable = false
           }
    }
    var permiso_launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()){
        granted ->
        if(granted){
            if(texto != "" && texto != "perfil"){
            take_picture_launcher.launch(null)
            focusable = false } }
        else{
            val lock_permission = ActivityCompat.shouldShowRequestPermissionRationale(
                activity,
                permiso)
            if(!lock_permission){
                var intent = Intent(
                    Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.fromParts("package",context.packageName,null))
                context.startActivity(intent) } }

    }


var imageBitmap by remember(perfiles){
    mutableStateOf(
        if(perfiles.isNotBlank() && File(perfiles).exists()){
            BitmapFactory.decodeFile(perfiles)?.asImageBitmap()
        }
        else{
            bitmap_copy?.asImageBitmap()
        }
    )
}

//==================================================================
    Row(modifier = Modifier
        .padding(vertical = 60.dp)
        , horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically){
        IconButton(
            onClick = {expanded = !expanded},
            Modifier.size(45.dp))
        {
            Icon(
                imageVector = Icons.Filled.Menu,
                tint = Color.White,
                contentDescription = "Menu",
                modifier = Modifier.size(35.dp))

        }
        AnimatedVisibility(
            visible = expanded,
            enter = expandHorizontally(expandFrom = Alignment.Start) + fadeIn(),
            exit = shrinkHorizontally (shrinkTowards = Alignment.Start) + fadeOut()
        ){
            Row(modifier = Modifier
                .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center){
                IconButton(onClick = {expanded = !expanded },modifier = Modifier.size(48.dp)){
                    Icon(
                        imageVector = Icons.Filled.Score,
                        contentDescription = "score",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
                //==========================================================
                IconButton(onClick = {expanded = !expanded},modifier = Modifier.size(48.dp)){
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "perfil",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
                IconButton(onClick = {expanded = !expanded},modifier = Modifier.size(48.dp)){
                    Icon(
                        imageVector = Icons.Filled.Settings,
                        contentDescription = "settings",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
                IconButton(onClick = {expanded = !expanded},modifier = Modifier.size(48.dp)){
                    Icon(
                        imageVector = Icons.Filled.ArrowBackIosNew,
                        contentDescription = "takeBack",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

        }
    }

//==================================================================



    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF171923)),

            verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
Button(onClick = {scope.launch {
    texto = "perfil"
    bitmap_copy = null
    clearPerfil(context)
    edit_num_perfil(context,0)
    focusable = true }//AQUI TERMINA EL SCOPE.LAUNCH
}){
    Text("Erase",color = Color.White, fontWeight = FontWeight.Bold)
}//AQUI TERMINA EL BUTTON

Spacer(modifier = Modifier.height(separador))
                Box(modifier = Modifier
        .size(90.dp)
        .clip(CircleShape)
        .background(Color(0xFF353B50))
        .border(4.dp,color = if(!color_user)Color(0xFF55EFC4) else Color.DarkGray,CircleShape)
        .clickable(onClick = {
            if(numero_perfil <4 ){
                scope.launch {
                    edit_num_perfil(context,numero_perfil +1)
                } }
            else{
                if(numero_toast < 3){
                    numero_toast ++
                Toast.makeText(context,"Escibe tu nombre de usuario primero",Toast.LENGTH_SHORT).show()
            }}
            color_user = true
            permiso_launcher.launch(permiso)

        }


        ),
        contentAlignment = Alignment.Center){
        if(imageBitmap != null){
            Image(

                        bitmap = imageBitmap!!,
                        contentDescription = "bitmap_foto",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
        }
        else{
                    Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "symbol",
            tint = Color.White,
            modifier = Modifier.size(40.dp)
        )}
    }
        Spacer(Modifier.height(23.dp))
    /*    Text("Perfil",fontSize = 23.sp, fontWeight = FontWeight.Bold,
            color = Color.White,
            style = MaterialTheme.typography.titleMedium)*/

        OutlinedTextField(

            value = texto,
            onValueChange = {

                new_text ->

                if(new_text.length <= 8){
                    texto = new_text
                }
                else{
                    num_caracteres = true
                    }
               },
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 16.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF171923),
                unfocusedContainerColor = Color(0xFF171923),
                focusedBorderColor = Color(0xFF55EFC4),
                unfocusedBorderColor = Color(0xFF55EFC4),//Color.LightGray,
                cursorColor = Color(0xFF55EFC4)
            ),

            modifier = Modifier
                .size(width = 120.dp, height = 54.dp)
                .background(Color(0xFF171923))
               .clip(shape=RoundedCornerShape(32.dp))
                .onFocusChanged{focusState ->
                    if(focusState.isFocused){
                        texto = ""
                    }

                }
            ,
            enabled = focusable

        )


    }//AQUI TERMINA EL COLUMN






    scope.launch {

     if(color_user){
        delay(190)
        color_user = false}

    }



    if(num_caracteres) {
     LaunchedEffect(Unit){
         Toast.makeText(context, "kfkajlfa", Toast.LENGTH_SHORT).show()
        delay(20)
        num_caracteres = false}}




}