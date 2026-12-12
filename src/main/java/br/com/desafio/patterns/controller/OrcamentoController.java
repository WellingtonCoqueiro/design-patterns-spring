package br.com.desafio.patterns.controller;

import br.com.desafio.patterns.facade.OrcamentoFacade;
import br.com.desafio.patterns.model.Orcamento;
import br.com.desafio.patterns.model.TipoCliente;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/orcamentos")
public class OrcamentoController {

    private final OrcamentoFacade orcamentoFacade;

    public OrcamentoController(OrcamentoFacade orcamentoFacade) {
        this.orcamentoFacade = orcamentoFacade;
    }

    public record OrcamentoRequest(
            String clienteNome,
            String descricaoServico,
            TipoCliente tipoCliente,
            BigDecimal valorBase
    ) {}

    @PostMapping
    public ResponseEntity<Orcamento> criar(@RequestBody OrcamentoRequest request) {
        Orcamento criado = orcamentoFacade.gerarOrcamento(
                request.clienteNome(),
                request.descricaoServico(),
                request.tipoCliente(),
                request.valorBase()
        );
        return ResponseEntity.ok(criado);
    }

    @GetMapping
    public ResponseEntity<List<Orcamento>> listar() {
        return ResponseEntity.ok(orcamentoFacade.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Orcamento> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(orcamentoFacade.buscarPorId(id));
    }
}