package com.example.po.service.impl;

import com.example.po.entity.Item;
import com.example.po.entity.PODetail;
import com.example.po.entity.POHeader;
import com.example.po.exception.BadRequestException;
import com.example.po.exception.ResourceNotFoundException;
import com.example.po.repo.ItemRepository;
import com.example.po.repo.POHeaderRepository;
import com.example.po.request.RequestPOHeader;
import com.example.po.service.POService;
import com.example.po.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class POServiceImpl implements POService {

    private final POHeaderRepository headerRepo;
    private final ItemRepository itemRepo;

    @Override
    public List<POHeader> getAllPO() {
        return headerRepo.findAll();
    }

    @Override
    public Optional<POHeader> getPOById(Integer id) {
        return headerRepo.findById(id);
    }

    @Override
    public POHeader createPO(RequestPOHeader req) {
        POHeader poHeader = new POHeader();
        poHeader.setDatetime(LocalDateTime.now());
        poHeader.setDescription(req.getDescription());
        poHeader.setCreatedDatetime(LocalDateTime.now());

        poHeader.setCreatedBy(SecurityUtils.getCurrentUsername());
        poHeader.setDetails(new ArrayList<>());
        if (req.getDetails().isEmpty()) {
            throw new BadRequestException("Detail is Empty");
        }
        return setPODetail(req,poHeader);
    }

    @Override
    public POHeader updatePO(Integer id, RequestPOHeader req) {
        POHeader existing = headerRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PO not found with id: " + id));

        existing.setDatetime(LocalDateTime.now());
        existing.setDescription(req.getDescription());
        existing.setUpdatedBy(SecurityUtils.getCurrentUsername());
        existing.setUpdatedDatetime(LocalDateTime.now());

        existing.getDetails().clear();

        if (req.getDetails().isEmpty()) {
            throw new BadRequestException("Detail is Empty");
        }

        return setPODetail(req,existing);
    }

    @Override
    public void deletePO(Integer id) {
        if (!headerRepo.existsById(id)) {
            throw new ResourceNotFoundException("PO not found with id: " + id);
        }
        headerRepo.deleteById(id);
    }

    private POHeader setPODetail(RequestPOHeader req,
                                       POHeader existing){
        AtomicInteger totalCost = new AtomicInteger();
        AtomicInteger totalPrice = new AtomicInteger();
        List<PODetail> newDetails = req.getDetails().stream().map(d -> {
            Item item = itemRepo.findById(d.getItemId())
                    .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + d.getItemId()));

            int detailCost = item.getCost() * d.getItemQty();
            int detailPrice = item.getPrice() * d.getItemQty();

            totalCost.addAndGet(detailCost);
            totalPrice.addAndGet(detailPrice);

            return PODetail.builder()
                    .poHeader(existing)
                    .item(item)
                    .itemQty(d.getItemQty())
                    .itemCost(item.getCost())
                    .itemPrice(item.getPrice())
                    .build();
        }).toList();

        existing.setDetails(newDetails);
        existing.setTotalCost(totalCost.get());
        existing.setTotalPrice(totalPrice.get());
        return headerRepo.save(existing);
    }
}
