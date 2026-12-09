package br.com.senai.api.dto;

import br.com.senai.api.model.Categoria;

public class CategoriaResumoResponseDTO {
    private Long id;
    private String nome;

    public static CategoriaResumoResponseDTO de(Categoria categoria) {
        CategoriaResumoResponseDTO dto = new CategoriaResumoResponseDTO();
        dto.id = categoria.getId();
        dto.nome = categoria.getNome();
        return dto;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
}
