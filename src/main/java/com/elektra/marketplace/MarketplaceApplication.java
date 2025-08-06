package com.elektra.marketplace;

import java.util.TimeZone;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import com.elektra.marketplace.infrastructure.config.ApplicationConfig;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@ComponentScan("com.elektra")
@Slf4j
public class MarketplaceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MarketplaceApplication.class, args);
	}

	@Bean
	public CommandLineRunner init(ApplicationConfig appConfig){
		return args -> {
			String application =  "****************** Configurando " +
                    appConfig.getMicroserviceName() +
                    " " +
                    appConfig.getVersion() +
                    " ******************";
			log.info(application);
			log.info("Timezone default: {}", TimeZone.getDefault().getID());
            Runtime runtime = Runtime.getRuntime();
            log.info("{}", runtime);
            log.info("Max Heap Size = maxMemory() = {}mb", bytesToMegabytes(runtime.maxMemory()));
            log.info("Current Heap Size = totalMemory() = {}mb", bytesToMegabytes(runtime.totalMemory()));
            log.info("Currently Used Heap = {}mb", bytesToMegabytes(runtime.totalMemory() - runtime.freeMemory()));
            log.info("Currently Totally Available Heap Space = {}mb",
                    bytesToMegabytes((runtime.maxMemory() - runtime.totalMemory()) + runtime.freeMemory()));
		};
	}

	private static long bytesToMegabytes(long bytes) {
        return bytes / 1_000_000;
    }


}
