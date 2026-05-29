package com.js.board;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class BoardService {

    private final BoardRepository boardRepository;


    public BoardEntity createBoard(String title, String content) {
        BoardEntity board = new BoardEntity();
        board.setTitle(title);
        board.setContent(content);
        board.setCreatedAt(LocalDateTime.now());
        return boardRepository.save(board);
    }

    public BoardEntity updateBoard(Integer id, String title, String content) {
        BoardEntity board = getBoard(id);
        board.setTitle(title);
        board.setContent(content);
        return boardRepository.save(board);
    }

    public void deleteBoard(Integer id) {
        boardRepository.deleteById(id);
    }

    public BoardEntity getBoard(Integer id) {
        return boardRepository.findById(id).orElse(null);
    }

    public List<BoardEntity> getBoardList() {
        return boardRepository.findAll();
    }


}
