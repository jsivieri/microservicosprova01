package br.ifmt.shoppingapi.controller;

import br.ifmt.shoppingapi.model.Shop;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/shopping")
public class ShoppingController {
    private final br.ifmt.shoppingapi.services.ShopService service = new br.ifmt.shoppingapi.services.ShopService();

    @PostMapping
    public ResponseEntity<Shop> create(@RequestBody Shop s) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(s)); }

    @GetMapping
    public ResponseEntity<List<Shop>> getAll() { return ResponseEntity.ok(service.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Shop> getById(@PathVariable("id") String id) { return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @GetMapping("/product/{productIdentifier}")
    public ResponseEntity<List<Shop>> getByProduct(@PathVariable("productIdentifier") String productIdentifier) { return ResponseEntity.ok(service.findByProduct(productIdentifier)); }

    @GetMapping("/report")
    public ResponseEntity<List<Shop>> report(@RequestParam(name="startDate", required = false) String startDate,
                                             @RequestParam(name="endDate", required = false) String endDate) {
        return ResponseEntity.ok(service.report(startDate,endDate));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Shop>> search(@RequestParam(name="startDate", required = false) String startDate,
                                             @RequestParam(name="endDate", required = false) String endDate,
                                             @RequestParam(name="minValue", required = false) String minValueStr,
                                             @RequestParam(name="valorMinimo", required = false) String valorMinimoStr) {
        try {
            String v = (minValueStr != null && !minValueStr.isEmpty()) ? minValueStr : valorMinimoStr;
            Double min = null;
            if (v != null) {
                try { min = Double.parseDouble(v); } catch (NumberFormatException ex) { min = null; }
            }
            return ResponseEntity.ok(service.search(startDate,endDate,min));
        } catch (Exception ex) {
            return ResponseEntity.ok(Collections.emptyList());
        }
    }

    @GetMapping("/shopByDate")
    public ResponseEntity<List<Shop>> shopByDate(@RequestParam(name="startDate", required = false) String startDate,
                                                 @RequestParam(name="endDate", required = false) String endDate) {
        return ResponseEntity.ok(service.shopByDate(startDate,endDate));
    }

    @GetMapping("/shopByUser")
    public ResponseEntity<List<Shop>> shopByUser(@RequestParam(name="userIdentifier", required = false) String userIdentifier) {
        return ResponseEntity.ok(service.shopByUser(userIdentifier));
    }

}
