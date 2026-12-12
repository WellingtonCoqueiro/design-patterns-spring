package br.com.desafio.patterns.strategy.impl;

import br.com.desafio.patterns.model.TipoCliente;
import br.com.desafio.patterns.strategy.CalculoDescontoStrategy;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DescontoClienteComumStrategy implements CalculoDescontoStrategy {

    @Override
    public BigDecimal calcularValorComDesconto(BigDecimal valorBase) {
        return valorBase;
    }

    @Override
    public TipoCliente getTipoSuportado() {
        return TipoCliente.COMUM;
    }
}