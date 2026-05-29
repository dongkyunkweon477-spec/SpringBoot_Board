package com.js.board;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final BoardRepository boardRepository;

    public CommentEntity createComment(Integer boardId, String content) {
        CommentEntity comment = new CommentEntity();
        BoardEntity board = boardRepository.findById(boardId).orElse(null);
        comment.setBoard(board);
        comment.setContent(content);
        comment.setCreatedAt(LocalDateTime.now());
        return commentRepository.save(comment);
    }

    public CommentEntity readComment(Integer id){
        return commentRepository.findById(id).orElse(null);
    }

    public CommentEntity updateComment(Integer id, String content) {
        CommentEntity comment = readComment(id);
        comment.setContent(content);
        return commentRepository.save(comment);
    }

    public void deleteComment(Integer id) {
        commentRepository.deleteById(id);
    }
}
