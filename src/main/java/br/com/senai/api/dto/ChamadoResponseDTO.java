package br.com.senai.api.dto;

import br.com.senai.api.model.Chamado;
import br.com.senai.api.model.Prioridade;
import br.com.senai.api.model.StatusChamado;
import java.time.LocalDateTime;

public class ChamadoResponseDTO {
    private Long id;
    private String titulo;
    private String descricao;
    private String local;
    private Prioridade prioridade;
    private StatusChamado status;
    private LocalDateTime dataAbertura;
    private CategoriaResumoResponseDTO categoria;

    public static ChamadoResponseDTO de(Chamado chamado) {
        ChamadoResponseDTO dto = new ChamadoResponseDTO();
        dto.id = chamado.getId();
        dto.titulo = chamado.getTitulo();
        dto.descricao = chamado.getDescricao();
        dto.local = chamado.getLocal();
        dto.prioridade = chamado.getPrioridade();
        dto.status = chamado.getStatus();
        dto.dataAbertura = chamado.getDataAbertura();
        dto.categoria = CategoriaResumoResponseDTO.de(chamado.getCategoria());
        return dto;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getLocal() { return local; }
    public Prioridade getPrioridade() { return prioridade; }
    public StatusChamado getStatus() { return status; }
    public LocalDateTime getDataAbertura() { return dataAbertura; }
    public CategoriaResumoResponseDTO getCategoria() { return categoria; }
}
