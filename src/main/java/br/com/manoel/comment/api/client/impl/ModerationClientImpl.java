package br.com.manoel.comment.api.client.impl;

import br.com.manoel.comment.api.client.ModerationClient;
import br.com.manoel.comment.api.client.ModerationClientFactory;
import br.com.manoel.comment.api.model.ModerationOutputDTO;
import br.com.manoel.comment.domain.model.Comment;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ModerationClientImpl implements ModerationClient {

    private final RestClient restClient;

    public ModerationClientImpl(ModerationClientFactory factory) {
        this.restClient = factory.moderationRestClient();
    }

    @Override
    public ModerationOutputDTO moderateComment(Comment comment) {
        return restClient.post()
//                .uri("/api/v1/moderation", comment)
                .body(comment)
                .retrieve() // executa a chamada
                .body(ModerationOutputDTO.class);
    }
}
