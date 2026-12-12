package br.com.desafio.patterns.strategy;

import br.com.desafio.patterns.model.TipoCliente;
import java.math.BigDecimal;

public interface CalculoDescontoStrategy {
    BigDecimal calcularValorComDesconto(BigDecimal valorBase);
    TipoCliente getTipoSuportado();
}