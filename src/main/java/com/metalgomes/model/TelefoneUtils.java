package com.metalgomes.model;

import java.util.regex.Pattern;

/**
 * Normaliza números de celular recebidos de fontes diversas (chatbot, admin, etc.)
 * para o formato que a Evolution API espera: DDI + DDD + número, só dígitos
 * (ex.: 5561996611389).
 */
public final class TelefoneUtils {

    private static final Pattern NAO_DIGITO = Pattern.compile("\\D");

    public static String normalizar(String bruto) {
        if (bruto == null) {
            throw new IllegalArgumentException("numeroCliente é obrigatório");
        }

        String digitos = NAO_DIGITO.matcher(bruto).replaceAll("");

        // 11 dígitos = DDD + 9 (celular com o nono dígito, sem DDI) -> adiciona DDI do Brasil.
        if (digitos.length() == 11) {
            digitos = "55" + digitos;
        }

        if (digitos.length() != 13 || !digitos.startsWith("55")) {
            throw new IllegalArgumentException(
                    "numeroCliente inválido: informe DDD + número (ex.: 61996611389)");
        }

        return digitos;
    }

    private TelefoneUtils() {
    }
}
