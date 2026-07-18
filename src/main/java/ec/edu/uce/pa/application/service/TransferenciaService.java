package ec.edu.uce.pa.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {
    @Inject
    private CuentaBancariaService bancariaService;

    @Inject
    private MailService mailService;
    @Inject
    private Auditoria auditoriaService;

    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        long inicio = System.currentTimeMillis();
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Main: " + nombreHilo);

        BigDecimal saldoDestino = this.bancariaService.agregaMonto(cuentaDestino, monto);
        BigDecimal saldoOrigen = this.bancariaService.restaMonto(cuentaDestino, monto);

        this.mailService.enviarMail("anderson@gmail.com", "hola", "Se realizo la transferencia");
        this.auditoriaService.guardar("Auditoria");

        long fin = System.currentTimeMillis();
        String mensaje = "Se realizo con exito , su saldo destino es: " + saldoDestino + ", su saldo origen es: "
                + saldoOrigen;
        System.out.println("Tiempo demora: " + (fin - inicio));
        return mensaje;
    }

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        long inicio = System.currentTimeMillis();
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Main: " + nombreHilo);

        Uni<BigDecimal> saldoDestino = this.bancariaService.agregaMontoPromesa(cuentaDestino, monto);
        Uni<BigDecimal> saldoOrigen = this.bancariaService.restaMontoPromesa(cuentaDestino, monto);

        this.mailService.enviarMail("anderson@gmail.com", "hola", "Se realizo la transferencia");
        this.auditoriaService.guardar("Auditoria");

        Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map((result) -> {
            String mensaje = "Se realizo con exito , su saldo destino es: " + result.getItem1() + ", su saldo origen es: "
                    + result.getItem2();
                    System.out.println(mensaje);
            return mensaje; 

        }).toString();

      

        long fin = System.currentTimeMillis();
        System.out.println("Tiempo demora: " + (fin - inicio));
        return "FINALIZADO";
    }
}
