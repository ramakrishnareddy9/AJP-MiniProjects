package com.actions;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.helper.FactoryProvider;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.interceptor.parameter.StrutsParameter;
import com.vignan.Employee;

public class CreateEmployeeAction extends ActionSupport {

	private String firstName;
	private String lastName;

	public String create() {

		Session session = FactoryProvider.getFactory().openSession();
		Transaction tx = null;

		try {
			tx = session.beginTransaction();

			Employee employee = new Employee();
			employee.setFirstName(firstName);
			employee.setLastName(lastName);

			session.persist(employee);
			tx.commit();
			addActionMessage("Employee created successfully!");
			return SUCCESS;
		} catch (Exception e) {
			if (tx != null && tx.isActive()) {
				tx.rollback();
			}
			addActionError("Error creating employee: " + e.getMessage());
			return ERROR;
		} finally {
			session.close();
		}
	}

	public String getFirstName() {
		return firstName;
	}

	@StrutsParameter
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	@StrutsParameter
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
}
