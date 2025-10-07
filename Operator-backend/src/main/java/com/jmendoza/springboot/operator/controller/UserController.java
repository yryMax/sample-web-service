package com.jmendoza.springboot.operator.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
@RequestMapping("/")
public class UserController {
    @RequestMapping(value = "user", method = RequestMethod.GET)
    public ModelAndView user() {
        return new ModelAndView("redirect:http://localhost:8080/user");
    }

    @RequestMapping(value = "qrcode", method = RequestMethod.GET)
    public ModelAndView qrcode() {
        return new ModelAndView("qrcode");
    }

    @RequestMapping(value = "qrcodevalidate", method = RequestMethod.GET)
    public ModelAndView qrcodevalidate() {
        return new ModelAndView("qrcodevalidate");
    }
}
