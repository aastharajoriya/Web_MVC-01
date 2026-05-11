package com.aastha.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Date;

@Controller
public class WelcomeController {
    public WelcomeController(){
        System.out.println("Welcome Controller : constructor");
    }
    @GetMapping("/welcome")
    public ModelAndView getWelcome() {
        System.out.println("getwelcomeMsg()- method executed");
        ModelAndView mav = new ModelAndView();
        mav.addObject("msg1", "Welcome ...");
        mav.addObject("msg2","aastha here...");
        mav.setViewName("index");

        return mav;
    }
    @GetMapping("/date")
    public ModelAndView getDate(){
        ModelAndView mav=new ModelAndView();
        mav.addObject("date",new Date());
        mav.setViewName("index");
        return mav;
    }

}
