package br.com.manoel.comment.api.model;

import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.UUID;

@Builder
@Data
public class CommentDetailOutputDTO {
    private UUID id;
    private String username;
    private String comment;
    private OffsetDateTime createdAt;
}
