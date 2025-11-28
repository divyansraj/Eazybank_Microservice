package com.eazybytes.message.functions;

import com.eazybytes.message.dto.AccountMsgDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class MessageFunctions {
    private static final Logger logger= LoggerFactory.getLogger(MessageFunctions.class);

    @Bean
    public Function<AccountMsgDto,AccountMsgDto> email(){
        return AccountMsgDto -> {
            logger.info("Email function invoked for account number: {}", AccountMsgDto.accountNumber());
            // Simulate email sending logic here
            logger.info("Sending email to: {}", AccountMsgDto.email());
            return AccountMsgDto;
        };
    }
    @Bean
    public Function<AccountMsgDto, Long> sms(){
        return AccountMsgDto -> {
            logger.info("SMS function invoked for account number: {}", AccountMsgDto.accountNumber());
            // Simulate SMS sending logic here
            logger.info("Sending SMS to mobile number: {}", AccountMsgDto.mobileNumber());
            return AccountMsgDto.accountNumber();
        };
    }

}
