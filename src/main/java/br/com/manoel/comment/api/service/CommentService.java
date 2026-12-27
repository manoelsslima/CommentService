package br.com.manoel.comment.api.service;

import br.com.manoel.comment.api.client.CommentRejectedException;
import br.com.manoel.comment.api.client.ModerationClient;
import br.com.manoel.comment.api.model.CommentInputDTO;
import br.com.manoel.comment.api.model.ModerationOutputDTO;
import br.com.manoel.comment.domain.model.Comment;
import br.com.manoel.comment.domain.repository.CommentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final ModerationClient moderationClient;

    public CommentService(CommentRepository commentRepository, ModerationClient moderationClient) {
        this.commentRepository = commentRepository;
        this.moderationClient = moderationClient;
    }

    public Comment add(CommentInputDTO commentInputDTO) {
        ModerationOutputDTO moderationOutputDTO = moderationClient.moderateComment(Comment.builder().author(commentInputDTO.author()).text(commentInputDTO.text()).build());
        if (moderationOutputDTO.approved()) {
            Comment comment = Comment.builder()
                    .author(commentInputDTO.author())
                    .text(commentInputDTO.text())
                    .approved(true)
                    .build();
            return this.commentRepository.saveAndFlush(comment);
        } else {
            throw new CommentRejectedException(moderationOutputDTO.reason());
        }
    }

    public Page<Comment> listApproved(Pageable pageable) {
        return this.commentRepository.findByApprovedTrue(pageable);
    }

    public Optional<Comment> findOne(UUID commentId) {
        return this.commentRepository.findById(commentId);
    }
}
