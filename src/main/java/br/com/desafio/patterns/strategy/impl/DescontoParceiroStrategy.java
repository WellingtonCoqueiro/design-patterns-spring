package br.com.desafio.patterns.strategy.impl;

import br.com.desafio.patterns.model.TipoCliente;
import br.com.desafio.patterns.strategy.CalculoDescontoStrategy;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class DescontoParceiroStrategy implements CalculoDescontoStrategy {

    @Override
    public BigDecimal calcularValorComDesconto(BigDecimal valorBase) {
        BigDecimal fator = new BigDecimal("0.75");
        return valorBase.multiply(fator).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public TipoCliente getTipoSuportado() {
        return TipoCliente.PARCEIRO;
    }
}