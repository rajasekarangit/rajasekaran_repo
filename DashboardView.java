package com.example.application.dashboard;

import java.util.List;

import com.example.application.model.gid.Person;
import com.example.application.service.DBService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("dashboard")
public class DashboardView extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = -587158106771239508L;

	public DashboardView() {

		DBService dbService = new DBService();

		H3 heading = new H3("Manufacturing Execution System");
		heading.setSizeUndefined();
		heading.setEnabled(true);

		TextField userName = new TextField("User Name");
		userName.setClassName("User Name");

		Image externalImage = new Image("", "Example Image");
		externalImage.setWidth("150px");

		userName.setSizeUndefined();

		TextField password = new TextField("Password");
		password.setClassName("Password");
		password.setSizeUndefined();

		Button btnSubmit = new Button("Submit");
		btnSubmit.setSizeUndefined();
		btnSubmit.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		btnSubmit.addClickListener(event -> {
			Notification.show("Do not Press the Button!!");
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
		btnRegister.addClickListener(event -> {

			getUI().ifPresent(ui -> ui.navigate("dashboard"));

		});

		Grid<Person> grid = new Grid<>(Person.class, false);
		grid.setSizeUndefined();
		grid.setEnabled(true);
		grid.setVisible(true);
		grid.setWidth("100%");

		// Define columns
		grid.addColumn(Person::getFirstName).setHeader("First Name");
		grid.addColumn(Person::getLastName).setHeader("Last Name").setAutoWidth(true).setSortable(true);
		grid.addColumn(Person::getEmail).setHeader("Email").setAutoWidth(true).setSortable(true);
		grid.addColumn(Person::getProfession).setHeader("Profession").setAutoWidth(true).setSortable(true);

		// Sample data
		List<Person> people = List.of(new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT"),
				new Person("Raja", "Sekaran", "raja@example.com", "IT")

		);

		grid.setItems(people);

		HorizontalLayout hlHeadings = new HorizontalLayout();
		hlHeadings.add(heading);
		hlHeadings.setEnabled(true);
		hlHeadings.setMargin(true);
		hlHeadings.setAlignItems(Alignment.CENTER);

		HorizontalLayout hlFields1 = new HorizontalLayout();
		hlFields1.add(grid);
		hlFields1.setEnabled(true);
		hlFields1.setAlignItems(Alignment.CENTER);

		HorizontalLayout hlFields2 = new HorizontalLayout();
		hlFields2.add(password);
		hlFields2.setEnabled(true);
		hlFields2.setAlignItems(Alignment.CENTER);

		HorizontalLayout hlFields3 = new HorizontalLayout();
		hlFields3.add(btnSubmit, btnClear, btnRegister);
		hlFields3.setEnabled(true);
		hlFields3.setAlignItems(Alignment.CENTER);

		HorizontalLayout hlFields4 = new HorizontalLayout();
		hlFields4.add(btnRegister);
		hlFields4.setEnabled(true);
		hlFields4.setAlignItems(Alignment.CENTER);

		add(hlHeadings, hlFields1, hlFields3);
		setAlignItems(Alignment.CENTER);

	}
}
