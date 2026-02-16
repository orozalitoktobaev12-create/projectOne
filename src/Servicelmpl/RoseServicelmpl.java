package Servicelmpl;

import Service.FlowerService;
import db.Database;
import model.Rose;

import java.util.*;

import static db.Database.carnations;
import static db.Database.roses;

public class RoseServicelmpl implements FlowerService<Rose> {
    @Override
    public String addFlowers(List<Rose> roses) {
        Database.roses.addAll(roses);
        return "";
    }

    @Override
    public List<Rose> getAllFlowers() {
        return Database.roses;
    }

    @Override
    public List<Rose> getFlowersFinByColor(String color) {
        List<Rose> roses = new ArrayList<>();
        for (Rose rose : roses) {
            if (rose.getColor().equals(color)) {
                System.out.println("K");
                roses.add(rose);

            }
        }


            return roses;
    }

    @Override
    public Map<String, List<Rose>> groupingFlowersByColor() {
        Map<String,List<Rose>> RoseByColor = new HashMap<>();
        for (Rose rose : roses) {
            String color = rose.getColor();
            RoseByColor.putIfAbsent(color, new ArrayList<>());
            RoseByColor.get(color).add(rose);
        }
        return RoseByColor;
    }

    @Override
    public int getSumAllFlowers() {
        int sum = 0;
        for (Rose rose: Database.roses) {
            sum += rose.getPrice();
        }

        return sum;
    }

    @Override
    public List<Rose> getAllFlowersSortByPrice(String ascendingOrDescending) {
        List<Rose> roses  = Database.roses;
        roses.sort(Comparator.comparing(Rose::getPrice));

        return roses;
    }
}
