package com.spring.security.movieapi.service.impl;
import com.spring.security.movieapi.dto.MoviePageResponse;
import com.spring.security.movieapi.dto.MovieRequestDto;
import com.spring.security.movieapi.dto.MovieResponseDto;
import com.spring.security.movieapi.exception.FileExistsException;
import com.spring.security.movieapi.exception.MovieNotFoundException;
import com.spring.security.movieapi.mapper.MovieMapper;
import com.spring.security.movieapi.model.Movie;
import com.spring.security.movieapi.repository.MovieRepository;
import com.spring.security.movieapi.service.concrete.FileService;
import com.spring.security.movieapi.service.concrete.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

   private final MovieRepository movieRepository;

   private final FileService fileService;

    @Value("${project.poster}")
    private String path;

    @Value("${base.url}")
    private String baseUrl;

    @Override
    public MovieResponseDto getMovie(Integer movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new MovieNotFoundException("Movie Not Found"));

        String posterUrl=baseUrl+"file/"+movie.getPoster();

       return   MovieMapper.toResponse(movie);

    }

    @Override
    public List<MovieResponseDto> getAllMovies() {
        List<Movie> allMovies = movieRepository.findAll();
        return allMovies.stream().map(MovieMapper::toResponse).toList();


    }

    @Override
    public MoviePageResponse getAllMoviesWithPage(Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        Page<Movie> moviesPages = movieRepository.findAll(pageable);
        List<Movie> movies = moviesPages.getContent();
        List<MovieResponseDto> moviesDto=new ArrayList<>();

        for(Movie movie:movies){
            String posterUrl=baseUrl+"file/"+movie.getPoster();
            MovieResponseDto movieDto=MovieMapper.toResponse(movie);
            moviesDto.add(movieDto);
        }
        return new MoviePageResponse(moviesDto,pageNumber,pageSize, moviesPages.getTotalPages(), (int)moviesPages.getTotalElements(),moviesPages.isLast());
    }

    @Override
    public MoviePageResponse getAllMoviesWithPageAndSorting(Integer pageNumber, Integer pageSize, String sortBy, String dir) {
        Sort sort=dir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending(): Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        Page<Movie> moviesPages = movieRepository.findAll(pageable);
        List<Movie> movies = moviesPages.getContent();
        List<MovieResponseDto> moviesDto=new ArrayList<>();
        for(Movie movie:movies){
            String posterUrl=baseUrl+"file/"+movie.getPoster();
            MovieResponseDto movieDto=MovieMapper.toResponse(movie);
            moviesDto.add(movieDto);

        }
        return new MoviePageResponse(moviesDto,pageNumber,pageSize, moviesPages.getTotalPages(), (int)moviesPages.getTotalElements(),moviesPages.isLast());
    }

    @Override
    public MovieResponseDto addMovie(MovieRequestDto movieRequestDto, MultipartFile file) throws IOException {
        if(Files.exists(Paths.get(path+ File.separator+file.getOriginalFilename()))){
            throw new FileExistsException("File already exists");
        };

        String uploadedFile = fileService.uploadFile(path, file);

        movieRequestDto.setPoster(uploadedFile);

        Movie save = movieRepository.save(MovieMapper.toModel(movieRequestDto));

        String posterUrl=baseUrl+"file/"+uploadedFile;

        return MovieMapper.toResponse(save);



    }

    @Override
    public void deleteMovie(Integer movieId) {

       movieRepository.deleteById(movieId);
    }

    @Override
    public MovieResponseDto updateMovie(Integer movieId, MovieRequestDto movieRequestDto, MultipartFile file) throws IOException {
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new MovieNotFoundException("Movie Not Found"));

        String filename=movie.getPoster();

        if(file != null){
            Files.deleteIfExists(Paths.get(path+ File.separator+filename));
            filename=fileService.uploadFile(path, file);

        }

        movie.setPoster(movieRequestDto.getPoster());
        movie.setTitle(movieRequestDto.getTitle());
        movie.setMovieCast(movieRequestDto.getMovieCast());
        movie.setDirector(movieRequestDto.getDirector());
        movie.setStudio(movieRequestDto.getStudio());
        movie.setReleaseYear(movieRequestDto.getReleaseYear());
        movieRepository.save(movie);

        String posterUrl=baseUrl+"file/"+filename;
        return MovieMapper.toResponse(movie);


    }
}
