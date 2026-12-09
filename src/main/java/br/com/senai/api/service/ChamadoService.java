package br.com.senai.api.service;

import br.com.senai.api.dto.ChamadoAtualizacaoRequestDTO;
import br.com.senai.api.dto.ChamadoCadastroRequestDTO;
import br.com.senai.api.dto.ChamadoResponseDTO;
import br.com.senai.api.exception.RecursoNaoEncontradoException;
import br.com.senai.api.model.Categoria;
import br.com.senai.api.model.Chamado;
import br.com.senai.api.model.StatusChamado;
import br.com.senai.api.repository.ChamadoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {
    private final ChamadoRepository chamadoRepository;
    private final CategoriaService categoriaService;

    public ChamadoService(ChamadoRepository chamadoRepository, CategoriaService categoriaService) {
        this.chamadoRepository = chamadoRepository;
        this.categoriaService = categoriaService;
    }

    @Transactional
    public ChamadoResponseDTO cadastrar(ChamadoCadastroRequestDTO request) {
        Categoria categoria = categoriaService.buscarEntidade(request.getCategoriaId());
        Chamado chamado = new Chamado();
        chamado.setTitulo(request.getTitulo());
        chamado.setDescricao(request.getDescricao());
        chamado.setLocal(request.getLocal());
        chamado.setPrioridade(request.getPrioridade());
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());
        chamado.setCategoria(categoria);
        return ChamadoResponseDTO.de(chamadoRepository.save(chamado));
    }

    @Transactional(readOnly = true)
    public List<ChamadoResponseDTO> listar() {
        return chamadoRepository.findAll().stream().map(ChamadoResponseDTO::de).toList();
    }

    @Transactional(readOnly = true)
    public ChamadoResponseDTO buscarPorId(Long id) {
        return ChamadoResponseDTO.de(buscarEntidade(id));
    }

    @Transactional
    public ChamadoResponseDTO atualizar(Long id, ChamadoAtualizacaoRequestDTO request) {
        Chamado chamado = buscarEntidade(id);
        Categoria categoria = categoriaService.buscarEntidade(request.getCategoriaId());
        chamado.setTitulo(request.getTitulo());
        chamado.setDescricao(request.getDescricao());
        chamado.setLocal(request.getLocal());
        chamado.setPrioridade(request.getPrioridade());
        chamado.setStatus(request.getStatus());
        chamado.setCategoria(categoria);
        return ChamadoResponseDTO.de(chamadoRepository.save(chamado));
    }

    @Transactional
    public void excluir(Long id) {
        chamadoRepository.delete(buscarEntidade(id));
    }

    private Chamado buscarEntidade(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado: " + id));
    }
}
