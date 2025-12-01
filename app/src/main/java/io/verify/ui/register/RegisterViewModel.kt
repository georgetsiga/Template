package io.verify.ui.register

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.verify.R
import io.verify.helpers.Validators
import io.verify.ui.data.RegisterRepository
import io.verify.ui.data.Result
import io.verify.ui.login.LoggedInUserView
import io.verify.ui.login.LoginFormState
import io.verify.ui.login.LoginResult

class RegisterViewModel(val registerRepository: RegisterRepository) : ViewModel() {
    private val _registerForm = MutableLiveData<LoginFormState>()
    val registerFormState: LiveData<LoginFormState> = _registerForm

    private val _registerResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _registerResult

    fun register(firstName: String, lastName: String, username: String, password: String) {
        // can be launched in a separate asynchronous job
        val result = registerRepository.register(firstName, lastName, username, password)

        if (result is Result.Success) {
            _registerResult.value =
                LoginResult(success = LoggedInUserView(displayName = result.data.displayName))
        } else {
            _registerResult.value = LoginResult(error = R.string.login_failed)
        }
    }

    fun loginDataChanged(username: String, password: String) {
        if (!Validators.isUserNameValid(username)) {
            _registerForm.value = LoginFormState(usernameError = R.string.invalid_username)
        } else if (!Validators.isPasswordValid(password)) {
            _registerForm.value = LoginFormState(passwordError = R.string.invalid_password)
        } else {
            _registerForm.value = LoginFormState(isDataValid = true)
        }
    }
}