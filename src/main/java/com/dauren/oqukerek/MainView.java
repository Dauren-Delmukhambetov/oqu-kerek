package com.dauren.oqukerek;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route("")
public class MainView extends VerticalLayout {

	public MainView() {
		add(new H1("Oqu Kerek"));
		add(new Paragraph("Turn a web page's images into a downloadable PDF."));
	}

}
