package com.js.board;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @PostMapping
    public BoardEntity createBoard(@RequestBody BoardEntity board) {
        return boardService.createBoard(board.getTitle(), board.getContent());
    }

    @GetMapping
    public List<BoardEntity> getBoardList() {
        return boardService.getBoardList();
    }

    @GetMapping("/{id}")
    public BoardEntity getBoard(@PathVariable Integer id) {
        return boardService.getBoard(id);
    }

    @PutMapping("/{id}")
    public BoardEntity updateBoard(@PathVariable Integer id, @RequestBody BoardEntity board) {
        return boardService.updateBoard(id, board.getTitle(), board.getContent());
    }

    @DeleteMapping("/{id}")
    public void deleteBoard(@PathVariable Integer id) {
        boardService.deleteBoard(id);
    }

}
