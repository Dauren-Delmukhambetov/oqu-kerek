package com.dauren.oqukerek;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.server.AppShellSettings;
import com.vaadin.flow.theme.Theme;
import com.vaadin.flow.theme.lumo.Lumo;

@SpringBootApplication
@Theme("oqu-kerek")
@StyleSheet(Lumo.UTILITY_STYLESHEET)
public class OquKerekApplication implements AppShellConfigurator {

	public static void main(String[] args) {
		SpringApplication.run(OquKerekApplication.class, args);
	}

	@Override
	public void configurePage(AppShellSettings settings) {
		settings.addFavIcon("icon", "icons/favicon.svg", "any");
	}

}
