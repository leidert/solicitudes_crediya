package co.com.tanos.config;

import co.com.tanos.model.application.gateways.UserClientRepository;
import co.com.tanos.usecase.application.exceptions.ApplicationValidator;
import co.com.tanos.usecase.application.exceptions.ApplicationValidatorImpl;
import org.reactivecommons.utils.ObjectMapper;
import org.reactivecommons.utils.ObjectMapperImp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ObjectMapperConfig {

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapperImp();
    }
    @Bean
    public ApplicationValidator userValidator(UserClientRepository userClientRepository) {
        return new ApplicationValidatorImpl(userClientRepository);
    }

}
