package com.mollel.ardhi.service.serviceImpl;

import com.mollel.ardhi.model.Land;
import com.mollel.ardhi.model.User;
import com.mollel.ardhi.repository.LandRepository;
import com.mollel.ardhi.service.RegisterPlot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegisterPlotImpl implements RegisterPlot {

    @Autowired
    private LandRepository landRepository;
    private Land land;
    private User user;

    @Override
    public String registerPlot() {
        // Check if land is registered

        //check if user exists

        //if land is registered no registering is allowed

        //if not register
        if (user.getId() == null) {
            System.out.println("User  does not exist");
        } else if(user.getId() != null){
            if(land.isRegistered() == false){
                System.out.println("Land is already registered");
            }else {
                landRepository.save(land);


            }
        }

        return "Land registered successfully";
    }
}
