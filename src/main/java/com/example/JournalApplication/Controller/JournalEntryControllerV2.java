package com.example.JournalApplication.Controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
  import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.example.JournalApplication.Entity.JournalV2Entry;
import com.example.JournalApplication.Service.JournalEntryV2Service;

@RestController
@RequestMapping("/api/journalv2")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryV2Service journalEntryV2Service;

    @GetMapping("/all-entries")
    public ResponseEntity<?> getAllEntries() {
        try {
            return ResponseEntity.ok(journalEntryV2Service.getAllEntries());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("error", e.getMessage()));
        }
    }

    @GetMapping("/entry/{id}")
    public ResponseEntity<?> getEntryById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(journalEntryV2Service.getEntryById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("error", e.getMessage()));
        }
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEntry(@RequestBody JournalV2Entry entry) {
        try {
            journalEntryV2Service.addEntry(entry);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", e.getMessage()));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEntry(@PathVariable String id) {
        try {
            journalEntryV2Service.deleteEntry(id);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", e.getMessage()));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEntry(@PathVariable String id, @RequestBody JournalV2Entry entry) {
        try {
            journalEntryV2Service.updateEntry(id, entry);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", e.getMessage()));
        }
    }

}
