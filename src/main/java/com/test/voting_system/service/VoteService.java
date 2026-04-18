package com.test.voting_system.service;

import org.springframework.stereotype.Service;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

@Service
public class VoteService {

    private static final String FILE_PATH = "data/votes.txt";

    public void saveVote(String actor) throws IOException {
        try (FileWriter fw = new FileWriter(FILE_PATH, true)) {
            fw.write(actor + "\n");
        }
    }

    public Map<String, Integer> getResults() throws IOException {
        Map<String, Integer> results = new HashMap<>();

        File file = new File(FILE_PATH);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    results.put(line, results.getOrDefault(line, 0) + 1);
                }
            }
        }

        return results;
    }
}