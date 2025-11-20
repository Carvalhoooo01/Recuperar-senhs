package rg_oficina_backend.service;

import rg_oficina_backend.demo.model.User;
import rg_oficina_backend.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import java.security.SecureRandom;

@Service
public class RecuperarSenhaService {

    @Autowired 
    private UserRepository repo;
    
    @Autowired 
    private JavaMailSender mailSender;
    
    @Autowired
    private PasswordEncoder passwordEncoder;  // ← Use o Bean do ConfigSecurity

    public String recuperar(String email) {
        return repo.findByEmail(email)
            .map(user -> {
                String novaSenha = gerarSenha();
                user.setPassword(passwordEncoder.encode(novaSenha));
                repo.save(user);
                enviarEmail(email, novaSenha);
                return "Nova senha enviada para " + email;
            })
            .orElse("E-mail não encontrado");
    }

    private String gerarSenha() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$";
        SecureRandom r = new SecureRandom();
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            s.append(chars.charAt(r.nextInt(chars.length())));
        }
        return s.toString();
    }

    private void enviarEmail(String to, String senha) {
        try {
            MimeMessage msg = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(msg, true);
            helper.setTo(to);
            helper.setSubject("RG Oficina - Nova Senha");
            helper.setText("""
                <h2>Nova senha gerada com sucesso!</h2>
                <h1 style="background:#0066cc;color:white;padding:20px;font-size:30px;">
                    %s
                </h1>
                <p>Faça login e altere imediatamente.</p>
                """.formatted(senha), true);
            mailSender.send(msg);
        } catch (Exception e) {
            throw new RuntimeException("Erro no e-mail: " + e.getMessage());
        }
    }
}