package com.example.aula2

import android.os.Bundle
import android.util.Log
import android.view.ActionMode
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val TAG="INFOTESTE"
    /*1 Activity  */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.i(TAG, "OnCreate")

    }
/*2 Activity criada */
    override fun onStart() {
        super.onStart()
    Log.i(TAG,  "OnStart")
    }
    /*3 activity pronta para uso*/
    override fun onResume() {
        super.onResume()
        Log.i(TAG,  "OnResume")
    }
    /*4  saindo activity */
    override fun onPause() {
        super.onPause()
        Log.i(TAG,  "OnPause")
    }
    /*5  activity invisivel */
    override fun onStop() {
        super.onStop()
        Log.i(TAG,  "OnStop")
    }
    /*6 fechando activity */
    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG,  "OnDestroy")
    }


}