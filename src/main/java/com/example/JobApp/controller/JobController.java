package com.example.JobApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobController {

    @Autowired
    Userservice userservice;

    @PostMapping("/add")
    public void  hii(@RequestBody Jobsss jobsss)
    {

        userservice.addJobssM(jobsss);
    }
//    @GetMapping("/get")
//    public List<Jobsss> getAllJobs(){
//        return userservice.getAlljobs();
//    }

    @PostMapping("/add")
    public ResponseEntity<?>addJobs(@RequestBody Jobsss j)
    {
       return  ResponseEntity.status(201).body(userservice.addJob(j));
    }

    @GetMapping("/job/{id}")
    public Jobsss getJobId(@PathVariable int id){
        System.out.println("Hello world ");
        System.out.println("Hello world  2");

      return   userservice.getJobById(id);


    }


}