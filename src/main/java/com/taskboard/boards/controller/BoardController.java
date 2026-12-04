
package com.taskboard.boards.controller;

import com.taskboard.boards.dto.BoardRequestDto;
import com.taskboard.boards.dto.BoardResponseDto;
import com.taskboard.boards.service.BoardService;
import com.taskboard.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class BoardController {

    private final BoardService boardService;

    @PostMapping
    public ResponseEntity<ApiResponse<BoardResponseDto>> createBoard(
            @Valid @RequestBody BoardRequestDto requestDto,
            Authentication authentication) {

        BoardResponseDto response = boardService.createBoard(
                requestDto,
                authentication.getName()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Board created successfully.", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BoardResponseDto>>> getMyBoards(
            Authentication authentication) {

        List<BoardResponseDto> boards = boardService.getMyBoards(
                authentication.getName()
        );

        return ResponseEntity.ok(
                ApiResponse.success("Boards retrieved successfully.", boards)
        );
    }

    @GetMapping("/{boardId}")
    public ResponseEntity<ApiResponse<BoardResponseDto>> getBoardById(
            @PathVariable Long boardId,
            Authentication authentication) {

        BoardResponseDto response = boardService.getBoardById(
                boardId,
                authentication.getName()
        );

        return ResponseEntity.ok(
                ApiResponse.success("Board retrieved successfully.", response)
        );
    }

    @PutMapping("/{boardId}")
    public ResponseEntity<ApiResponse<BoardResponseDto>> updateBoard(
            @PathVariable Long boardId,
            @Valid @RequestBody BoardRequestDto requestDto,
            Authentication authentication) {

        BoardResponseDto response = boardService.updateBoard(
                boardId,
                requestDto,
                authentication.getName()
        );

        return ResponseEntity.ok(
                ApiResponse.success("Board updated successfully.", response)
        );
    }

    @DeleteMapping("/{boardId}")
    public ResponseEntity<ApiResponse<Void>> deleteBoard(
            @PathVariable Long boardId,
            Authentication authentication) {

        boardService.deleteBoard(boardId, authentication.getName());

        return ResponseEntity.ok(
                ApiResponse.success("Board deleted successfully.", null)
        );
    }
}
