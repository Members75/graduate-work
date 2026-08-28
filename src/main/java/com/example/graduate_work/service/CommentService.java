package com.example.graduate_work.service;

import com.example.graduate_work.DTO.request.CreateOrUpdateCommentDto;
import com.example.graduate_work.DTO.response.CommentResponse;
import com.example.graduate_work.DTO.response.CommentsListResponse;
import com.example.graduate_work.exception.AccessDeniedException;
import com.example.graduate_work.exception.ResourceNotFoundException;
import com.example.graduate_work.mapper.DtoMapper;
import com.example.graduate_work.model.Ad;
import com.example.graduate_work.model.Comment;
import com.example.graduate_work.model.User;
import com.example.graduate_work.repository.AdRepository;
import com.example.graduate_work.repository.CommentRepository;
import com.example.graduate_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final DtoMapper dtoMapper;

    @Transactional
    public CommentResponse addComment(Long adId, CreateOrUpdateCommentDto dto) {
        Ad ad = adRepository.findById(adId)
                .orElseThrow(() -> new ResourceNotFoundException("Объявление не найдено"));
        User author = getCurrentUser();

        Comment comment = new Comment();
        comment.setAd(ad);
        comment.setAuthor(author);
        comment.setText(dto.getText());
        commentRepository.save(comment);
        return dtoMapper.toCommentResponse(comment);
    }

    public CommentsListResponse getComments(Long adId) {
        List<Comment> comments = commentRepository.findByAdId(adId);
        CommentsListResponse response = new CommentsListResponse();
        response.setCount(comments.size());
        response.setResults(comments.stream().map(dtoMapper::toCommentResponse).toList());
        return response;
    }

    @Transactional
    public void deleteComment(Long adId, Long commentId) {
        Comment comment = findCommentOrThrow(commentId);
        if (!comment.getAd().getId().equals(adId)) {
            throw new ResourceNotFoundException("Комментарий не принадлежит объявлению");
        }
        checkOwnerOrAdmin(comment.getAuthor());
        commentRepository.delete(comment);
    }

    @Transactional
    public CommentResponse updateComment(Long adId, Long commentId, CreateOrUpdateCommentDto dto) {
        Comment comment = findCommentOrThrow(commentId);
        if (!comment.getAd().getId().equals(adId)) {
            throw new ResourceNotFoundException("Комментарий не принадлежит объявлению");
        }
        checkOwnerOrAdmin(comment.getAuthor());
        comment.setText(dto.getText());
        commentRepository.save(comment);
        return dtoMapper.toCommentResponse(comment);
    }

    // ─── Вспомогательные методы ───

    private Comment findCommentOrThrow(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Комментарий не найден"));
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userRepository.findByLogin(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден"));
    }

    private void checkOwnerOrAdmin(User author) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!author.getLogin().equals(auth.getName()) && !isAdmin) {
            throw new AccessDeniedException("Доступ запрещён: вы не владелец");
        }
    }
}