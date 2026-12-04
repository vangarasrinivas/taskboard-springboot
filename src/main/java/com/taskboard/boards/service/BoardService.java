package com.taskboard.boards.service;

import com.taskboard.boards.dto.BoardRequestDto;
import com.taskboard.boards.dto.BoardResponseDto;

import java.util.List;

public interface BoardService {

    BoardResponseDto createBoard(BoardRequestDto requestDto, String email);

    List<BoardResponseDto> getMyBoards(String email);

    BoardResponseDto getBoardById(Long boardId, String email);

    BoardResponseDto updateBoard(Long boardId, BoardRequestDto requestDto, String email);

    void deleteBoard(Long boardId, String email);
}