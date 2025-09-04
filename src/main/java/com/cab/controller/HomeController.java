package com.cab.controller;




import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.cab.Response.MessageResponse;


@RestController
@RequestMapping("/api")
public class HomeController {

	@GetMapping("/Start")
    public ResponseEntity<MessageResponse> homeControler() {
        MessageResponse mesg = new MessageResponse("Welcome to the Ola backend System");
        return new ResponseEntity<>(mesg, HttpStatus.OK);
    }
}

