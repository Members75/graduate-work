package com.example.graduate_work.mapper;

import com.example.graduate_work.DTO.request.RegisterDto;
import com.example.graduate_work.DTO.response.*;
import com.example.graduate_work.DTO.request.UserDto;
import com.example.graduate_work.model.Ad;
import com.example.graduate_work.model.Comment;
import com.example.graduate_work.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface DtoMapper {

    // ─── User ───
    UserDto toUserDto(User user);

    UserResponse toUserResponse(User user);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "passwordHash", ignore = true),
            @Mapping(target = "ads", ignore = true),
            @Mapping(target = "comments", ignore = true),
            @Mapping(target = "avatarPath", ignore = true),
            @Mapping(target = "role", expression = "java(dto.getRole() != null ? dto.getRole().name() : \"USER\")")
    })
    User toUserFromRegisterDto(RegisterDto dto);

    // ─── Ad ───
    @Mapping(source = "id", target = "pk")
    @Mapping(source = "author.id", target = "authorId")
    AdResponse toAdResponse(Ad ad);

    @Mapping(source = "id", target = "pk")
    @Mapping(source = "author.firstName", target = "authorFirstName")
    @Mapping(source = "author.lastName", target = "authorLastName")
    @Mapping(source = "author.login", target = "email")
    @Mapping(source = "imagePath", target = "image")
    @Mapping(source = "author.phone", target = "phone")
    ExtendedAdResponse toExtendedAdResponse(Ad ad);

    // ─── Comment ───
    @Mapping(source = "author.id", target = "author")
    @Mapping(source = "author.avatarPath", target = "authorImage")
    @Mapping(source = "author.firstName", target = "authorFirstName")
    @Mapping(source = "id", target = "pk")
    @Mapping(target = "createdAt", expression = "java(comment.getCreatedAt() != null ? comment.getCreatedAt().toEpochMilli() : null)")
    CommentResponse toCommentResponse(Comment comment);
}