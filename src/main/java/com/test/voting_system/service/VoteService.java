package com.test.voting_system.service;

import org.springframework.stereotype.Service;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

@Service
public class VoteService {

    private final String FILE_PATH = "data/votes.txt";

    public void saveVote(String actor) throws IOException {
        FileWriter fw = new FileWriter(FILE_PATH, true);
        fw.write(actor + "\n");
        fw.close();
    }

    public Map<String, Integer> getResults() throws IOException {
        Map<String, Integer> map = new HashMap<>();

        File file = new File(FILE_PATH);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }

        BufferedReader br = new BufferedReader(new FileReader(FILE_PATH));
        String line;

        while ((line = br.readLine()) != null) {
            map.put(line, map.getOrDefault(line, 0) + 1);
        }

        br.close();
        return map;
    }
}