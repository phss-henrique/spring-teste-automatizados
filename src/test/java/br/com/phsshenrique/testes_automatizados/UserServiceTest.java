package br.com.phsshenrique.testes_automatizados;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import static org.springframework.test.util.AssertionErrors.assertEquals;

public class UserServiceTest {
    
    private final UserService userService = new UserService();

    @Test
    public void createUser_ReturnsUsers(){
        User user = new User("pedrao", "pizza");
        List<User> users = userService.create(user);

        assertEquals("checagem da existencia de usuario",1, users.size());
        assertEquals("criacao de usuario", user, users.get(0));
    }

    @Test
    public void createUser_ThrowsException(){
        User user = new User("pedrao", "pizza");
        List<User> users = userService.create(user);

        assertThrows(RuntimeException.class, () -> userService.create(user));
    }
}
