package br.com.manoel.comment.api.model;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Builder
@Data
public class CommentOutputDTO {
    private UUID id;
    private String username;
    private String comment;
}
