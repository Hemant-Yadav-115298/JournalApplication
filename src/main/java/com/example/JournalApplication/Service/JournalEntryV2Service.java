package com.example.JournalApplication.Service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.JournalApplication.Entity.JournalV2Entry;
import com.example.JournalApplication.Repository.JournalEntryV2Repository;

@Service
public class JournalEntryV2Service {
    @Autowired
    private JournalEntryV2Repository journalEntryV2Repository;

    // Add entry
    public void addEntry(JournalV2Entry entry) {
        if (entry == null) {
            throw new IllegalArgumentException("Entry cannot be null.");
        }
        journalEntryV2Repository.save(entry);
    }

    // Get all entries
    public List<JournalV2Entry> getAllEntries() {
        if (journalEntryV2Repository.count() == 0) {
            throw new NoSuchElementException("No journal entries found.");
        }
        return journalEntryV2Repository.findAll();
    }

    // Get entry by ID
    public JournalV2Entry getEntryById(String id) {
        if (id == null || !journalEntryV2Repository.existsById(id)) {
            throw new IllegalArgumentException("Entry with ID " + id + " does not exist.");
        }
        return journalEntryV2Repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Entry with ID " + id + " not found."));
    }

    // Delete entry
    public void deleteEntry(String id) {
        if (id == null || !journalEntryV2Repository.existsById(id)) {
            throw new IllegalArgumentException("Entry with ID " + id + " does not exist.");
        }
        journalEntryV2Repository.deleteById(id);
        if (!journalEntryV2Repository.existsById(id)) {
            throw new IllegalStateException("Failed to delete entry with ID " + id);
        }
    }

    // Update entry
    public void updateEntry(String id, JournalV2Entry entry) {
        if (id == null || !journalEntryV2Repository.existsById(id)) {
            throw new IllegalArgumentException("Entry with ID " + id + " does not exist.");
        }
        entry.setId(id);
        journalEntryV2Repository.save(entry);
        if (!journalEntryV2Repository.existsById(id)) {
            throw new IllegalStateException("Failed to update entry with ID " + id);
        }
    }
}
