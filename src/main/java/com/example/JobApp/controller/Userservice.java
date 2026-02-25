package com.example.JobApp.controller;

//import com.example.JobApp.DbC.Util;
import com.example.JobApp.Repository.JobsRepository;
import org.springframework.stereotype.Service;

@Service
public class Userservice {
 JobsRepository jobsRepository;

    public  Jobsss addJob(Jobsss job) {


        return job;
    }

    public Jobsss getJobById(int id)  {

        if(jobsRepository.findById(id).isPresent()) {
            return jobsRepository.findById(id).get();
        }
        else {

            throw new PortNotFoundException("The Id is not found "+id);
        }

    }
}
