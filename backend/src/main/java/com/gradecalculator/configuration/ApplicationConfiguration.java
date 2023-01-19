package com.gradecalculator.configuration;

import com.gradecalculator.application.service.GradeService;
import com.gradecalculator.domain.port.in.GradeUseCase;
import com.gradecalculator.domain.port.out.GradeRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Application Configuration
 * Configura la inyección de dependencias
 * Une los adaptadores con los puertos
 */
@Configuration
public class ApplicationConfiguration {
    
    @Bean
    public GradeUseCase gradeUseCase(GradeRepository gradeRepository) {
        return new GradeService(gradeRepository);
    }
}
