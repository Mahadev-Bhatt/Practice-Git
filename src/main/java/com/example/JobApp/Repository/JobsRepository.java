package com.example.JobApp.Repository;

import com.example.JobApp.controller.Jobsss;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface JobsRepository  extends JpaRepository<Jobsss, Integer> {

public int  getJobById(int id);
}
