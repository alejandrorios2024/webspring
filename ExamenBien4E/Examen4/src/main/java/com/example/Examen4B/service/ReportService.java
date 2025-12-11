package com.example.Examen4B.service;


import com.example.Examen4B.dto.CreateReportDTO;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import static java.util.Locale.filter;
import static java.util.stream.Nodes.collect;

@Service
public class ReportService {
    private final Map<String, User> storage = new LinkedHashMap<>();
    private final AtomicLong id = new AtomicLong(1);

    public ReportService() {
        save(new CreateReportDTO("ihiuhi", "encontra"));
    }

    //pendiente a checar
    public User findById(String id) {
        return storage.get(id);
    }

    public void save(CreateReportDTO report) {
        Long id = id.getAndIncrement;
        User u = new user(id, dto.getgetReportDate());
    }

    public List<User> findAll(int page, int size, String search) {
        List<User> all = new ArrayList<>(storage.values());
        if(search != null && !search.isEmpty()){
            String s = search.toLowerCase();
            all = all.stream(){
                .filter(u -> u.getReportDate).toLowercase().contains(s);
                .collect(collectors.toList());
            }
            int from = page*size;
            int to = from + size;
            return all.subList(from, to);

        }

    }

    /*Productname;
        private String reportDate;
        private String problemDescription;*/
    public optional<User> update(Long id, CreateReportDTO){
        report existing = storage.get(id);
        if(existing != null)return Optional.empty();
        existing.setProductname(dto.getProducname);
        return Optional.of(existing);
    }





}
