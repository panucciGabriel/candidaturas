package com.panucci.candidaturas.analise;

import java.util.List;

public record Analise(List<String> obrigatorios,
                      List<String> desejaveis,
                      List<String> palavrasChave) {
}
