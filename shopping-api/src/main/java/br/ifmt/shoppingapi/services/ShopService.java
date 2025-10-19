package br.ifmt.shoppingapi.services;

import br.ifmt.shoppingapi.model.Shop;
import br.ifmt.shoppingapi.repositories.InMemoryShopRepository;
import br.ifmt.shoppingapi.repositories.ShopRepository;

import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ShopService {
    private final ShopRepository repo = new InMemoryShopRepository();

    private static final String[] DATE_PATTERNS = new String[] {
            "yyyy-MM-dd'T'HH:mm:ss",
            "yyyy-MM-dd"
    };

    public Shop create(Shop s) {
        s.setId(UUID.randomUUID().toString()); s.setDate(new Date()); return repo.save(s);
    }
    public List<Shop> findAll() { return repo.findAll(); }
    public Optional<Shop> findById(String id) { return repo.findById(id); }
    public List<Shop> findByProduct(String productIdentifier) {
        List<Shop> res = new ArrayList<>();
        for (Shop s: repo.findAll()) {
            if (s.getItems()!=null) s.getItems().forEach(it -> { if (productIdentifier.equals(it.getProductIdentifier())) res.add(s); });
        }
        return res;
    }

    
    public List<Shop> report(String startDateStr, String endDateStr) {
        Date start = parseDate(startDateStr);
        Date end = parseDate(endDateStr);
        List<Shop> res = new ArrayList<>();
        for (Shop s: repo.findAll()) {
            if (inRange(s.getDate(), start, end)) res.add(s);
        }
        return res;
    }

    
    public List<Shop> search(String startDateStr, String endDateStr, Double minValue) {
        try {
            Date start = parseDate(startDateStr);
            Date end = parseDate(endDateStr);
            double min = minValue == null ? Double.MIN_VALUE : minValue;
            List<Shop> res = new ArrayList<>();
            for (Shop s: repo.findAll()) {
                if (!inRange(s.getDate(), start, end)) continue;
                double total = 0.0;
                if (s.getItems()!=null) {
                    for (br.ifmt.shoppingapi.model.Item it: s.getItems()) { if (it!=null && it.getPrice()!=null) total += it.getPrice(); }
                }
                if (total >= min) res.add(s);
            }
            return res;
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    
    public List<Shop> shopByDate(String startDateStr, String endDateStr) { return report(startDateStr,endDateStr); }

    
    public List<Shop> shopByUser(String userIdentifier) {
        List<Shop> res = new ArrayList<>();
        for (Shop s: repo.findAll()) { if (userIdentifier!=null && userIdentifier.equals(s.getUserIdentifier())) res.add(s); }
        return res;
    }

    private Date parseDate(String s) {
        if (s==null) return null;
        for (String p: DATE_PATTERNS) {
            try {
                SimpleDateFormat fmt = new SimpleDateFormat(p);
                fmt.setLenient(false);
                return fmt.parse(s);
            } catch (ParseException ignored) {}
        }
        return null;
    }

    private boolean inRange(Date d, Date start, Date end) {
        if (d==null) return false;
        if (start!=null && d.before(start)) return false;
        if (end!=null && d.after(end)) return false;
        return true;
    }
}
