package br.com.phsshenrique.testes_automatizados;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    List<User> users = new ArrayList<>();
    
    public List<User> create(User user ){ 
        if (users.contains(user)){
            throw new RuntimeException("Usuario ja existe!");
        }
        users.add(user);
        return users;
    }
}
