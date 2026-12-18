package service;
import java.util.Locale;

public class PlateNumbers {
    public static String normalize(String plate){
        if(plate==null){
            throw new IllegalArgumentException(
                "Enter a plate number"
            );
        }
        plate = plate.trim()
          .toUpperCase(Locale.ROOT)
          .replaceAll("\\s+", " ");

          if(!plate.matches("[A-Z0-9 -]{2,20}")
            || !plate.matches(".*[0-9].*")) {
                throw new IllegalArgumentException(
                    "Invalid plate number"
                );
            }
          return plate;
    }
}