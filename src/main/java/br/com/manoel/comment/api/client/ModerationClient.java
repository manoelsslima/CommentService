package br.com.manoel.comment.api.client;

import br.com.manoel.comment.api.model.ModerationOutputDTO;
import br.com.manoel.comment.domain.model.Comment;

public interface ModerationClient {
    ModerationOutputDTO moderateComment(Comment comment);
}
