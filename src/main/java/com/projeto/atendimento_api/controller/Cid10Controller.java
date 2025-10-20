package com.projeto.atendimento_api.controller;

import com.projeto.atendimento_api.model.Cid10;
import com.projeto.atendimento_api.repository.Cid10Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cid10")
public class Cid10Controller {

    @Autowired
    private Cid10Repository cid10Repository;

    @GetMapping
    public List<Cid10> getAllCid10() {
        return cid10Repository.findAll();
    }

    @GetMapping("/{id}")
    public Cid10 getCid10ById(@PathVariable Long id) {
        return cid10Repository.findById(id).orElse(null);
    }

}
