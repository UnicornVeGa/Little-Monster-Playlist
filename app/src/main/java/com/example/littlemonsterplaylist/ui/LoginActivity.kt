package com.example.littlemonsterplaylist.ui

import android.content.Intent
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.text.InputType
import android.util.Patterns
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.transition.Visibility
import com.example.littlemonsterplaylist.MainActivity
import com.example.littlemonsterplaylist.R
import com.example.littlemonsterplaylist.databinding.ActivityLoginBinding
import com.example.littlemonsterplaylist.utils.message
import com.google.android.gms.tasks.Task
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    // Propiedad para firebase
    private lateinit var firebaseAuth: FirebaseAuth
    private var email = ""
    private var  contrasena = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        // Obtenemos la isntancia a Firebase Auth
        firebaseAuth = FirebaseAuth.getInstance()

        // Si el usuario ya estaba autenticado, lo dejo pasar a la siguiente pantalla (no tenemos que guardar manualmente la sesión, pq firebase ya lo hace automaticamente)
        if(firebaseAuth.currentUser != null)
            actionLoginSuccessful()

        // Para autenticarnos
        binding.btnLogin.setOnClickListener {
            if(!validateFields()) return@setOnClickListener
            binding.progressBar.visibility = View.VISIBLE
            authenticateUser(email,contrasena)

        }

        // Para crear un nuevo usuario
        binding.btnRegistrarse.setOnClickListener {
            if(!validateFields()) return@setOnClickListener

            binding.progressBar.visibility = View.VISIBLE
            createUser(email,contrasena)
        }

        // Para reestablecer la contraseña
        binding.tvRestablecerPassword.setOnClickListener {
            resetPassword()
        }
    }

    // Función de validación tanto para el correo como para la contraseña (podemos hacerla más robuusta mediante expresiones regulares)
    private fun validateFields(): Boolean{
        // Aquí se validan los valores de las cajas de texto
        email = binding.tietEmail.text.toString().trim()  //Elimina los espacios en blanco
        contrasena = binding.tietContrasena.text.toString().trim()

        //Verifica que el campo de correo no esté vacío
        if(email.isEmpty()){
            binding.tietEmail.error = getString(R.string.error_email_required)
            binding.tietEmail.requestFocus()
            return false
        }else if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            binding.tietEmail.error = getString(R.string.error_email_invalid_format)
            binding.tietEmail.requestFocus()
            return false
        }

        //Verifica que el campo de la contraseña no esté vacía y tenga al menos 6 caracteres
        if(contrasena.isEmpty()){
            binding.tietContrasena.error = getString(R.string.error_password_required)
            binding.tietContrasena.requestFocus()
            return false
        }else if(contrasena.length < 6){
            binding.tietContrasena.error = getString(R.string.error_password_min_length)
            binding.tietContrasena.requestFocus()
            return false
        }
        return true
    }


    private fun handleErrors(task: Task<AuthResult>) {

        val exception = task.exception

        when (exception) {

            is FirebaseNetworkException -> {
                message(getString(R.string.error_no_network))
                return
            }

            is FirebaseAuthException -> {

                when (exception.errorCode) {
                    "ERROR_INVALID_EMAIL" -> {
                        message(getString(R.string.error_invalid_email))
                        binding.tietEmail.error = getString(R.string.error_invalid_email)
                        binding.tietEmail.requestFocus()
                    }

                    "ERROR_WRONG_PASSWORD" -> {
                        message(getString(R.string.error_wrong_password))
                        binding.tietContrasena.error = getString(R.string.error_wrong_password)
                        binding.tietContrasena.requestFocus()
                        binding.tietContrasena.setText("")
                    }

                    "ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL" -> {
                        message(getString(R.string.error_account_exists_different))
                    }

                    "ERROR_EMAIL_ALREADY_IN_USE" -> {
                        message(getString(R.string.error_email_in_use))
                        binding.tietEmail.error = getString(R.string.error_email_in_use)
                        binding.tietEmail.requestFocus()
                    }

                    "ERROR_USER_TOKEN_EXPIRED" -> {
                        message(getString(R.string.error_token_expired))
                    }

                    "ERROR_USER_NOT_FOUND" -> {
                        message(getString(R.string.error_user_not_found))
                    }

                    "ERROR_WEAK_PASSWORD" -> {
                        message(getString(R.string.error_weak_password))
                        binding.tietContrasena.error = getString(R.string.error_weak_password_details)
                        binding.tietContrasena.requestFocus()
                    }

                    else -> {
                        message(getString(R.string.error_default))
                    }
                }
            }

            else -> {
                message(getString(R.string.error_default))
            }
        }
    }


    // Función cuando el usuario se autentica exitosamente para pasarlo a la siguiente activity
    private fun actionLoginSuccessful() {
        startActivity(Intent(this, MainActivity::class.java))
        finish() // Para que se salga de la actividad
    }

    // Función para autenticar el usuario:
    private fun authenticateUser(usr: String, psw: String) {
        // Autenticamos con firebase auth
        firebaseAuth.signInWithEmailAndPassword(usr,psw)
            .addOnCompleteListener { authResult -> // Regresa una task de tipo auth result, regresa un resultado, ya sea extoso o nop
                if(authResult.isSuccessful){
                    message(getString(R.string.auth_success))
                    actionLoginSuccessful()
                } else {
                    handleErrors(authResult)
                    binding.progressBar.visibility = View.GONE
                }
            }
    }

    // Función para crea el usuario y lo autentica
    private fun createUser (usr: String, psw: String) {
        firebaseAuth.createUserWithEmailAndPassword(usr,psw)
            .addOnCompleteListener { authResult ->
                if (authResult.isSuccessful) {
                    message(getString(R.string.user_created_success))
                    actionLoginSuccessful()

                } else {
                    handleErrors(authResult)
                    binding.progressBar.visibility = View.GONE
                }
            }
    }

    private fun resetPassword() {
        val resetMail = EditText(this)
        resetMail.inputType = InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS

        AlertDialog.Builder(this)
            .setTitle(getString(R.string.reset_password_title))
            .setMessage(getString(R.string.reset_password_message))
            .setView(resetMail)
            .setPositiveButton(getString(R.string.reset_password_send)) { _, _ ->
                val mail = resetMail.text.toString()
                if(mail.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(mail).matches()) {
                    firebaseAuth.sendPasswordResetEmail(mail).addOnSuccessListener {
                        message(getString(R.string.reset_password_success))
                    }.addOnFailureListener {
                        message(getString(R.string.reset_password_failure))
                    }
                } else {
                    message(getString(R.string.reset_password_invalid_email))
                }

            }
            .setNegativeButton(getString(R.string.reset_password_cancel)) { dialog, _ ->
                dialog.dismiss()

            }
            .create().show()
    }
}