package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.PurchaseOrderItem;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    private List<PurchaseOrderItem> purchaseOrderItems = new ArrayList<>();
    private int nextId = 1;

    @Override
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem purchaseOrderItem) {
        purchaseOrderItem.setPurchaseOrderItemId(nextId++);
        purchaseOrderItems.add(purchaseOrderItem);
        return purchaseOrderItem;
    }

    @Override
    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(int orderId) {
        return purchaseOrderItems.stream()
                .filter(item -> item.getPurchaseOrder() != null && 
                               item.getPurchaseOrder().getPurchaseOrderId() == orderId)
                .collect(Collectors.toList());
    }
}