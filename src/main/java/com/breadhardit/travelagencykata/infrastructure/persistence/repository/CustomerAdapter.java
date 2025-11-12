package com.breadhardit.travelagencykata.infrastructure.persistence.repository;

import com.breadhardit.travelagencykata.application.port.CustomersRepository;
import com.breadhardit.travelagencykata.domain.Customer;
import com.breadhardit.travelagencykata.infrastructure.persistence.entity.CustomerEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

import java.util.Optional;

//Usaremos el patron Adapter
@Repository
@Scope("singleton")
@RequiredArgsConstructor
public class CustomerAdapter implements CustomersRepository {
    private final CustomersJPARepository customersJPARepository;


    @Override
    public void saveCustomer(Customer customer) {
        CustomerEntity entity=fromCustomerToCustomerEntity(customer);
        customersJPARepository.save(entity);
    }

    @Override
    public Optional<Customer> getCustomerById(String id) {
        CustomerEntity entity= customersJPARepository.getByPassportId(id);
        Customer customer=fromCustomerEntityToCustomer(entity);
        return customer == null ? Optional.empty() : Optional.of(customer);
    }

    @Override
    public Optional<Customer> getCustomerByPassport(String id) {
        CustomerEntity entity= customersJPARepository.getByPassportNumber(id);
        Customer customer=fromCustomerEntityToCustomer(entity);
        return customer == null ? Optional.empty() : Optional.of(customer);
    }

    public Customer fromCustomerEntityToCustomer(CustomerEntity entity){
        Customer.CustomerBuilder customer= Customer.builder();
        customer.name(entity.getName()).id(entity.getId())
                .passportNumber(entity.getPassportNumber()).surnames(entity.getSurnames())
                .active(entity.getActive()).birthDate(entity.getBirthDate())
                .passportNumber(entity.getPassportNumber())
                .enrollmentDate(entity.getEnrollmentDate()).build();
        return customer.build();
    }

    public CustomerEntity fromCustomerToCustomerEntity(Customer customer){
        CustomerEntity.CustomerEntityBuilder customerEntity=CustomerEntity.builder();
        customerEntity.id(customer.getId()).name(customer.getName())
                .surnames(customer.getSurnames()).birthDate(customer.getBirthDate())
                .passportNumber(customer.getPassportNumber()).enrollmentDate(customer.getEnrollmentDate())
                .build();
        return customerEntity.build();
    }
}
