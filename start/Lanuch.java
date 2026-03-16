package tech.codehunt.start;

import java.sql.Connection;
import java.sql.DriverManager;

import tech.codehunt.logic.Logic;

public class Lanuch {
    public static void main(String[] args) {
    	
    	Logic log = new Logic();
    	log.doStart();
    }
}