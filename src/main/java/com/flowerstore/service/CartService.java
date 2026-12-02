package com.flowerstore.service;

import com.flowerstore.model.CartItem;

import java.math.BigDecimal;
import java.util.Collection;

public interface CartService {
    void add(Long productId, int quantity, String cardMessage);
    void update(Long productId, int quantity);
    void remove(Long productId);
    void clear();
    Collection<CartItem> getItems();
    int getCount();
    BigDecimal getTotal();
    boolean isEmpty();
}
