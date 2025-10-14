package com.EmployeeManagment.Source.Core.Implementation;


import com.EmployeeManagment.Source.Models.Employee;
import com.EmployeeManagment.Source.Exceptions.EmployeeNotFoundException;
import com.EmployeeManagment.Source.Models.Notification;
import com.EmployeeManagment.Source.Repositories.NotificationRepository;
import com.EmployeeManagment.Source.Models.PayStub;
import com.EmployeeManagment.Source.Dtos.Requests.PayStubRequest;
import com.EmployeeManagment.Source.Exceptions.PayStubNotFoundException;
import com.EmployeeManagment.Source.Repositories.PayStubRepository;
import com.EmployeeManagment.Source.Repositories.EmployeeRepository;
import com.EmployeeManagment.Source.Exceptions.PositionNotFoundException;
import com.EmployeeManagment.Source.Repositories.TaskInsertedRepository;
import com.EmployeeManagment.Source.Models.TaskScheduled;
import com.EmployeeManagment.Source.Repositories.TaskScheduledRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PayStubService {

    @Autowired
    private PayStubRepository payStubRepository ;
    @Autowired
    private TaskScheduledRepository taskScheduledRepository ;
    @Autowired
    private EmployeeRepository  employeeRepository ;

    @Autowired
    private TaskInsertedRepository taskInsertedRepository ;


    @Autowired
    private NotificationRepository notificationRepository ;

    ///  function to create  a PayStub
    public PayStub create(PayStubRequest payStubRequest){
        ////  fetch the  employee
        Employee e = employeeRepository.findById(payStubRequest.getEmployee())
                .orElseThrow(()-> new EmployeeNotFoundException("this employee not exist !!!"));
        return payStubRepository.save(new PayStub(
                payStubRequest.getPaymentDate() ,
                 300 ,
                e,
                 3000,
                 0
                )
        );
    }

    public PayStub edit(Long id ,PayStubRequest payStubRequest){

        var payStub = this.payStubRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("payStub not found"));
        Employee e = employeeRepository.findById(payStubRequest.getEmployee())
                .orElseThrow(()-> new EmployeeNotFoundException("this employee not exist !!!"));

        ////make updating
        payStub.setAmount(payStubRequest.getAmount());
        payStub.setNbrTasks(payStubRequest.getNbrTasks());
        payStub.setBonus( payStubRequest.getBonus());
        payStub.setPaymentDate(payStubRequest.getPaymentDate());
        return payStubRepository.save( payStub);


    }
    /////find all payStub
    public List<PayStub> all(){
        return  payStubRepository.findAll() ;
    }


    ////get one payStub

    public PayStub get(Long id){
         return payStubRepository.findById(id)
                .orElseThrow(()-> new EmployeeNotFoundException("this pay_stub not exist !!!"));
    }





    ///// function to make a total amount
    public Integer FindAmount(List<Long> longList   ){

        int amount = 30000 ;
        /// process to find the total amount
        for ( int i = 0 ; i < longList.size() ; i++) {
            amount +=   taskInsertedRepository.getGainForOne(longList.get(i));
            System.out.print("id - > " + i+" ");
            System.out.print("gain - >" + longList.get(i)+" ");
            System.out.print("montant -> "+amount);

        }
        System.out.print("montant -> "+amount);
        return   amount ;

    }
    public Integer FindAmountForEdit(List<TaskScheduled> List   ){

        int amount = 30000 ;
        for (TaskScheduled s:List) {
                amount += s.getTaskInserted().getGain_task_post();
        }
        return   amount ;

    }
    public boolean delete(Long id){
        if(payStubRepository.existsById(id)){

                payStubRepository.deleteById(id);
                return true ;
        }
        else throw  new PositionNotFoundException(" this pay_stub  does not exist is maybe already  deleted !!");
    }

    public List<PayStub> search(String keyword){
        return this.payStubRepository.searchByEmployee(keyword);
    }
    public Optional<PayStub> searchById(Long id){
        return this.payStubRepository.searchByEmployeeId(id);
    }
    public PayStub getPayStubForOneEmployee(String email){
        return this.payStubRepository.getForOne(email)
                .orElseThrow(()-> new PayStubNotFoundException("pay_stub not found"));
    }

    public PayStub refresh(Long id ,PayStubRequest payStubRequest){

        Employee e = employeeRepository.findById(payStubRequest.getEmployee())
                .orElseThrow(()-> new EmployeeNotFoundException("this employee not exist !!!"));

        this.notificationRepository.save(
                new Notification(
                        " Votre payement est près a etre effectué ..... Veuillez imprimé votre bulletin!!!" ,
                        e ,
                        payStubRequest.getDateUpdate(),
                        "virement"
                )
        );
        return payStubRepository.save(new PayStub(
                    id ,
                    30000,
                    0,
                     5000,
                    payStubRequest.getPaymentDate() ,
                    e
                )

        );
    }


}



