package com.panucci.candidaturas;

import com.panucci.candidaturas.analise.AnalisadorDeVaga;
import com.panucci.candidaturas.perfil.MasterProfile;
import com.panucci.candidaturas.vaga.Vaga;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@SpringBootApplication
public class CandidaturasApplication {

	public static void main(String[] args) {
		SpringApplication.run(CandidaturasApplication.class, args);
	}

	@Bean
	CommandLineRunner lerPersonal() {
		return args -> {
			ObjectMapper mapper = new ObjectMapper();
			InputStream arquivo =
					getClass().getResourceAsStream("/base-mestre.json");
			MasterProfile perfil = mapper.readValue(arquivo, MasterProfile.class);

			System.out.println(perfil.personal().fullName());
			System.out.println(perfil.projects().size());
		};
	}

	@Bean
	CommandLineRunner runner(AnalisadorDeVaga analisador) {
		return args -> {
			Path caminho = Path.of("vagas/vaga1.txt");
			String conteudo = Files.readString(caminho);
			Vaga vaga = new Vaga(caminho.getFileName().toString(), conteudo);

			System.out.println(vaga.arquivo());
			System.out.println(vaga.texto().lines().count());
			System.out.println(analisador.analisarVaga(vaga));
		};
	}
}
