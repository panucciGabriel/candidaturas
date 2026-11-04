package com.panucci.candidaturas.perfil;

import java.util.List;

public record MasterProfile(int version,
                            String updatedAt,
                            Personal personal,
                            Target target,
                            List<Summary> summaries,
                            List<Skill> skills,
                            List<Language> languages,
                            List<Project> projects,
                            List<Experience> experience,
                            List<Education> education,
                            List<String> certifications) {
}
