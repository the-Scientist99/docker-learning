package com.example.notes;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/notes")
public class NoteController {
    private final NoteRepository repo;

    // minor changes

    NoteController(NoteRepository repo) { this.repo = repo; }

    @GetMapping
    List<Note> all() { return repo.findAll(); }

    @GetMapping("/test")
    String test() { return "test"; }

    @GetMapping("/{id}")
    Note one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    Note create(@RequestBody Note note) { return repo.save(note); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable Long id) { repo.deleteById(id); }
}
