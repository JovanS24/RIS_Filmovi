package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.AuthenticationRequest;
import com.example.demo.security.CustomUserDetail;
import com.example.demo.security.MyDetailUserService;

@RestController
public class AuthController {

	@Autowired
	MyDetailUserService userservice;

	@Autowired
	AuthenticationManager authmgr;

	@PostMapping("/authenticate")
	public ResponseEntity<?> login(@RequestBody AuthenticationRequest request) {
		try {
	        System.out.println("Authentifikacija....");
	        authmgr.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

	        CustomUserDetail userdetails = (CustomUserDetail) userservice.loadUserByUsername(request.getUsername());
	        	        
	        return ResponseEntity.ok("Korisnik uspešno ulogovan!");
	    } catch (AuthenticationException e) {
	        System.out.println("Greška u autentifikaciji: " + e.getLocalizedMessage());
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Greška: " + e.getLocalizedMessage());
	    } catch (Exception e) {
	        System.out.println("Nepoznata greška: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Nepoznata greška: " + e.getMessage());
	    }
	}
}