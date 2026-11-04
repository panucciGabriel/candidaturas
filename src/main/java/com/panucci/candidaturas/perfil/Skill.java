package com.panucci.candidaturas.perfil;

import java.util.List;

public record Skill(String name,
                    String category,
                    List<String> aliases,
                    List<String> evidence) {
}
