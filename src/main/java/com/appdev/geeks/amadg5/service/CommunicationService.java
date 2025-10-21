package com.appdev.geeks.amadg5.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.appdev.geeks.amadg5.repository.CommunicationRepository;
import com.appdev.geeks.amadg5.entity.CommunicationEntity;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CommunicationService {

    @Autowired
    CommunicationRepository crepo;

    public CommunicationService(){
        super();
    }

    //POST
    public CommunicationEntity postCommunication(CommunicationEntity communication){
        return crepo.save(communication);
    }

    //READ
    public List<CommunicationEntity> getAllCommunications(){
        return crepo.findAll();
    }

    //UPDATE
    @SuppressWarnings("finally")
    public CommunicationEntity updateCommunication(int communication_id, CommunicationEntity newCommuninicationDetails){
        CommunicationEntity communication = new CommunicationEntity();
        try{
            //search communication by id
            communication = crepo.findById(communication_id).get();

            //update records
            communication.setType(newCommuninicationDetails.getType());
            communication.setTitle(newCommuninicationDetails.getTitle());
            communication.setContent(newCommuninicationDetails.getContent());
            communication.setEventDate(newCommuninicationDetails.getEventDate());
            communication.setTargetSection(newCommuninicationDetails.getTargetSection());
            communication.setPostedAt(newCommuninicationDetails.getPostedAt());
        }catch(NoSuchElementException ex){
            throw new NoSuchElementException("Communication with ID " + communication_id + " not found.");
        }finally{
            return crepo.save(communication);
        }
    }

    //DELETE
    public String deleteCommunication(int communication_id){
        String msg = "";
        if(crepo.findById(communication_id) != null){
            crepo.deleteById(communication_id);
            msg = "Communication with ID " + communication_id + " has been deleted.";
        }else{
            msg = "Communication with ID " + communication_id + " not found.";
        }        
        return msg;
    }
}
