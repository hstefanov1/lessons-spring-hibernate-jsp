package com.findmore.car.dealership.config;

import java.nio.charset.StandardCharsets;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

/**
 * This configuration is responsible for all required beans to right working of
 * this application.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Configuration
public class AppConfig {

	/**
	 * This bean is required to allow spring to get text messages from file
	 * messages.properties
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	@Bean
	public ReloadableResourceBundleMessageSource messageSource() {
		ReloadableResourceBundleMessageSource ms = new ReloadableResourceBundleMessageSource();
		ms.setBasename("/WEB-INF/messages");
		ms.setDefaultEncoding(StandardCharsets.UTF_8.name());
		return ms;
	}
}
