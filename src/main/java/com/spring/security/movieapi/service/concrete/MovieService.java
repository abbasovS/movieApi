package com.spring.security.movieapi.service.concrete;

import com.spring.security.movieapi.dto.MoviePageResponse;
import com.spring.security.movieapi.dto.MovieRequestDto;
import com.spring.security.movieapi.dto.MovieResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface MovieService {

    MovieResponseDto getMovie(Integer movieId);

    List<MovieResponseDto> getAllMovies();

    MovieResponseDto addMovie(MovieRequestDto movieRequestDto, MultipartFile file) throws IOException;
    void deleteMovie(Integer movieId);
    MovieResponseDto updateMovie(Integer movieId, MovieRequestDto movieRequestDto, MultipartFile file) throws IOException;


    MoviePageResponse getAllMoviesWithPage(Integer pageNumber,Integer pageSize);
    MoviePageResponse getAllMoviesWithPageAndSorting(Integer pageNumber,Integer pageSize,String sortBy,String dir);
}
