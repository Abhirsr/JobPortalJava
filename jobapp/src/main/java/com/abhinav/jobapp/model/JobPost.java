package com.abhinav.jobapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class JobPost {

    private int postId;
    private String PostProfile;
    private String PostDesc;
    private int reqExperience;
    private List<String> postTechStack;


}
