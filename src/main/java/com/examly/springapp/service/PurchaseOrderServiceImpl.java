package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.PurchaseOrder;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private List<PurchaseOrder> purchaseOrders = new ArrayList<>();
    private int nextId = 1;

    @Override
    public PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder) {
        purchaseOrder.setPurchaseOrderId(nextId++);
        purchaseOrders.add(purchaseOrder);
        return purchaseOrder;
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrders;
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(int id) {
        for (PurchaseOrder order : purchaseOrders) {
            if (order.getPurchaseOrderId() == id) {
                return order;
            }
        }
        return null;
    }

    @Override
    public PurchaseOrder updatePurchaseOrder(int id, PurchaseOrder purchaseOrder) {
        for (int i = 0; i < purchaseOrders.size(); i++) {
            if (purchaseOrders.get(i).getPurchaseOrderId() == id) {
                purchaseOrder.setPurchaseOrderId(id);
                purchaseOrders.set(i, purchaseOrder);
                return purchaseOrder;
            }
        }
        return null;
    }
}
