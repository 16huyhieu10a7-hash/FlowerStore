package com.flowerstore.service.impl;

import com.flowerstore.entity.Product;
import com.flowerstore.model.CartItem;
import com.flowerstore.service.CartService;
import com.flowerstore.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {

    public static final String SESSION_CART_KEY = "CART_SESSION";

    @Autowired
    private HttpSession session;

    @Autowired
    private ProductService productService;

    @SuppressWarnings("unchecked")
    private Map<Long, CartItem> getCartMap() {
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute(SESSION_CART_KEY);
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute(SESSION_CART_KEY, cart);
        }
        return cart;
    }

    @Override
    public void add(Long productId, int quantity, String cardMessage) {
        if (productId == null || quantity <= 0) {
            return;
        }
        Map<Long, CartItem> cart = getCartMap();
        CartItem item = cart.get(productId);
        if (item != null) {
            item.setQuantity(item.getQuantity() + quantity);
            if (cardMessage != null && !cardMessage.isBlank()) {
                item.setCardMessage(cardMessage.trim());
            }
        } else {
            Optional<Product> opt = productService.findById(productId);
            if (opt.isPresent()) {
                Product p = opt.get();
                item = new CartItem(p, quantity, (cardMessage != null && !cardMessage.isBlank()) ? cardMessage.trim() : null);
                cart.put(productId, item);
            }
        }
    }

    @Override
    public void update(Long productId, int quantity) {
        if (productId == null) return;
        Map<Long, CartItem> cart = getCartMap();
        if (quantity <= 0) {
            cart.remove(productId);
        } else {
            CartItem item = cart.get(productId);
            if (item != null) {
                item.setQuantity(quantity);
            }
        }
    }

    @Override
    public void remove(Long productId) {
        if (productId == null) return;
        getCartMap().remove(productId);
    }

    @Override
    public void clear() {
        getCartMap().clear();
    }

    @Override
    public Collection<CartItem> getItems() {
        return getCartMap().values();
    }

    @Override
    public int getCount() {
        return getCartMap().values().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    @Override
    public BigDecimal getTotal() {
        return getCartMap().values().stream()
                .map(CartItem::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public boolean isEmpty() {
        return getCartMap().isEmpty();
    }
}
