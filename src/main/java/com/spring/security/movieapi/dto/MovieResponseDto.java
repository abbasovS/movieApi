package com.spring.security.movieapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class MovieResponseDto {
    Integer movieId;
    String title;
    String director;
    String studio;
    String poster;
    Set<String> movieCast;
    Integer releaseYear;
    String posterUrl;
}
