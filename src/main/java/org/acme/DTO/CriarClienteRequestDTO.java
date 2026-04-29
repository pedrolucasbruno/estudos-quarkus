package org.acme.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CriarClienteRequestDTO(
        @NotBlank
        @Size(min = 4, max = 150)
        String nome,

        @NotBlank
        @Pattern(regexp = "^[0-9]{11}$|^[0-9A-Z]{12}[0-9]{2}$")
        String documento,

        @NotBlank
        @Pattern(regexp = "^[0-9]{8}$")
        String cep,

        @NotBlank
        @Size(min = 1, max = 20)
        String numero,

        @Size(min = 1, max = 50)
        String complemento) {
}
