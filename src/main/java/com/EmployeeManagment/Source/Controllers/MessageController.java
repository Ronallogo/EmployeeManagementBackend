package com.EmployeeManagment.Source.Controllers;




import com.EmployeeManagment.Source.Core.Implementation.MessageService;
import com.EmployeeManagment.Source.outilSSE.SseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/auth/employee_manager/message")
@CrossOrigin("*")
public class MessageController {
    @Autowired
    private MessageService messageService ;
    @Autowired
    private SseService sseService ;







    @PostMapping( value = "/send" ,
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> sendMessage(
            @RequestPart("message") MessageDTO ms,
            @RequestPart(value="file" , required = false) MultipartFile file) throws IOException, InterruptedException {

        messageService.sendMessage(ms , file);



        return  new ResponseEntity<>(HttpStatus.OK) ;
    }




    @GetMapping("/all/{email}")
    public List<MessageDTO1> getMessages(@PathVariable String email) throws InterruptedException {
        return this.messageService.getMessages(email);
    }

    @GetMapping("/checkMessage/{email}")
    public List<MessageDTO1> refreshMessages(@PathVariable String email) throws InterruptedException {
        return this.messageService.refreshMessages(email);
    }




    @DeleteMapping("/delete/{id_ms}/{email}")
    public boolean delete(@PathVariable Long id_ms ,@PathVariable String email){
        return this.messageService.delete(id_ms , email);
    }







}



