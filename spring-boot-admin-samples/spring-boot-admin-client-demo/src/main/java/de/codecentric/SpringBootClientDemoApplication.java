package de.codecentric;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.audit.AuditEventRepository;
import org.springframework.boot.actuate.audit.InMemoryAuditEventRepository;
import org.springframework.boot.actuate.trace.http.HttpTraceRepository;
import org.springframework.boot.actuate.trace.http.InMemoryHttpTraceRepository;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;



@Configuration(proxyBeanMethods = false)
@EnableAutoConfiguration
@Lazy(false)
@Import({ SecurityPermitAllConfig.class})
@EnableCaching
public class SpringBootClientDemoApplication {

	private static final Logger log = LoggerFactory.getLogger(SpringBootClientDemoApplication.class);

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(SpringBootClientDemoApplication.class);
		app.setApplicationStartup(new BufferingApplicationStartup(1500));
		app.run(args);
	}


	@Bean
	public CustomEndpoint customEndpoint() {
		return new CustomEndpoint();
	}


	@Bean
	public HttpTraceRepository httpTraceRepository() {
		return new InMemoryHttpTraceRepository();
	}

	@Bean
	public AuditEventRepository auditEventRepository() {
		return new InMemoryAuditEventRepository();
	}


}
