package br.unipar.frameworks.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CommentRequest(

        @NotBlank(message = "O texto do comentário é obrigatório")
        @Size(max = 2000, message = "O comentário pode ter no máximo 2000 caracteres")
        String text,

        @NotNull(message = "O ID do produto é obrigatório")
        Long productId

) {}