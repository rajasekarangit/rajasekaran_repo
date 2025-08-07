package com.example.application.views;

import com.example.application.service.DBService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class MainView extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = -587158106771239508L;

	public MainView() {

		DBService dbService = new DBService();

		H3 heading = new H3("Login Form");
		heading.setSizeUndefined();
		heading.setEnabled(true);

		TextField userName = new TextField("User Name");
		userName.setClassName("User Name");

		userName.setSizeUndefined();

		TextField password = new TextField("Password");
		password.setClassName("Password");
		password.setSizeUndefined();

		PasswordField passwordField = new PasswordField();
		passwordField.setLabel("Password");
		passwordField.setValue("Ex@mplePassw0rd");
		add(passwordField);

		Button btnSubmit = new Button("Submit");
		btnSubmit.setSizeUndefined();
		btnSubmit.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		btnSubmit.addClickListener(event -> {
			Notification notification = new Notification();
			notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
			try {
				var conn = dbService.getConnection();
				add(new Paragraph("Connected to DB successfully."));
				conn.close();
			} catch (Exception e) {
				add(new Paragraph("Database connection failed: " + e.getMessage()));
			}
		});

		Button btnClear = new Button("Clear");
		btnClear.setSizeUndefined();
		btnClear.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		btnClear.setSizeUndefined();
		btnClear.addClickListener(event -> {
			userName.setValue("");
			password.setValue("");
		});

		Button btnRegister = new Button("Registration");
		btnRegister.setSizeUndefined();
		btnRegister.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		btnRegister.setSizeUndefined();
		btnRegister.addClickListener(event -> {

			getUI().ifPresent(ui -> ui.navigate("dashboard"));

		});

		HorizontalLayout hlHeadings = new HorizontalLayout();
		hlHeadings.add(heading);
		hlHeadings.setEnabled(true);
		hlHeadings.setAlignItems(Alignment.CENTER);

		HorizontalLayout hlFields1 = new HorizontalLayout();
		hlFields1.add(userName);
		hlFields1.setEnabled(true);
		hlFields1.setAlignItems(Alignment.CENTER);

		HorizontalLayout hlFields2 = new HorizontalLayout();
		hlFields2.add(passwordField);
		hlFields2.setEnabled(true);
		hlFields2.setAlignItems(Alignment.CENTER);

		HorizontalLayout hlFields3 = new HorizontalLayout();
		hlFields3.add(btnSubmit, btnClear);
		hlFields3.setEnabled(true);
		hlFields3.setAlignItems(Alignment.CENTER);

		HorizontalLayout hlFields4 = new HorizontalLayout();
		hlFields4.add(btnRegister);
		hlFields4.setEnabled(true);
		hlFields4.setAlignItems(Alignment.CENTER);

		add(hlHeadings, hlFields1, hlFields2, hlFields3, hlFields4);
		setAlignItems(Alignment.CENTER);

	}
}
