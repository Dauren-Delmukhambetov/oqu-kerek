package com.dauren.oqukerek;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;

@SpringBootApplication
@Theme("oqu-kerek")
public class OquKerekApplication implements AppShellConfigurator {

	public static void main(String[] args) {
		SpringApplication.run(OquKerekApplication.class, args);
	}

}
