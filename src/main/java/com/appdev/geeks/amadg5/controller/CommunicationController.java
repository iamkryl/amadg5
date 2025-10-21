package com.appdev.geeks.amadg5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.appdev.geeks.amadg5.entity.CommunicationEntity;
import com.appdev.geeks.amadg5.service.CommunicationService;
import java.util.List;

@RestController
@RequestMapping("/communication")
public class CommunicationController {

    @Autowired
    CommunicationService cserv;

    @GetMapping("/print")
    public String print(){
        return "Hello!";
    }

    //POST
    @PostMapping("/postCommunication")
    public CommunicationEntity postCommunication(@RequestBody CommunicationEntity communication){
        return cserv.postCommunication(communication);
    }

    //READ
    @GetMapping("/getAllCommunication")
    public List<CommunicationEntity> getAllCommunications(){
        return cserv.getAllCommunications();
    }

    //UPDATE
    @PutMapping("/updateCommunication")
    public CommunicationEntity updateCommunication(@RequestParam int communication_id, @RequestBody CommunicationEntity newCommuninicationDetails){
        return cserv.updateCommunication(communication_id, newCommuninicationDetails);
    }

    //DELETE
    @DeleteMapping("/deleteCommunication/{communication_id}")
    public String deleteCommunication(@PathVariable int communication_id){
        return cserv.deleteCommunication(communication_id);
    }
}
