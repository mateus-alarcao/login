package com.example.login;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // O Spring injeta o repositório e o encriptador de senhas aqui automaticamente
    public AuthController(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        // Criptografa a senha antes de salvar no banco de dados!
        String senhaSegura = passwordEncoder.encode(user.getPassword());
        user.setPassword(senhaSegura);
        
        userRepository.save(user);
        return "Usuário criado com sucesso e senha protegida!";
    }

    @PostMapping("/login")
    public String login(@RequestBody User loginUser) {
        User userNoBanco = userRepository.findByEmail(loginUser.getEmail());
        
        if (userNoBanco == null) {
            return "Erro: Usuário não encontrado";
        }

        // passwordEncoder.matches compara a senha limpa ("123") com o hash salvo no banco
        if (passwordEncoder.matches(loginUser.getPassword(), userNoBanco.getPassword())) {
            return "Login OK";
        } else {
            return "Erro: Senha incorreta";
        }
    }
}