package com.wipro.movielibrary.MovieDAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.movielibrary.model.Movie;

@Repository
public interface MovieDAO extends JpaRepository<Movie, String> {
	
	public List<Movie> findByMovieNameLike(String name);
	public List<Movie> findByMovieCollectionBetween(Long first,Long second);

}
