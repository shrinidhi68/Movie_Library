package com.wipro.movielibrary.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Movie {
	
	@Id
	private String movieId;
	private String movieName;
	private Long movieCollection;
	public String getMovieId() {
		return movieId;
	}
	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public Long getMovieCollection() {
		return movieCollection;
	}
	public void setMovieCollection(Long movieCollection) {
		this.movieCollection = movieCollection;
	}
	public Movie(String movieId, String movieName, Long movieCollection) {
		super();
		this.movieId = movieId;
		this.movieName = movieName;
		this.movieCollection = movieCollection;
	}
	public Movie() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", movieName=" + movieName + ", movieCollection=" + movieCollection + "]";
	}

}
