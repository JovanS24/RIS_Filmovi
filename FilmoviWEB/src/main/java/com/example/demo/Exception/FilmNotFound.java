package com.example.demo.Exception;

public class FilmNotFound extends RuntimeException {
	
    private static final long serialVersionUID = 1L;

    public FilmNotFound(String poruka, Integer id) {
        super(poruka + "\nUneti ID: " + id);
    }
}
