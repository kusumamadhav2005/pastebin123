package com.example.pastebin.repository;

import com.example.pastebin.model.paste;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface pasterepository extends MongoRepository<paste, String> {
}
