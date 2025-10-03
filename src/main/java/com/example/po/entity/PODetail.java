package com.example.po.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "po_d")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PODetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "poh_id")
    @JsonIgnoreProperties("details")
    private POHeader poHeader;

    @ManyToOne
    @JoinColumn(name = "item_id")
    @JsonIgnoreProperties({"details"})
    private Item item;

    private Integer itemQty;
    private Integer itemCost;
    private Integer itemPrice;
}
