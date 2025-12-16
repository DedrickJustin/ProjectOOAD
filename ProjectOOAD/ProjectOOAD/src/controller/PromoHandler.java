package controller;

import model.Promo;
import java.util.ArrayList;

public class PromoHandler {
    private ArrayList<Promo> promos = new ArrayList<>();

    public Promo getPromo(String code) {
        for (Promo p : promos) {
            if (p.getCode().equals(code)) {
                return p;
            }
        }
        return null;
    }

    public void addPromo(Promo promo) {
        promos.add(promo);
    }
}
