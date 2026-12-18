package org.example.service;

import org.example.dto.EligibilityRequest;
import org.example.dto.EligibilityResponse;
import org.example.enums.Audience;
import org.springframework.stereotype.Service;

@Service
public class EligibilityService {
    public Audience categoryFor(int age){

        return age<15?Audience.Kids:Audience.Adults;
    }
    public boolean canBuyAlcohol(int age){

        return age >=18;
    }
    public EligibilityResponse check(EligibilityRequest request){
        Audience category = categoryFor(request.getAge());
        String message = "Hello" + request.getName()+",you qualify for"
                +(category==Audience.Kids?"a kids":"an adults")+"ticket";
        return new EligibilityResponse(category.name(), canBuyAlcohol(request.getAge()),message);
    }
}
