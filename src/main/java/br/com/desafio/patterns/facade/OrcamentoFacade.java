package br.com.desafio.patterns.facade;

import br.com.desafio.patterns.model.Orcamento;
import br.com.desafio.patterns.model.TipoCliente;
import br.com.desafio.patterns.repository.OrcamentoRepository;
import br.com.desafio.patterns.singleton.GeradorProtocoloSingleton;
import br.com.desafio.patterns.strategy.CalculoDescontoStrategy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OrcamentoFacade {

    private final OrcamentoRepository repository;
    private final Map<TipoCliente, CalculoDescontoStrategy> estrategias;

    public OrcamentoFacade(OrcamentoRepository repository, List<CalculoDescontoStrategy> strategyList) {
        this.repository = repository;
        this.estrategias = strategyList.stream()
                .collect(Collectors.toMap(CalculoDescontoStrategy::getTipoSuportado, Function.identity()));
    }

    public Orcamento gerarOrcamento(String clienteNome, String descricaoServico, TipoCliente tipoCliente, BigDecimal valorBase) {
        CalculoDescontoStrategy strategy = estrategias.getOrDefault(
                tipoCliente,
                estrategias.get(TipoCliente.COMUM)
        );
        BigDecimal valorFinal = strategy.calcularValorComDesconto(valorBase);

        String protocolo = GeradorProtocoloSingleton.getInstancia().gerarProximoProtocolo();

        Orcamento orcamento = new Orcamento();
        orcamento.setClienteNome(clienteNome);
        orcamento.setDescricaoServico(descricaoServico);
        orcamento.setTipoCliente(tipoCliente != null ? tipoCliente : TipoCliente.COMUM);
        orcamento.setValorBase(valorBase);
        orcamento.setValorFinal(valorFinal);
        orcamento.setProtocolo(protocolo);

        return repository.save(orcamento);
    }

    public List<Orcamento> listarTodos() {
        return repository.findAll();
    }

    public Orcamento buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orçamento não encontrado com ID: " + id));
    }
}