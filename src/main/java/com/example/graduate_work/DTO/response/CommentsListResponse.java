package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Collections;
import java.util.List;

@Data
@Schema(description = "Список комментариев")
public class CommentsListResponse {
    @Schema(name = "count", example = "3", type = "integer", format = "int32")
    private Integer count = 0;

    @Schema(name = "results")
    private List<CommentResponse> results = Collections.emptyList();
}
