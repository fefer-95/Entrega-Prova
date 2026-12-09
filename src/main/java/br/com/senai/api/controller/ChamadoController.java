package br.com.senai.api.controller;

import br.com.senai.api.dto.ChamadoAtualizacaoRequestDTO;
import br.com.senai.api.dto.ChamadoCadastroRequestDTO;
import br.com.senai.api.dto.ChamadoResponseDTO;
import br.com.senai.api.service.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @PostMapping
    public ResponseEntity<ChamadoResponseDTO> cadastrar(@RequestBody @Valid ChamadoCadastroRequestDTO request) {
        ChamadoResponseDTO criado = chamadoService.cadastrar(request);
        return ResponseEntity.created(URI.create("/chamados/" + criado.getId())).body(criado);
    }

    @GetMapping
    public List<ChamadoResponseDTO> listar() {
        return chamadoService.listar();
    }

    @GetMapping("/{id}")
    public ChamadoResponseDTO buscarPorId(@PathVariable Long id) {
        return chamadoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ChamadoResponseDTO atualizar(@PathVariable Long id,
                                       @RequestBody @Valid ChamadoAtualizacaoRequestDTO request) {
        return chamadoService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        chamadoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
