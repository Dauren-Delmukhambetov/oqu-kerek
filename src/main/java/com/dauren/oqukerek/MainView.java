package com.dauren.oqukerek;

import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Oqu Kerek")
public class MainView extends VerticalLayout {

    public MainView() {
        addClassName("main-view");
        setSizeFull();
        setAlignItems(FlexComponent.Alignment.CENTER);
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);

        H2 greeting = new H2("What are we reading today?");
        greeting.addClassName("greeting");

        Paragraph subtitle = new Paragraph("Paste a link to a book's page and we'll turn its images into a downloadable PDF.");
        subtitle.addClassName("subtitle");

        TextField urlField = new TextField();
        urlField.setPlaceholder("Paste a book URL...");
        urlField.setWidthFull();
        urlField.setClearButtonVisible(true);

        Button submit = new Button(VaadinIcon.ARROW_RIGHT.create());
        submit.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ICON);
        submit.addClickListener(e -> convert(urlField));
        submit.addClickShortcut(Key.ENTER);

        urlField.setSuffixComponent(submit);

        Div inputWrapper = new Div(urlField);
        inputWrapper.addClassName("input-wrapper");

        Div content = new Div(greeting, subtitle, inputWrapper);
        content.addClassName("greeting-wrapper");

        add(content);
    }

    private void convert(TextField urlField) {
        String url = urlField.getValue();
        if (url == null || url.isBlank()) {
            Notification.show("Please paste a book URL first.");
            return;
        }
        Notification.show("Converting: " + url);
    }

}
