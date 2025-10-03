package com.example.po.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestPODetail {
    private Integer itemId;
    private Integer itemQty;
    private Integer itemCost;
    private Integer itemPrice;
}
