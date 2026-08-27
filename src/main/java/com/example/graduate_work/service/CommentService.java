package com.example.graduate_work.service;

import com.example.graduate_work.DTO.request.CreateOrUpdateCommentDto;
import com.example.graduate_work.exception.ResourceNotFoundException;
import com.example.graduate_work.exception.AccessDeniedException;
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

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;

    public Comment createComment(Long adId, CreateOrUpdateCommentDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = auth.getName();

        Ad ad = adRepository.findById(adId)
                .orElseThrow(() -> new ResourceNotFoundException("Ad not found"));
        User author = userRepository.findByLogin(currentLogin)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found"));

        Comment comment = new Comment();
        comment.setAd(ad);
        comment.setAuthor(author);
        comment.setText(dto.getText());

        return commentRepository.save(comment);
    }

    public void deleteComment(Long commentId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = auth.getName();

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
        User currentUser = userRepository.findByLogin(currentLogin)
                .orElseThrow(() -> new ResourceNotFoundException("Current user not found"));

        if (!comment.getAuthor().getId().equals(currentUser.getId()) && !isAdmin(auth)) {
            throw new AccessDeniedException("You can't delete this comment");
        }

        commentRepository.deleteById(commentId);
    }

    private boolean isAdmin(Authentication auth) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}