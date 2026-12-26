<img src="./assets/banner.svg" width="100%" alt="Candidaturas: lê o texto de uma vaga e separa os requisitos com IA.">

Programa em **Java 21** e **Spring Boot 4** que lê o texto de uma vaga e usa a API do Claude para separar o que é obrigatório, o que é desejável e as palavras-chave. Nasceu da minha própria busca por vaga. **Em construção.**

## Como funciona

```mermaid
flowchart LR
  V[vaga1.txt] --> A[AnalisadorDeVaga]
  A -- prompt --> C[API do Claude]
  C -- JSON --> R[obrigatórios<br/>desejáveis<br/>palavras-chave]
```

A regra do projeto é que **a IA escolhe, mas não inventa**: os fatos do currículo ficam em um arquivo, a base mestre, e só o que está lá poderá ser usado.

## O que já faz

- Lê a base mestre (`base-mestre.json`) em `records` do Java
- Lê a vaga de um arquivo de texto
- Envia a vaga à API e mostra o JSON com os requisitos

## Como rodar

Você precisa de Java 21 e de uma chave da [API da Anthropic](https://console.anthropic.com), que é paga por uso.

```powershell
git clone https://github.com/panucciGabriel/candidaturas.git
cd candidaturas
copy src\main\resources\base-mestre.exemplo.json src\main\resources\base-mestre.json
mkdir vagas
```

Cole o texto da vaga em `vagas/vaga1.txt`, defina a variável de ambiente `ANTHROPIC_API_KEY` e rode:

```powershell
.\mvnw.cmd spring-boot:run
```

A base mestre real e as vagas ficam fora do Git, porque têm dados pessoais. O repositório traz só um exemplo com dados inventados.

## Próximos passos

- [ ] Transformar a resposta da IA em objeto Java (`Analise`)
- [ ] Dar uma nota de compatibilidade entre a vaga e o perfil
- [ ] Gerar o currículo em PDF para cada vaga
- [ ] Testes automatizados

---

Feito por **[Gabriel Panucci](https://github.com/panucciGabriel)** · [LinkedIn](https://www.linkedin.com/in/gabriel-panucci)
