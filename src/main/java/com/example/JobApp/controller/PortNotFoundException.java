package com.example.JobApp.controller;

public class PortNotFoundException extends  RuntimeException{


    public PortNotFoundException(String message){
        super(message);
    }
}
