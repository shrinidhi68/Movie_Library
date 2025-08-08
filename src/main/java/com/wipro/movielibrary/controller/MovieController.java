package com.wipro.movielibrary.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.bind.annotation.ResponseBody;

import com.wipro.movielibrary.model.Movie;
import com.wipro.movielibrary.movieService.MovieService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class MovieController {

	@Autowired
	MovieService impl;

	@Autowired
	HttpSession httpSession;

	@GetMapping("/hello")
	@ResponseBody
	public String homePage() {
		return "Hello World";
	}

	@GetMapping("/")
	public ModelAndView test() {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.setViewName("Home");
		return modelAndView;
	}

	@GetMapping("/adminLoginPage")
	public ModelAndView loginPage() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("adminLogin");
		return mv;
	}

	@GetMapping("/searchPage")
	public ModelAndView searchPage(HttpServletRequest httpServletRequest) {
		ModelAndView mv = new ModelAndView();
		httpServletRequest.setAttribute("id", "0");
		mv.setViewName("searchPage");
		return mv;
	}

	@PostMapping("/login")
	public ModelAndView login(@RequestParam String userName, String userPassword) {
		return impl.checkLogin(userName, userPassword);
	}

	@PostMapping("/addMovie")
	public ModelAndView addMovie(@ModelAttribute Movie movie) {
		return impl.addMovie(movie);
	}

	@GetMapping("/backAdmin")
	public ModelAndView backAdmin() {
		ModelAndView mv = new ModelAndView();
		if (httpSession.getAttribute("adminId") != null) {
			mv.setViewName("menu");
		} else {
			mv.addObject("msg", "login session timeout relogin");
			mv.setViewName("Home");
		}
		return mv;
	}

	@GetMapping("/logout")
	public ModelAndView logout() {
		ModelAndView mv = new ModelAndView();
		httpSession.removeAttribute("adminId");
		mv.setViewName("Home");
		return mv;
	}

	@GetMapping("/modify")
	public ModelAndView modify() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("message");
		mv.addObject("msg", "Functionality not availabe still in progress!!!");
		return mv;
	}

	@GetMapping("/backHome")
	public ModelAndView backHome() {
		ModelAndView mv = new ModelAndView();
		httpSession.removeAttribute("movie");
		mv.setViewName("Home");
		return mv;
	}

	@GetMapping("/searchTest")
	public ModelAndView searchTest(@RequestParam String id, HttpServletRequest httpServletRequest) {
		ModelAndView mv = new ModelAndView();
		httpServletRequest.setAttribute("id", id);
		httpSession.removeAttribute("movie");
		mv.setViewName("searchPage");
		return mv;
	}

	@GetMapping("/searchId")
	public ModelAndView searchId(@RequestParam String name, HttpServletRequest httpServletRequest) {
		httpServletRequest.setAttribute("id", "1");
		return impl.searchCheckId(name);
	}

	@GetMapping("/backSearch")
	public ModelAndView backSearch(HttpServletRequest httpServletRequest) {
		ModelAndView mv = new ModelAndView();
		httpServletRequest.setAttribute("id", "0");
		httpSession.removeAttribute("movie");
		mv.setViewName("searchPage");
		return mv;
	}
	
	@GetMapping("/searchName")
	public ModelAndView searchName(@RequestParam String name,HttpServletRequest httpServletRequest) {
		httpServletRequest.setAttribute("id", "2");
		return impl.getByName(name);
	}
	
	@GetMapping("/searchCollection")
	public ModelAndView searchCollection(@RequestParam Long first,@RequestParam Long second,HttpServletRequest httpServletRequest) {
		httpServletRequest.setAttribute("id", "3");
		return impl.searchCollection(first, second);
	}
}
