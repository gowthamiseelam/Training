package com.demo.FinDemy.beans;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class Trainer {
    @Id //To add Primary Key
    private int tid;
    private String tname;
    private int experience;
    @OneToMany(mappedBy = "trainer") //One trainer can have many courses
    //@JsonBackReference -> To avoid infinite recursion during serialization
    @JsonIgnoreProperties("trainer") //To ignore the trainer property in Course during serialization
    private List<Course> clist;



}
