package com.wipro.movielibrary.movieService;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.wipro.movielibrary.model.Movie;

@Service
public interface MovieService {
	public Movie getById(String id);
	public ModelAndView getByName(String name);
	public ModelAndView checkLogin(String id,String password);
	public ModelAndView addMovie(Movie movie);
	public ModelAndView searchCheckId(String id);
	public ModelAndView searchCollection(Long first,Long second);

}
