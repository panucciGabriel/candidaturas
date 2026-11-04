package com.panucci.candidaturas.perfil;

public record Education(String id,
                        String course,
                        String institution,
                        String mode,
                        String status,
                        String start,
                        int currentSemester,
                        int totalSemesters,
                        String expectedEnd) {
}
