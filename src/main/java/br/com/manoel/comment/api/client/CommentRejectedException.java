package br.com.manoel.comment.api.client;

public class CommentRejectedException extends RuntimeException {

    public CommentRejectedException(String message) {
        super(message);
    }
}
