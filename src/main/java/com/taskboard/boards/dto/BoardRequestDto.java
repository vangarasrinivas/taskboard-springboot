
package com.taskboard.boards.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardRequestDto {

    @NotBlank(message = "Board title is required.")
    @Size(max = 100, message = "Board title must not exceed 100 characters.")
    private String title;

    @Size(max = 1000, message = "Board description must not exceed 1000 characters.")
    private String description;
}
