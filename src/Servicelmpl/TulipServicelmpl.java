package Servicelmpl;

import Service.FlowerService;
import db.Database;
import model.Tulip;

import java.util.*;

import static db.Database.tulips;

public class TulipServicelmpl implements FlowerService<Tulip> {
    @Override
    public String addFlowers(List<Tulip> tulips) {
        Database.tulips.addAll(tulips);
        return "";
    }


    @Override
    public List<Tulip> getAllFlowers() {

        return  tulips;
    }

    @Override
    public List<Tulip> getFlowersFinByColor(String color) {
        List<Tulip> getColorsTulip = new ArrayList<>();
        for (Tulip tulip : tulips) {
            if (tulip.getColor().equals(color)) {

                getColorsTulip.add(tulip);
            }
        }


        return tulips;
    }

    @Override
    public Map<String, List<Tulip>> groupingFlowersByColor() {
        Map<String, List<Tulip>> TulipByColor = new HashMap<>();
        for (Tulip tulip : tulips) {
            String color = tulip.getColor();
            TulipByColor.putIfAbsent(color, new ArrayList<>());
            TulipByColor.get(color).add(tulip);
        }


        return TulipByColor;
    }

    @Override
    public int getSumAllFlowers() {
        int sum = 0;
        for (Tulip tulip : tulips) {
            sum += tulip.getPrice();
        }

        return sum;
    }

    @Override
    public List<Tulip> getAllFlowersSortByPrice(String ascendingOrDescending) {
        List<Tulip> roses  = Database.tulips;
        tulips.sort(Comparator.comparing(Tulip::getPrice));


        return tulips;
    }
}
