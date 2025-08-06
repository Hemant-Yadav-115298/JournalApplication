package com.example.JournalApplication.Controller;

import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JournalApplication.Entity.JournalEntry;

@RestController
@RequestMapping("/api/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping("/all-entries")
    public List<JournalEntry> getAllEntries() {
        return new ArrayList<>(journalEntries.values());
    }

    @GetMapping("/entry/{id}")
    public JournalEntry getEntryById(@PathVariable Long id) {
        return journalEntries.get(id);
    }

    @PostMapping("/add")
    public void addEntry(@RequestBody JournalEntry entry) {
        journalEntries.put(entry.getId(), entry);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntry(@PathVariable Long id) {
        journalEntries.remove(id);
    }

    @PutMapping("/update/{id}")
    public void updateEntry(@PathVariable Long id, @RequestBody JournalEntry entry) {
        journalEntries.put(id, entry);
    }

}
