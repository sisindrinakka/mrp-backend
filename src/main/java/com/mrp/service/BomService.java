package com.mrp.service;

import java.util.List;

import com.mrp.entity.Bom;

public interface BomService {

    Bom saveBom(Bom bom);

    List<Bom> getAllBom();

    Bom getBomById(Long id);

    Bom updateBom(Long id, Bom bom);

    void deleteBom(Long id);

}