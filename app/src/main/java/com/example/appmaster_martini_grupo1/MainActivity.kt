package com.example.appmaster_martini_grupo1

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.appmaster_martini_grupo1.data.session.UserSession
import com.example.appmaster_martini_grupo1.ui.navigation.AppNavGraph
import com.example.appmaster_martini_grupo1.ui.theme.AppMaster_Martini_Grupo1Theme

class MainActivity : ComponentActivity() {

    private val permisoRedLocal =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        UserSession.init(applicationContext)
        solicitarPermisoRedLocal()
        enableEdgeToEdge()
        setContent {
            AppMaster_Martini_Grupo1Theme {
                AppNavGraph()
            }
        }
    }

    private fun solicitarPermisoRedLocal() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.BAKLAVA) return
        val concedido = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_LOCAL_NETWORK
        ) == PackageManager.PERMISSION_GRANTED
        if (!concedido) {
            permisoRedLocal.launch(Manifest.permission.ACCESS_LOCAL_NETWORK)
        }
    }
}
