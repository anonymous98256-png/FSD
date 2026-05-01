package com.example;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Arrays;

@Controller
public class PatientController {

    @RequestMapping("/appointment")
    public ModelAndView appointment(Model model){

        Patient patient = new Patient();
        patient.setPatientAddress(new PatientAddress());

        model.addAttribute("countryList",
                Arrays.asList("India","USA","Canada","UK"));

        model.addAttribute("allergyList",
                Arrays.asList("Peanuts","Dust","Smoke"));

        return new ModelAndView("appointment","patient",patient);
    }

    @RequestMapping("/addappointment")
    public ModelAndView addAppointment(@Valid @ModelAttribute Patient patient,
                                       BindingResult bindingResult,
                                       Model model){

        if(bindingResult.hasErrors()){

            model.addAttribute("countryList",
                    Arrays.asList("India","USA","Canada","UK"));

            model.addAttribute("allergyList",
                    Arrays.asList("Peanuts","Dust","Smoke"));

            return new ModelAndView("appointment","patient",patient);
        }

        ModelAndView modelAndView=new ModelAndView("addappointment");
        modelAndView.addObject("message","We have successfully registered your details");

        return modelAndView;
    }

    @ModelAttribute
    public void addingCommonObjects(Model model){
        model.addAttribute("mainHeader","Welcome to the best Clinic");
    }

}