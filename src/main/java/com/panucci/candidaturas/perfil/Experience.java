package com.panucci.candidaturas.perfil;

import java.util.List;

public record Experience(String id,
                         String role,
                         String company,
                         String city,
                         String start,
                         String end,
                         List<Bullet> bullets) {
}
