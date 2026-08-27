package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.CreateOrUpdateCommentDto;
import com.example.graduate_work.DTO.response.CommentResponse;
import com.example.graduate_work.DTO.response.CommentsListResponse;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Комментарии")
@RequestMapping(ApiPath.PATH_ADS)
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @Operation(summary = "Добавление комментария к объявлению", operationId = "addComment")
    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(schema = @Schema(implementation = CommentResponse.class)))
    @PostMapping(value = ApiPath.PATH_ADS_COMMENTS, consumes = "application/json")
    public ResponseEntity<CommentResponse> addComment(
            @PathVariable Integer adId,
            @Valid @RequestBody CreateOrUpdateCommentDto dto) {

        var comment = commentService.createComment(adId.longValue(), dto);

        var response = new CommentResponse();
        response.setPk(comment.getId().intValue());
        response.setText(comment.getText());
        response.setAdId(comment.getAd().getId().intValue());
        response.setAuthorId(comment.getAuthor().getId().intValue());
        response.setCreatedAt(comment.getCreatedAt());

        return ResponseEntity.status(201).body(response);
    }

    @Operation(summary = "Список комментариев к объявлению (публичный GET)", operationId = "listComments")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = CommentsListResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_COMMENTS)
    public ResponseEntity<CommentsListResponse> listComments(@PathVariable Integer adId) {
        // TODO: реализовать полноценный список с пагинацией
        var response = new CommentsListResponse();
        response.setCount(0);
        response.setItems(java.util.Collections.emptyList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Удаление комментария", operationId = "deleteComment")
    @ApiResponse(responseCode = "204", description = "No Content")
    @DeleteMapping(ApiPath.PATH_ADS_COMMENT_BY_IDS)
    public ResponseEntity<Void> deleteComment(
            @PathVariable Integer adId,
            @PathVariable Integer commentId) {

        commentService.deleteComment(commentId.longValue());
        return ResponseEntity.noContent().build();
    }
}