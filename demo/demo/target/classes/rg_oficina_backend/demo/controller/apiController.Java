package rg_oficina_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.*;
import jakarta.mail.internet.MimeMessage;

@RestController
@RequestMapping("/api")  // ← ADICIONE ISTO
@CrossOrigin("*")
public class ApiController {  // ← Capitalize o nome da classe

    @Autowired(required = false)
    private JavaMailSender mailSender;
    
    public ApiController() {
        System.out.println("========================================");
        System.out.println("CONTROLLER ApiController FOI CARREGADO!");
        System.out.println("========================================");
    }

    @GetMapping("/")
    public String home() {
        System.out.println("CHAMOU O ENDPOINT /api/");
        return "GUSTAVO, SEU SERVIDOR TÁ VIVO E FUNCIONANDO 100%!";
    }

    @PostMapping("/recuperar")
    public String recuperar(@RequestBody String emailJson) throws Exception {
        System.out.println("CHAMOU O ENDPOINT /api/recuperar COM: " + emailJson);
        
        if (mailSender == null) {
            return "ERRO: JavaMailSender não está configurado!";
        }
        
        MimeMessage msg = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(msg, true);
        helper.setTo("eusougustavocarvalho@gmail.com");
        helper.setSubject("TESTE DO GUSTAVO - RECUPERAÇÃO DE SENHA");
        helper.setText("<h1 style='color:green'>DEU CERTO, GUSTAVO!</h1><p>O e-mail chegou!</p>", true);
        mailSender.send(msg);
        
        return "E-MAIL ENVIADO COM SUCESSO PARA " + emailJson + " - VERIFICA O GMAIL AGORA!";
    }
}