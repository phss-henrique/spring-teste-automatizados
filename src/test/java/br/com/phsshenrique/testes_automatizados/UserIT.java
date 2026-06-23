package br.com.phsshenrique.testes_automatizados;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate; // O segredo está aqui: o pacote mudou no SB4!
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate; // Obrigatório para ativar o bean
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
public class UserIT {
    @Autowired
    public TestRestTemplate restTemplate;
    

    @Test
    public void createUser(){
        User user = new User("pedro", "pizza");
        User[] users = restTemplate.postForObject("/users", user, User[].class);


        assertNotNull(users);
        assertEquals(1, users.length);
        assertEquals(user, users[0]);
        assertThrows(RuntimeException.class, 
            () -> restTemplate.postForObject("/users", user, User[].class));
    }
}
