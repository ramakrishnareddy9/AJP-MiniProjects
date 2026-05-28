package com.municipalcomplaintmanagementsystem.service;

import com.municipalcomplaintmanagementsystem.entity.Citizen;
import java.util.List;

public interface CitizenService {
    Citizen registerCitizen(String name, String email, String phone, String address);

    Citizen getCitizenById(Long id);

    Citizen getCitizenByEmail(String email);

    List<Citizen> getAllCitizens();

    List<Citizen> searchCitizensByName(String name);

    Citizen updateCitizen(Citizen citizen);

    void deleteCitizen(Long id);
}
