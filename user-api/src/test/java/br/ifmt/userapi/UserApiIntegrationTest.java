package br.ifmt.userapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserApiIntegrationTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    public void createGetPatchDeleteFlow() {
    rest.getRestTemplate().setRequestFactory(new org.springframework.http.client.HttpComponentsClientHttpRequestFactory());

        Map<String, Object> body = new HashMap<>();
        body.put("nome", "Correcao");
        body.put("cpf", "9999");
        body.put("endereco", "Avenida Salim");
        body.put("email", "abc@maria.com");
        body.put("telefone", "88888-9999");

        ResponseEntity<Map> created = rest.postForEntity("/user", body, Map.class);
        assertEquals(HttpStatus.CREATED, created.getStatusCode());
        assertNotNull(created.getBody());
        String id = (String) created.getBody().get("id");
        assertNotNull(id);

        ResponseEntity<Map> get = rest.getForEntity("/user/" + id, Map.class);
        assertEquals(HttpStatus.OK, get.getStatusCode());
        assertNotNull(get.getBody());
        assertEquals("Correcao", get.getBody().get("nome"));

        
        Map<String, Object> patch = new HashMap<>();
        patch.put("endereco", "Avenida Getulio Vargas");
        patch.put("telefone", "12345-9999");
        HttpEntity<Map<String, Object>> req = new HttpEntity<>(patch, new HttpHeaders());
        ResponseEntity<Map> patched = rest.exchange("/user/" + id, HttpMethod.PATCH, req, Map.class);
        assertEquals(HttpStatus.OK, patched.getStatusCode());
        assertNotNull(patched.getBody());
        assertEquals("Avenida Getulio Vargas", patched.getBody().get("endereco"));

        
        ResponseEntity<Void> del = rest.exchange("/user/" + id, HttpMethod.DELETE, null, Void.class);
        assertEquals(HttpStatus.NO_CONTENT, del.getStatusCode());

        
        ResponseEntity<Void> del2 = rest.exchange("/user/" + id, HttpMethod.DELETE, null, Void.class);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, del2.getStatusCode());
    }
}
