package com.example.po.service;

import com.example.po.entity.POHeader;
import com.example.po.request.RequestPOHeader;

import java.util.List;
import java.util.Optional;

public interface POService {
    List<POHeader> getAllPO();
    Optional<POHeader> getPOById(Integer id);
    POHeader createPO(RequestPOHeader request);
    POHeader updatePO(Integer id, RequestPOHeader request);
    void deletePO(Integer id);
}
