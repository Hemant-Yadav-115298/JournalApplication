package com.example.JournalApplication.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.JournalApplication.Entity.JournalV2Entry;

public interface JournalEntryV2Repository extends MongoRepository<JournalV2Entry, String> {
    // This interface will automatically provide CRUD operations for JournalV2Entry
    // No additional methods are needed for basic functionality

}
