package com.panucci.candidaturas.perfil;

import java.util.List;

public record Project(String id,
                      String name,
                      String subtitle,
                      String context,
                      String type,
                      boolean inProduction,
                      String url,
                      List<String> stack,
                      List<Bullet> bullets) {
}
