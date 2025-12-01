package io.verify.ui.register

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import io.verify.BaseApplication
import io.verify.MainActivity
import io.verify.R
import io.verify.databinding.ActivityRegisterBinding
import io.verify.helpers.AuthPrefHelper
import io.verify.helpers.TextViewHelper
import io.verify.ui.login.LoginActivity
import io.verify.ui.login.LoginViewModelFactory
import io.verify.ui.login.afterTextChanged

class RegisterActivity : AppCompatActivity() {

    private lateinit var registerViewModel: RegisterViewModel
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        TextViewHelper.makeTextClickable(
            this,
            binding.loginText,
            "Log In",
            R.color.light_blue_600
        ) {
            LoginActivity.createIntent(this)
        }

        registerViewModel = ViewModelProvider(this, LoginViewModelFactory())
            .get(RegisterViewModel::class.java)

        registerViewModel.registerFormState.observe(this@RegisterActivity, Observer {
            val registerState = it ?: return@Observer

            // disable login button unless both username / password is valid
            binding.register.isEnabled = registerState.isDataValid

            if (registerState.usernameError != null) {
                binding.email.error = getString(registerState.usernameError)
            }
            if (registerState.passwordError != null) {
                binding.password.error = getString(registerState.passwordError)
            }
        })

        registerViewModel.loginResult.observe(this@RegisterActivity, Observer {
            val registerResult = it ?: return@Observer

            binding.loading.visibility = View.GONE
            if (registerResult.error != null) {
                showRegistrationFailed(registerResult.error)
            }
            if (registerResult.success != null) {
                BaseApplication.prefsAuthHelper.saveUserStatus(AuthPrefHelper.USER_STATUS)
                MainActivity.createIntent(this)
                this.finish()
            }
            setResult(RESULT_OK)

        })

        binding.email.afterTextChanged {
            registerViewModel.loginDataChanged(
                binding.email.text.toString(),
                binding.password.text.toString()
            )
        }

        binding.password.apply {
            afterTextChanged {
                registerViewModel.loginDataChanged(
                    binding.email.text.toString(),
                    binding.password.text.toString()
                )
            }

            setOnEditorActionListener { _, actionId, _ ->
                when (actionId) {
                    EditorInfo.IME_ACTION_DONE ->
                        registerViewModel.register(
                            binding.firstname.text.toString(),
                            binding.lastname.text.toString(),
                            binding.email.text.toString(),
                            binding.password.text.toString()
                        )
                }
                false
            }

            binding.register.setOnClickListener {
                binding.loading.visibility = View.VISIBLE
                registerViewModel.register(
                    binding.firstname.text.toString(),
                    binding.lastname.text.toString(),
                    binding.email.text.toString(),
                    binding.password.text.toString()
                )
            }
        }
    }

    private fun showRegistrationFailed(@StringRes errorString: Int) {
        Toast.makeText(applicationContext, errorString, Toast.LENGTH_SHORT).show()
    }

    companion object {
        fun createIntent(context: Context) =
            context.startActivity(Intent(context, RegisterActivity::class.java))
    }
}