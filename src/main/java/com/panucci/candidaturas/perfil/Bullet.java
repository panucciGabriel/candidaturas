package com.panucci.candidaturas.perfil;

import java.util.List;

public record Bullet(String id,
                     String text,
                     List<String> skills) {
}
