package com.mollel.ardhi.controller;

import com.mollel.ardhi.model.Land;
import com.mollel.ardhi.model.User;
import com.mollel.ardhi.service.RegisterPlot;
import com.mollel.ardhi.service.serviceImpl.RegisterPlotImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/land")
public class LandController {

    @Autowired
    private RegisterPlotImpl registerPlotImpl;
    private Land land;
    private User user;

    @PutMapping("/register")
    public String register(@RequestBody RegisterPlot request) {

            String response = request.registerPlot(
                    land.getId();
                    user.getId();
            );

            return ResponseEntity.ok(response);
    }

}

