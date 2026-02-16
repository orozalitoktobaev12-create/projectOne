package Servicelmpl;

import Service.FlowerService;
import db.Database;
import model.Carnation;

import java.util.*;

import static db.Database.carnations;

public class CarnationServiceImpl implements FlowerService<Carnation> {
    @Override
    public String addFlowers(List<Carnation> carnations) {
        Database.carnations.addAll(carnations);
        return "";
    }

    @Override
    public List<Carnation> getAllFlowers() {

        return  carnations;
    }

    @Override
    public List<Carnation> getFlowersFinByColor(String color) {
        List<Carnation> getColors = new ArrayList<>();

        for(Carnation carnation : carnations) {
            if(carnation.getColor().equals(color)) {
                System.out.println("Kошулдуу:");
                getColors.add(carnation);

            }
        }

        return getColors;
    }

    @Override
    public Map<String, List<Carnation>> groupingFlowersByColor() {
        Map<String,List<Carnation>> flowersByColor = new HashMap<>();
        for(Carnation carnation : carnations) {
            String  color = carnation.getColor();
            flowersByColor.putIfAbsent(color, new ArrayList<>());
            flowersByColor.get(color).add(carnation);
        }
        return  flowersByColor;
    }

    @Override
    public int getSumAllFlowers() {
        int sum = 0;
        for(Carnation carnation:Database.carnations) {
            System.out.println(carnation);
            sum+=carnation.getPrice();


        }

        return sum;
    }

    @Override
    public List<Carnation> getAllFlowersSortByPrice(String ascendingOrDescending) {
        List<Carnation> carnations = Database.carnations;
        carnations.sort(Comparator.comparing(Carnation::getPrice));
        return carnations;
    }
}
