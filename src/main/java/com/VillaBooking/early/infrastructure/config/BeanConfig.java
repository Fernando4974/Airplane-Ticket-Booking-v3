package com.VillaBooking.early.infrastructure.config;

import com.VillaBooking.early.application.portIn.bookingPortIn.CreateBookingPortIn;
import com.VillaBooking.early.application.portIn.bookingPortIn.FindBookingByUserIdPortIn;
import com.VillaBooking.early.application.portIn.flightPortIn.CreateFlightPortIn;
import com.VillaBooking.early.application.portIn.flightPortIn.FindAllFlightPortIn;
import com.VillaBooking.early.application.portIn.flightPortIn.FindFlightByFlightNumberPortIn;
import com.VillaBooking.early.application.portIn.userPortIn.CreateUserPortIn;
import com.VillaBooking.early.application.portIn.userPortIn.UserLoginPortIn;
import com.VillaBooking.early.application.services.bookingServicesImpl.CreateBookingServiceImplApp;
import com.VillaBooking.early.application.services.bookingServicesImpl.FindBookingByUserIdServiceImplApp;
import com.VillaBooking.early.application.services.flightServicesImpl.CreateFlightServiceImplApp;
import com.VillaBooking.early.application.services.flightServicesImpl.FindAllFlightServiceImplApp;
import com.VillaBooking.early.application.services.flightServicesImpl.FindFlightByFlightNumberServiceImplApp;
import com.VillaBooking.early.application.services.userServicesImpl.CreateUserServiceImplApp;
import com.VillaBooking.early.application.services.userServicesImpl.UserLoginServiceImplApp;
import com.VillaBooking.early.domain.portOut.*;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.format.DateTimeFormatter;

@Configuration
@Slf4j
public class BeanConfig {


    private static final String DATETIME_FORMAT = "dd/MM/yyyy HH:mm:ss";

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jsonCustomizer() {
        return builder -> {
            builder.simpleDateFormat(DATETIME_FORMAT);
            builder.serializers(new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(DATETIME_FORMAT)));
            builder.deserializers(new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern(DATETIME_FORMAT)));
        };
    }



//    @Bean
//    public CreateUserPortIn createUserPortIn(UserRepositoryPortOut userRepositoryPortOut, PasswordEncoderPortOut passwordEncoderPortOut){
//        return new CreateUserServiceImplApp(userRepositoryPortOut,passwordEncoderPortOut);
//    }
//    @Bean
//    public UserLoginPortIn userLoginPortIn(
//
//     UserRepositoryPortOut userRepositoryPortOut,
//     PasswordEncoderPortOut passwordEncoderPortOut,
//     TokenServicePortOut tokenServicePortOut
//
//    ){
//     return new UserLoginServiceImplApp(userRepositoryPortOut,passwordEncoderPortOut,tokenServicePortOut);
//    }
//    @Bean
//    public CreateFlightPortIn createFlightPortIn(FlightRepositoryPortOut flightRepositoryPortOut){
//        return new CreateFlightServiceImplApp(flightRepositoryPortOut);
//    }
//    @Bean
//    FindFlightByFlightNumberPortIn findFlightByFlightNumberPortIn(FlightRepositoryPortOut flightRepositoryPortOut) {
//        return new FindFlightByFlightNumberServiceImplApp(flightRepositoryPortOut);
//    }
    @Profile("dev")
    @Bean
    FindAllFlightPortIn findAllFlightPortInDev(FlightRepositoryPortOut flightRepositoryPortOut){
        log.info(" Cargando Adaptador de Vuelos para DESARROLLO");
        return new FindAllFlightServiceImplApp(flightRepositoryPortOut);
    }

    @Profile("prod")
    @Bean
    FindAllFlightPortIn findAllFlightPortInProd(FlightRepositoryPortOut flightRepositoryPortOut){
        return new FindAllFlightServiceImplApp(flightRepositoryPortOut);
    }
    @Bean
    @Profile("dev")
    CreateBookingPortIn createBookingPortInDev(
            BookingRepositoryPortOut bookingRepositoryPortOut,
            FlightRepositoryPortOut flightRepositoryPortOut,
            UserRepositoryPortOut userRepositoryPortOut){
        return new CreateBookingServiceImplApp(bookingRepositoryPortOut,flightRepositoryPortOut,userRepositoryPortOut);
    }
    @Bean
    @Profile("prod")
    CreateBookingPortIn createBookingPortInProd(
            BookingRepositoryPortOut bookingRepositoryPortOut,
            FlightRepositoryPortOut flightRepositoryPortOut,
            UserRepositoryPortOut userRepositoryPortOut){
        return new CreateBookingServiceImplApp(bookingRepositoryPortOut,flightRepositoryPortOut,userRepositoryPortOut);
    }
//    @Bean
//    FindBookingByUserIdPortIn findBookingByUserIdPortIn(BookingRepositoryPortOut bookingRepositoryPortOut){
//        return new FindBookingByUserIdServiceImplApp(bookingRepositoryPortOut);
//    }

}
