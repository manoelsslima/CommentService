package br.com.manoel.comment.api.service;

import br.com.manoel.comment.api.model.CommentInputDTO;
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

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public Comment add(CommentInputDTO commentInputDTO) {
        // TODO: call moderate service
        Comment comment = Comment.builder()
                .username(commentInputDTO.username())
                .comment(commentInputDTO.comment())
                .approved(true)
                .build();
        return this.commentRepository.saveAndFlush(comment);
    }

    public Page<Comment> listApproved(Pageable pageable) {
        return this.commentRepository.findByApprovedTrue(pageable);
    }

    public Optional<Comment> findOne(UUID commentId) {
        return this.commentRepository.findById(commentId);
    }
}
