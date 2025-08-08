package com.wipro.movielibrary.movieServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.wipro.movielibrary.MovieDAO.MovieDAO;
import com.wipro.movielibrary.model.Movie;
import com.wipro.movielibrary.movieService.MovieService;

import jakarta.servlet.http.HttpSession;

@Service

public class MovieServiceImpl implements MovieService {

	@Autowired
	MovieDAO dao;

	@Autowired
	HttpSession httpSession;

	@Override
	public Movie getById(String id) {
		Optional<Movie> movie = dao.findById(id);
		if (movie.isEmpty()) {
			return null;
		}
		return movie.get();
	}

	@Override
	public ModelAndView getByName(String name) {
		ModelAndView mv = new ModelAndView();
		List<Movie> list = dao.findByMovieNameLike("%" + name.toUpperCase() + "%");
		if (!list.isEmpty()) {
			httpSession.setAttribute("movie", list);
			mv.addObject("movie", list);
			mv.setViewName("searchPage");
		} else {
			mv.setViewName("error");
			mv.addObject("error", "Sorry no matches found for the search criteria");
		}
		return mv;
	}

	@Override
	public ModelAndView checkLogin(String id, String password) {
		ModelAndView mv = new ModelAndView();

		if (id.equals("stella@gmail.com")) {
			if (password.equals("stellar")) {
				httpSession.setAttribute("adminId", id);
				mv.setViewName("menu");
				mv.addObject("msg", "successfully login");
			} else {
				mv.setViewName("adminLogin");
				mv.addObject("msg", "enter password Correctly");
			}
		} else {
			mv.setViewName("adminLogin");
			mv.addObject("msg", "enter userId Correctly");
		}

		return mv;
	}

	@Override
	public ModelAndView addMovie(Movie movie) {
		ModelAndView mv = new ModelAndView();
		if (httpSession.getAttribute("adminId") != null) {
			Movie movie2 = getById(movie.getMovieId());
			if (movie2 == null) {
				dao.save(movie);
				mv.addObject("msg", "Movie Added Successfully");
				mv.setViewName("message");
			} else {
				mv.addObject("msg", "Movie Id is already present");
				mv.setViewName("message");
			}
		} else {
			mv.addObject("msg", "login session timeout relogin");
			mv.setViewName("Home");
		}
		return mv;
	}

	public ModelAndView searchCheckId(String id) {
		ModelAndView mv = new ModelAndView();
		Movie movie = getById(id);
		List<Movie> l = new ArrayList<Movie>();
		l.add(movie);
		if (movie != null) {
			httpSession.setAttribute("movie", l);
			mv.addObject("movie", movie);
			mv.setViewName("searchPage");
		} else {
			mv.setViewName("error");
			mv.addObject("error", "Sorry no matches found for the search criteria");
		}
		return mv;
	}

	@Override
	public ModelAndView searchCollection(Long first, Long second) {
		ModelAndView mv = new ModelAndView();
		List<Movie> list=dao.findByMovieCollectionBetween(first, second);
		if (!list.isEmpty()) {
			httpSession.setAttribute("movie", list);
			mv.addObject("movie", list);
			mv.setViewName("searchPage");
		} else {
			mv.setViewName("error");
			mv.addObject("error", "Sorry no matches found for the search criteria");
		}
		return mv;
		
	}

}
