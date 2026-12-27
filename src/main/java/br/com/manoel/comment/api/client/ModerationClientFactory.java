package br.com.manoel.comment.api.client;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class ModerationClientFactory {

    private final RestClient.Builder builder;

    public RestClient moderationRestClient() {
        return builder.baseUrl("http://localhost:8082/api/v1/moderation")
                .requestFactory(generateClientHttpRequestFactory()) // customiza o SimpleClientHttpRequestFactory
                .defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
                    throw new CommentServiceBadGatwayException();
                }) // customiza a exceção em caso de falha na comunicação com o outro serviço
                .build();
    }

    /**
     * SimpleClientHttpRequestFactory customizado para definir os timeouts.
     *
     * @return ClientHttpRequestFactory customizado
     */
    private ClientHttpRequestFactory generateClientHttpRequestFactory() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setReadTimeout(Duration.ofSeconds(5));
        factory.setConnectTimeout(Duration.ofSeconds(5));
        return factory;
    }
}
