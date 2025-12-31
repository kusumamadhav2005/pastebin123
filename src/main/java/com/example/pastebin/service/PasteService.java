package com.example.pastebin.service;

import com.example.pastebin.exception.PasteNotFoundException;
import com.example.pastebin.model.paste;
import jakarta.servlet.http.HttpServletRequest;
import org.bson.Document;
import org.springframework.data.mongodb.MongoExpression;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Arrays;

@Service
public class PasteService {

    private final MongoTemplate mongoTemplate;
    private final TimeService timeService;

    public PasteService(MongoTemplate mongoTemplate, TimeService timeService) {
        this.mongoTemplate = mongoTemplate;
        this.timeService = timeService;
    }

    public paste getValidPaste(String id, HttpServletRequest request) {

        Instant now = timeService.now(request);

        Query query = new Query();

        // Match ID
        query.addCriteria(Criteria.where("_id").is(id));

        // Expiry condition (SAFE)
        Criteria expiryCriteria = new Criteria().orOperator(
                Criteria.where("expiresAt").exists(false),
                Criteria.where("expiresAt").is(null),
                Criteria.where("expiresAt").gt(now)
        );

        // Views condition (SAFE)
        Criteria viewsCriteria = new Criteria().orOperator(
                Criteria.where("maxViews").is(null),
                Criteria.where("$expr").is(
                        new org.bson.Document("$lt",
                                java.util.List.of("$viewsUsed", "$maxViews")
                        )
                )
        );

        query.addCriteria(new Criteria().andOperator(expiryCriteria, viewsCriteria));

        Update update = new Update().inc("viewsUsed", 1);

        paste paste = mongoTemplate.findAndModify(
                query,
                update,
                FindAndModifyOptions.options().returnNew(true),
                paste.class
        );

        if (paste == null) {
            throw new PasteNotFoundException();
        }

        return paste;
    }

}