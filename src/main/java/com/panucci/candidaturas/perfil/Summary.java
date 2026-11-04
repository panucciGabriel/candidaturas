package com.panucci.candidaturas.perfil;

import java.util.List;

public record Summary(String id,
                      String text,
                      List<String> focus) {
}
