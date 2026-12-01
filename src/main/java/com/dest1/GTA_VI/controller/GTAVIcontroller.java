package com.dest1.GTA_VI.controller;


import com.dest1.GTA_VI.entities.GTAVI;
import com.dest1.GTA_VI.repositories.GTAIRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("gta")
public class GTAVIcontroller {
    @Autowired
    GTAIRepository repository;

    @GetMapping
    public List<Gtavi> mostrar(){
        return repository.findAll();
    }

    @PostMapping
    public GTAVI cria(@RequestBody GTAVI gTA){
        return repository.save(gta);
    }

    @DeleteMapping("/id{id}")
    public string deletar(@PathVariable int id){
        repository.deleteAllById(id);
        return "deletado com sucesso!";
    }
}
