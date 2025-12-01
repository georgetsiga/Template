package io.verify.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import io.verify.ui.data.LoginDataSource
import io.verify.ui.data.LoginRepository
import io.verify.ui.data.RegisterRepository
import io.verify.ui.register.RegisterViewModel

/**
 * ViewModel provider factory to instantiate LoginViewModel.
 * Required given LoginViewModel has a non-empty constructor
 */
class LoginViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            return LoginViewModel(
                loginRepository = LoginRepository(
                    dataSource = LoginDataSource()
                )
            ) as T
        } else {
            return RegisterViewModel(
                registerRepository = RegisterRepository(
                    dataSource = LoginDataSource()
                )
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}