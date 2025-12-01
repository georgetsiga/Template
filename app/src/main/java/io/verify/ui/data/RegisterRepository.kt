package io.verify.ui.data

import io.verify.ui.data.model.LoggedInUser

class RegisterRepository(val dataSource: LoginDataSource) {
    var user: LoggedInUser? = null
        private set

    init {
        user = null
    }

    fun register(firstName: String, lastName: String, username: String, password: String): Result<LoggedInUser> {
        val result = dataSource.register(firstName, lastName, username, password)

        if (result is Result.Success) {
            setLoggedInUser(result.data)
        }

        return result
    }

    private fun setLoggedInUser(loggedInUser: LoggedInUser) {
        this.user = loggedInUser
    }
}