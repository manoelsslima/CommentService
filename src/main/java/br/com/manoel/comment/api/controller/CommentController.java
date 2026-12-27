package br.com.manoel.comment.api.controller;

import br.com.manoel.comment.api.client.CommentNotFoundException;
import br.com.manoel.comment.api.model.CommentDetailOutputDTO;
import br.com.manoel.comment.api.model.CommentInputDTO;
import br.com.manoel.comment.api.model.CommentOutputDTO;
import br.com.manoel.comment.api.service.CommentService;
import br.com.manoel.comment.domain.model.Comment;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/comments")
@Slf4j
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentOutputDTO add(@RequestBody CommentInputDTO commentInputDTO) {
        log.info("POST /comments. Comment: {}", commentInputDTO);
        Comment comment = this.commentService.add(commentInputDTO);
        return convertToModel(comment);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<CommentOutputDTO> listApproved(@PageableDefault Pageable pageable) {
        Page<Comment> approvedComments = this.commentService.listApproved(pageable);
        return approvedComments.map(this::convertToModel);
    }

    @GetMapping("/{commentId}")
    @ResponseStatus(HttpStatus.OK)
    public CommentDetailOutputDTO findOne(@PathVariable UUID commentId) {
        Optional<Comment> comment = this.commentService.findOne(commentId);
        if (comment.isEmpty()) {
            throw new CommentNotFoundException("Comment not found");
        }
        return this.convertToDetailModel(comment.get());
    }

    private CommentOutputDTO convertToModel(Comment comment) {
        return CommentOutputDTO.builder()
                .id(comment.getId())
                .author(comment.getAuthor())
                .text(comment.getText())
                .build();
    }

    private CommentDetailOutputDTO convertToDetailModel(Comment comment) {
        return CommentDetailOutputDTO.builder()
                .id(comment.getId())
                .author(comment.getAuthor())
                .text(comment.getText())
                .createdAt(comment.getCreatedAt())
                .build();
    }

}
