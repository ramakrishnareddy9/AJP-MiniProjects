package com.municipalcomplaintmanagementsystem.dao;

import com.municipalcomplaintmanagementsystem.entity.Citizen;
import java.util.List;

public interface CitizenDAO extends GenericDAO<Citizen, Long> {
    Citizen findByEmail(String email);

    List<Citizen> findByName(String name);
}
