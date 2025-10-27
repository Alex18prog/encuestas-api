package com.example.encuestas.controller;

import com.example.encuestas.model.Option;
import com.example.encuestas.model.Poll;
import com.example.encuestas.repository.OptionRepository;
import com.example.encuestas.repository.PollRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/polls")
public class PollController {

    @Autowired
    private PollRepository pollRepository;

    @Autowired
    private OptionRepository optionRepository;

    // 1️⃣ Listar todas las encuestas con sus opciones
    @GetMapping
    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    // 2️⃣ Votar por una opción
    @PostMapping("/vote/{optionId}")
    public String vote(@PathVariable Long optionId) {
        Optional<Option> opt = optionRepository.findById(optionId);
        if (opt.isPresent()) {
            Option option = opt.get();
            option.setVotes(option.getVotes() + 1);
            optionRepository.save(option);
            return "Voto registrado correctamente.";
        } else {
            return "Opción no encontrada.";
        }
    }
}
