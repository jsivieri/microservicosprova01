package br.ifmt.productapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ProductApiIntegrationTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    public void categoryAndProductFlow() {
        Map<String,Object> cat = new HashMap<>();
        cat.put("name","Eletronicos");
    ResponseEntity<Map<String,Object>> createdCat = rest.postForEntity("/category", cat, (Class) Map.class);
        assertEquals(HttpStatus.CREATED, createdCat.getStatusCode());
        String catId = (String) createdCat.getBody().get("id");
        assertNotNull(catId);

        Map<String,Object> prod = new HashMap<>();
        prod.put("name","Smartwatch");
        prod.put("productIdentifier","smartwatch");
    Map<String,Object> catRef = new HashMap<>();
    catRef.put("id", catId);
    prod.put("category", catRef);
    ResponseEntity<Map<String,Object>> createdProd = rest.postForEntity("/product", prod, (Class) Map.class);
        assertEquals(HttpStatus.CREATED, createdProd.getStatusCode());
        assertNotNull(createdProd.getBody().get("id"));

        // fetch by identifier
    ResponseEntity<Map<String,Object>> byIdentifier = rest.getForEntity("/product/identifier/smartwatch", (Class) Map.class);
        assertEquals(HttpStatus.OK, byIdentifier.getStatusCode());
        assertEquals("smartwatch", byIdentifier.getBody().get("productIdentifier"));
    }
}
