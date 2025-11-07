package org.spring.reservation.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.codec.ErrorDecoder;
import org.spring.reservation.dto.ErrorDetailDto;
import org.spring.reservation.exc.CommonException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfiguration {
    @Bean
    public ErrorDecoder errorDecoder(){
        return (method,response)->{

            try(var is = response.body().asInputStream()){

                ObjectMapper mapper=new ObjectMapper();

                var detailDto=mapper.readValue(is.readAllBytes(), ErrorDetailDto.class);

                return  new CommonException(detailDto);

            } catch ( Exception e ){

            }

            return new CommonException(new ErrorDetailDto(808000,"unknown error"));
        };
    }
}
