package com.panucci.candidaturas.perfil;

import java.util.List;

public record Personal(String fullName,
                       String headline,
                       String city,
                       String state,
                       List<String> workModes,
                       String phone,
                       String email,
                       String linkedin,
                       String github,
                       String driverLicense) {
}
