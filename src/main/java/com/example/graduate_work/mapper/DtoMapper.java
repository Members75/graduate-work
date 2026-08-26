package com.example.graduate_work.mapper;

import com.example.graduate_work.DTO.request.RegisterDto;
import com.example.graduate_work.DTO.response.AdResponse;
import com.example.graduate_work.DTO.response.CommentResponse;
import com.example.graduate_work.DTO.response.ExtendedAdResponse;
import com.example.graduate_work.DTO.request.UserDto;
import com.example.graduate_work.model.Ad;
import com.example.graduate_work.model.Comment;
import com.example.graduate_work.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface DtoMapper {

    UserDto toUserDto(User user);

    AdResponse toAdResponse(Ad ad);

    ExtendedAdResponse toExtendedAdResponse(Ad ad);

    CommentResponse toCommentResponse(Comment comment);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "passwordHash", ignore = true),
            @Mapping(target = "role", constant = "USER")
    })
    User toUserFromRegisterDto(RegisterDto dto);
}