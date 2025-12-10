package com.spring.security.movieapi.controller;

import com.spring.security.movieapi.dto.MoviePageResponse;
import com.spring.security.movieapi.dto.MovieRequestDto;
import com.spring.security.movieapi.dto.MovieResponseDto;
import com.spring.security.movieapi.exception.EmptyFileException;
import com.spring.security.movieapi.service.impl.MovieServiceImpl;
import com.spring.security.movieapi.utils.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("v1/api/movie")
@RequiredArgsConstructor
public class MovieController {

    private final MovieServiceImpl movieService;


    @PostMapping("/add")
    public ResponseEntity<MovieResponseDto> addMovie(@RequestPart MultipartFile file, String MovieRequestDto) throws IOException {


        if(file.isEmpty()){
            throw new EmptyFileException("File is empty");
        }
        MovieRequestDto movieRequestDto = convertToMovieRequestDto(MovieRequestDto);

        return new ResponseEntity<>(movieService.addMovie(movieRequestDto, file), HttpStatus.CREATED);

    }

    @GetMapping("/all")
    public ResponseEntity<List<MovieResponseDto>> getAll() {
        return new ResponseEntity<>(movieService.getAllMovies(), HttpStatus.OK);
    }

    @GetMapping("{movieId}")
    public ResponseEntity<MovieResponseDto> getMovie(@PathVariable Integer movieId) {
        return new ResponseEntity<>(movieService.getMovie(movieId), HttpStatus.OK);
    }

    private MovieRequestDto convertToMovieRequestDto(String movieDtoObject) {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(movieDtoObject, MovieRequestDto.class);
    }


    @DeleteMapping("/{movieId}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Integer movieId) {
        movieService.deleteMovie(movieId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{movieId}")
    public ResponseEntity<MovieResponseDto> updateMovie(@PathVariable Integer movieId, @RequestPart MultipartFile file,@RequestPart String movieDtoObj) throws IOException {
        if(file.isEmpty()) file=null;
        MovieRequestDto movieRequestDto = convertToMovieRequestDto(movieDtoObj);

       return ResponseEntity.ok(movieService.updateMovie(movieId,movieRequestDto,file));
    }

    @GetMapping("/allMoviesPage")
    public ResponseEntity<MoviePageResponse> getAllMoviesPage(
            @RequestParam(defaultValue = AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,
            @RequestParam(defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize

    ) {
        return  ResponseEntity.ok(movieService.getAllMoviesWithPage(pageNumber,pageSize));

    }

    @GetMapping("/allMoviesPageAndSort")
    public ResponseEntity<MoviePageResponse> getAllMoviesPageAndSorting(
            @RequestParam(defaultValue = AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,
            @RequestParam(defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
            @RequestParam(defaultValue = AppConstants.SORT_BY,required = false) String sortBy,
            @RequestParam(defaultValue = AppConstants.PAGE_DIR,required = false) String dir

    ) {
        return  ResponseEntity.ok(movieService.getAllMoviesWithPageAndSorting(pageNumber,pageSize,sortBy,dir));

    }
}
