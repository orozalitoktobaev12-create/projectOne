import Service.FlowerService;
import Servicelmpl.CarnationServiceImpl;
import Servicelmpl.RoseServicelmpl;
import Servicelmpl.TulipServicelmpl;
import model.Carnation;
import model.Rose;
import model.Tulip;

import static db.Database.carnations;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);
    boolean isTrue = true;

    FlowerService<Carnation> carnationService = new CarnationServiceImpl();
    FlowerService<Rose> roseService = new RoseServicelmpl();
    FlowerService<Tulip> tulipService = new TulipServicelmpl();


    while (isTrue) {

        System.out.println("""
                -------- FLOWER MENU --------
                1. Add Carnation
                2. Get All Carnations
                3. Find Carnation By Color
                4. Sort Carnation By Price
                
                5. Add Rose
                6. Get All Roses
                7. Find Rose By Color
                8. Sort Rose By Price
                
                9. Add Tulip
                10. Get All Tulips
                11. Find Tulip By Color
                12. Sort Tulip By Price
                
                0. Exit
                -----------------------------
                """);

        int choice = scanner.nextInt();

        switch (choice) {

            // -------- CARNATION --------
            case 1 -> {
                Carnation carnation = new Carnation();
                System.out.print("Country: ");
                carnation.setManufacturerCountry(scanner.next());
                System.out.print("Shelf Life: ");
                carnation.setShelfLifeInDays(scanner.nextInt());
                System.out.print("Color: ");
                carnation.setColor(scanner.next());
                System.out.print("Price: ");
                carnation.setPrice(scanner.nextInt());

                carnationService.addFlowers(List.of(carnation));
            }

            case 2 -> System.out.println(carnationService.getAllFlowers());

            case 3 -> {
                System.out.print("Color: ");
                System.out.println(
                        carnationService.getFlowersFinByColor(scanner.next())
                );
            }

            case 4 -> {
                System.out.print("a - ascending, d - descending: ");
                System.out.println(
                        carnationService.getAllFlowersSortByPrice(scanner.next())
                );
            }

            case 5 -> {
                Rose rose = new Rose();
                System.out.print("Country: ");
                rose.setManufacturerCountry(scanner.next());
                System.out.print("Shelf Life: ");
                rose.setShelfLifeInDays(scanner.nextInt());
                System.out.print("Color: ");
                rose.setColor(scanner.next());
                System.out.print("Price: ");
                rose.setPrice(scanner.nextInt());

                roseService.addFlowers(List.of(rose));
            }

            case 6 -> System.out.println(roseService.getAllFlowers());

            case 7 -> {
                System.out.print("Color: ");
                System.out.println(
                        roseService.getFlowersFinByColor(scanner.next())
                );
            }

            case 8 -> {
                System.out.print("a - ascending, d - descending: ");
                System.out.println(
                        roseService.getAllFlowersSortByPrice(scanner.next())
                );
            }
            // -------- TULIP --------
            case 9 -> {
                Tulip tulip = new Tulip();
                System.out.print("Country: ");
                tulip.setManufacturerCountry(scanner.next());
                System.out.print("Shelf Life: ");
                tulip.setShelfLifeInDays(scanner.nextInt());
                System.out.print("Color: ");
                tulip.setColor(scanner.next());
                System.out.print("Price: ");
                tulip.setPrice(scanner.nextInt());

                tulipService.addFlowers(List.of(tulip));
            }

            case 10 -> System.out.println(tulipService.getAllFlowers());

            case 11 -> {
                System.out.print("Color: ");
                System.out.println(
                        tulipService.getFlowersFinByColor(scanner.next())
                );
            }

            case 12 -> {
                System.out.print("a - ascending, d - descending: ");
                System.out.println(
                        tulipService.getAllFlowersSortByPrice(scanner.next())
                );
            }

            case 0 -> isTrue = false;

            default -> System.out.println(" Туура эмес");


        }

    }

}