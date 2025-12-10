package com.spring.security.movieapi.dto;

import jakarta.validation.constraints.Min;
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
public class MovieRequestDto {
    @NotBlank(message = "title is required")
    String title;
    @NotBlank(message = "director cannot be empty")
    String director;
    @NotBlank(message = "studio cannot be empty")
    String studio;
    @NotBlank(message = "poster cannot be empty")
    String poster;
    Set<String> movieCast;
    @Min(1900)
    Integer releaseYear;
    @NotBlank(message = "please provide  movies poster")
    String posterUrl;
}
