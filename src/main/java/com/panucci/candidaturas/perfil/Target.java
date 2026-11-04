package com.panucci.candidaturas.perfil;

import java.util.List;

public record Target(String level,
                     List<String> areas,
                     List<String> notInterested) {
}
