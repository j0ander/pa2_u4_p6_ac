package ec.edu.uce.pa.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {
    public void enviarMail(String destino, String asunto, String cuerpo) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Main: " + nombreHilo);
        try {
            Thread.sleep(1000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Seb envia un Mail: " + cuerpo);
    }
}
