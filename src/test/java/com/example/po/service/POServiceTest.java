package com.example.po.service;

import com.example.po.entity.Item;
import com.example.po.entity.POHeader;
import com.example.po.repo.ItemRepository;
import com.example.po.repo.POHeaderRepository;
import com.example.po.request.RequestPODetail;
import com.example.po.request.RequestPOHeader;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
class POServiceTest {

    @Autowired
    private POService poService;

    @Autowired
    private POHeaderRepository poHeaderRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Test
    void testCreatePO() {
        // given
        Item item = new Item();
        item.setName("Keyboard");
        item.setCost(50000);
        item.setPrice(70000);
        itemRepository.save(item);

        RequestPOHeader req = new RequestPOHeader();
        req.setDescription("Test PO");

        RequestPODetail detail = new RequestPODetail();
        detail.setItemId(item.getId());
        detail.setItemQty(2);

        req.setDetails(List.of(detail));

        POHeader created = poService.createPO(req);

        assertNotNull(created.getId());
        assertEquals(1, created.getDetails().size());
        assertEquals(100000, created.getTotalCost()); // 50000 * 2
        assertEquals(140000, created.getTotalPrice()); // 70000 * 2
    }

    @Test
    void testUpdatePO() {
        // buat PO dulu
        Item item = new Item();
        item.setName("Mouse");
        item.setCost(20000);
        item.setPrice(30000);
        itemRepository.save(item);

        RequestPOHeader req = new RequestPOHeader();
        req.setDescription("PO Update Test");

        RequestPODetail detail = new RequestPODetail();
        detail.setItemId(item.getId());
        detail.setItemQty(1);
        req.setDetails(List.of(detail));

        POHeader created = poService.createPO(req);

        RequestPODetail updatedDetail = new RequestPODetail();
        updatedDetail.setItemId(item.getId());
        updatedDetail.setItemQty(3);

        req.setDetails(List.of(updatedDetail));

        POHeader updated = poService.updatePO(created.getId(), req);

        assertEquals(60000, updated.getTotalCost());
        assertEquals(90000, updated.getTotalPrice());
    }
}
