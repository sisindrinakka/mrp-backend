package com.mrp.service;

import java.util.List;
import com.mrp.entity.Production;

public interface ProductionService {

    Production saveProduction(Production production);

    List<Production> getAllProduction();

    Production getProductionById(Long id);

    Production updateProduction(Long id, Production production);

    void deleteProduction(Long id);

}