package br.com.desafio.patterns.singleton;

import java.time.Year;
import java.util.concurrent.atomic.AtomicInteger;

public class GeradorProtocoloSingleton {

    private static volatile GeradorProtocoloSingleton instancia;
    private final AtomicInteger sequencial;

    private GeradorProtocoloSingleton() {
        this.sequencial = new AtomicInteger(1000);
    }

    public static GeradorProtocoloSingleton getInstancia() {
        if (instancia == null) {
            synchronized (GeradorProtocoloSingleton.class) {
                if (instancia == null) {
                    instancia = new GeradorProtocoloSingleton();
                }
            }
        }
        return instancia;
    }

    public String gerarProximoProtocolo() {
        int numero = sequencial.incrementAndGet();
        return String.format("ORC-%d-%d", Year.now().getValue(), numero);
    }
}