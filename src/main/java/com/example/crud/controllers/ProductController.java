package com.example.crud.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/product") //informa qual endereço vai ser acessado
public class ProductController {

    @GetMapping //responsável peslas requisições do product
    public ResponseEntity getAllProducts(){
        return ResponseEntity.ok("deu ok");

    }
}
