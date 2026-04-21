package com.example.demo.Exception;

public class ListaNotFound extends RuntimeException {
	
    private static final long serialVersionUID = 1L;

    public ListaNotFound(String poruka, Integer id) {
        super(poruka + "\nUneti ID: " + id);
    }
}
