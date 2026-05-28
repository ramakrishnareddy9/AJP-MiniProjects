package com.municipalcomplaintmanagementsystem.service.impl;

import com.municipalcomplaintmanagementsystem.dao.CitizenDAO;
import com.municipalcomplaintmanagementsystem.entity.Citizen;
import com.municipalcomplaintmanagementsystem.service.CitizenService;

import java.util.List;

public class CitizenServiceImpl implements CitizenService {

    private final CitizenDAO citizenDAO;

    public CitizenServiceImpl(CitizenDAO citizenDAO) {
        this.citizenDAO = citizenDAO;
    }

    @Override
    public Citizen registerCitizen(String name, String email, String phone, String address) {
        validateCitizenInput(name, email, phone);

        Citizen existingCitizen = citizenDAO.findByEmail(email);
        if (existingCitizen != null) {
            throw new IllegalArgumentException("Citizen with email " + email + " already exists");
        }

        Citizen citizen = new Citizen(name, email, phone, address);
        return citizenDAO.save(citizen);
    }

    @Override
    public Citizen getCitizenById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Citizen ID cannot be null");
        }
        Citizen citizen = citizenDAO.findById(id);
        if (citizen == null) {
            throw new IllegalArgumentException("Citizen with ID " + id + " not found");
        }
        return citizen;
    }

    @Override
    public Citizen getCitizenByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        return citizenDAO.findByEmail(email);
    }

    @Override
    public List<Citizen> getAllCitizens() {
        return citizenDAO.findAll();
    }

    @Override
    public List<Citizen> searchCitizensByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        return citizenDAO.findByName(name);
    }

    @Override
    public Citizen updateCitizen(Citizen citizen) {
        if (citizen == null || citizen.getId() == null) {
            throw new IllegalArgumentException("Citizen and citizen ID cannot be null");
        }

        Citizen existing = citizenDAO.findById(citizen.getId());
        if (existing == null) {
            throw new IllegalArgumentException("Citizen with ID " + citizen.getId() + " not found");
        }

        return citizenDAO.update(citizen);
    }

    @Override
    public void deleteCitizen(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Citizen ID cannot be null");
        }
        citizenDAO.delete(id);
    }

    private void validateCitizenInput(String name, String email, String phone) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be null or empty");
        }
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}
