package br.com.senai.api.dto;

import br.com.senai.api.model.Categoria;

public class CategoriaResponseDTO {
    private Long id;
    private String nome;
    private String descricao;

    public static CategoriaResponseDTO de(Categoria categoria) {
        CategoriaResponseDTO dto = new CategoriaResponseDTO();
        dto.id = categoria.getId();
        dto.nome = categoria.getNome();
        dto.descricao = categoria.getDescricao();
        return dto;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
}
