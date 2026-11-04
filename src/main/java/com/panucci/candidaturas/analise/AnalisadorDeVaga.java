package com.panucci.candidaturas.analise;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.panucci.candidaturas.vaga.Vaga;
import org.springframework.stereotype.Service;

@Service
public class AnalisadorDeVaga {
    private final AnthropicClient anthropicClient = AnthropicOkHttpClient.fromEnv();

    public String analisarVaga(Vaga vaga) {
        String prompt = """
                Leia a vaga abaixo e responda SOMENTE com um JSON neste formato:
                {"obrigatorios": ["..."], "desejaveis": ["..."], "palavrasChave": ["..."]}
                Não escreva nada antes nem depois do JSON. Não use crases.
                
                Vaga:
                """ + vaga.texto();
        MessageCreateParams messageCreateParams = MessageCreateParams.builder()
                .model("claude-haiku-5-5")
                .maxTokens(1024L)
                .addUserMessage(prompt)
                .build();

        Message message = anthropicClient.messages().create(messageCreateParams);
        return message.content().get(0).text().get().text();
    }
}
