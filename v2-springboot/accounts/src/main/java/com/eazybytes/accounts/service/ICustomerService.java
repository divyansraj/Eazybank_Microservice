package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDetailsDto;
import jakarta.validation.constraints.Pattern;

public interface ICustomerService {
    CustomerDetailsDto getCustomerDetails(String mobileNumber, String correlationId);
}
