package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.demo.DTO.AuthenticationRequest;
import com.example.demo.DTO.KoristnikDTO;
import com.example.demo.Service.loginService;
import com.example.demo.security.CustomUserDetail;
import com.example.demo.security.MyDetailUserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping("/auth/")
public class LoginController {

	@Autowired
	MyDetailUserService userservice;

	@Autowired
	AuthenticationManager authmgr;

	@Autowired
	loginService service;

	@PostMapping("login")
	public String login(@Valid @ModelAttribute("AuthenticationRequest") AuthenticationRequest authenticationRequest,
			BindingResult result, Model model, HttpServletRequest request) {

		if (result.hasErrors()) {
			model.addAttribute("errors", result.getAllErrors());
			return "index";
		}

		try {
			System.out.println("Authentifikacija....");
			authmgr.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(),
					authenticationRequest.getPassword()));

			CustomUserDetail userdetails = (CustomUserDetail) userservice
					.loadUserByUsername(authenticationRequest.getUsername());

			request.getSession().setAttribute("korisnik", userdetails.getKorisnik());
			
			System.out.println("Korisnik uspesno ulogovan: " + userdetails.getKorisnik().getUsername());

			
			UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userdetails, null, userdetails.getAuthorities());
				SecurityContextHolder.getContext().setAuthentication(auth);
				request.getSession().setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());
			
			return "redirect:/film/lista";

		} catch (AuthenticationException e) {
			System.out.println("Greška u autentifikaciji: " + e.getLocalizedMessage());
			model.addAttribute("poruka", "Neispravni podaci!");
			return "index";
		} catch (Exception e) {
			System.out.println("Nepoznata greška: " + e.getMessage());
			model.addAttribute("poruka", "Greška: " + e.getMessage());
			return "index";
		}
	}

	@PostMapping("registracija")
	public String registracija(@Valid @ModelAttribute("koristnikDTO") KoristnikDTO dto, BindingResult result,
			Model model) {
		if (result.hasErrors()) {
			model.addAttribute("errors", result.getAllErrors());
			return "registracija";
		}

		if (service.findByUsername(dto.getUsername()) != null) {
			model.addAttribute("poruka", "Korisničko ime već postoji!");
			return "registracija";
		}
		if (service.findByEmail(dto.getEmail()) != null) {
		    model.addAttribute("poruka", "Email već postoji!");
		    return "registracija";
		}
		if (service.dodajKorisnika(dto)) {
			model.addAttribute("poruka", "Uspešna registracija! Prijavite se.");
			return "index";
		} else {
			model.addAttribute("poruka", "Neuspešna registracija!");
			return "registracija";
		}
	}

	@GetMapping("redirectToRegistracija")
	public String redirectToRegistracija() {
		return "registracija";
	}

	@GetMapping("logout")
	public String logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return "redirect:/";
	}

	@GetMapping("gost")
	public String gost(HttpServletRequest request) {
		request.getSession().invalidate();
		return "redirect:/film/lista";
	}

}