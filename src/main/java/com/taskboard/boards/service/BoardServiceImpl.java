
package com.taskboard.boards.service;

import com.taskboard.boards.dto.BoardRequestDto;
import com.taskboard.boards.dto.BoardResponseDto;
import com.taskboard.boards.entity.BoardEntity;
import com.taskboard.boards.repository.BoardRepository;
import com.taskboard.common.exception.ResourceNotFoundException;
import com.taskboard.users.entity.UserEntity;
import com.taskboard.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final UserRepository userRepository;

    @Override
    public BoardResponseDto createBoard(BoardRequestDto requestDto, String email) {

        UserEntity owner = getUserByEmail(email);

        BoardEntity board = new BoardEntity();
        board.setTitle(requestDto.getTitle());
        board.setDescription(requestDto.getDescription());
        board.setOwner(owner);

        BoardEntity savedBoard = boardRepository.save(board);

        return mapToResponse(savedBoard);
    }

    @Override
    public List<BoardResponseDto> getMyBoards(String email) {

        UserEntity owner = getUserByEmail(email);

        return boardRepository.findByOwnerId(owner.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public BoardResponseDto getBoardById(Long boardId, String email) {

        UserEntity owner = getUserByEmail(email);

        BoardEntity board = getOwnedBoard(boardId, owner.getId());

        return mapToResponse(board);
    }

    @Override
    public BoardResponseDto updateBoard(
            Long boardId,
            BoardRequestDto requestDto,
            String email) {

        UserEntity owner = getUserByEmail(email);

        BoardEntity board = getOwnedBoard(boardId, owner.getId());

        board.setTitle(requestDto.getTitle());
        board.setDescription(requestDto.getDescription());

        BoardEntity updatedBoard = boardRepository.save(board);

        return mapToResponse(updatedBoard);
    }

    @Override
    public void deleteBoard(Long boardId, String email) {

        UserEntity owner = getUserByEmail(email);

        BoardEntity board = getOwnedBoard(boardId, owner.getId());

        boardRepository.delete(board);
    }

    private UserEntity getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));
    }

    private BoardEntity getOwnedBoard(Long boardId, Long ownerId) {
        return boardRepository.findById(boardId)
                .filter(board -> board.getOwner().getId().equals(ownerId))
                .orElseThrow(() ->
                        new ResourceNotFoundException("Board not found."));
    }

    private BoardResponseDto mapToResponse(BoardEntity board) {
        return new BoardResponseDto(
                board.getId(),
                board.getTitle(),
                board.getDescription(),
                board.getOwner().getId(),
                board.getOwner().getName(),
                board.getCreatedAt(),
                board.getUpdatedAt()
        );
    }
}
