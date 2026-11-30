package com.example.accessing_data_jpa2.mapper;

import com.example.accessing_data_jpa2.dto.CustomerDto;
import com.example.accessing_data_jpa2.model.Customer;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDto(Customer customer);
    List<CustomerDto> toDto(List<Customer> customers);
    Customer toEntity(CustomerDto customerDto);
}
