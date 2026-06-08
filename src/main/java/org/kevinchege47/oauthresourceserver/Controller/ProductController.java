package org.kevinchege47.oauthresourceserver.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProductController {

    // Public — no token needed
    @GetMapping("/public/products")
    public List<String> getPublicProducts() {
        return List.of("Product A", "Product B");
    }

    // Requires a valid JWT
    @GetMapping("/products")
    public ResponseEntity<Map<String, Object>> getProducts(
            @AuthenticationPrincipal Jwt jwt) {

        String username = jwt.getClaimAsString("preferred_username");
        return ResponseEntity.ok(Map.of(
                "user", username,
                "products", List.of("Secret Product 1", "Secret Product 2")
        ));
    }

    // Requires ADMIN role
    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> adminDashboard() {
        return ResponseEntity.ok("Welcome, Admin!");
    }
}