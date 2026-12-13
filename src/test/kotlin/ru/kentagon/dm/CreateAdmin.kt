package ru.kentagon.dm

import org.junit.jupiter.api.Disabled
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import ru.kentagon.dm.auth.AuthenticationService
import ru.kentagon.dm.auth.dto.RegisterRequestDTO
import ru.kentagon.dm.dto.user.UpdateUserDTO
import ru.kentagon.dm.models.Role
import ru.kentagon.dm.services.UserService
import kotlin.test.Test

@SpringBootTest
@Disabled
class CreateAdmin(
    @param:Autowired
    private val authService: AuthenticationService,

    @param: Autowired
    private val userService: UserService,
) {
    @Test
    fun `create admin user` () {
        val registerData = RegisterRequestDTO(
            username = "admin",
            password = "Admin_123",
            email = "admin@mail.com"
        )
        authService.register(registerData)
    }

    @Test
    fun `grant admin role` () {
        val user = userService.getUserByName("admin")
        val userDto = UpdateUserDTO(null,null, null, role = Role.ADMIN.toString())
        userService.updateUser(user.id,userDto)
    }
}