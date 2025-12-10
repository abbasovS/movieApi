package com.spring.security.movieapi.mapper;

import com.spring.security.movieapi.dto.MovieRequestDto;
import com.spring.security.movieapi.dto.MovieResponseDto;
import com.spring.security.movieapi.model.Movie;

public class MovieMapper {

    public static MovieResponseDto toResponse(Movie movie) {

    return MovieResponseDto.builder()
            .title(movie.getTitle())
            .movieId(movie.getMovieId())
            .director(movie.getDirector())
            .movieCast(movie.getMovieCast())
            .poster(movie.getPoster())
            .studio(movie.getStudio())
            .releaseYear(movie.getReleaseYear())
            .build();

    }

    public static Movie toModel(MovieRequestDto movieRequestDto) {
        return Movie.builder().
                title(movieRequestDto.getTitle()).
                director(movieRequestDto.getDirector()).
                studio(movieRequestDto.getStudio()).
                releaseYear(movieRequestDto.getReleaseYear()).
                poster(movieRequestDto.getPoster()).
                movieCast(movieRequestDto.getMovieCast()).
                build();
    }
}
