package br.com.manoel.comment.domain.repository;

import br.com.manoel.comment.domain.model.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface CommentRepository extends JpaRepository<Comment, UUID> {

    @Query("FROM Comment c WHERE c.approved is true")
    Page<Comment> findByApprovedTrue(Pageable pageable);
}
