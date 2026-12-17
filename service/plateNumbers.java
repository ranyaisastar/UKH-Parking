package service;
import java.utill.locale;

public class plateNumbers {
    public static String normalize(String plate){
        if(plate==null){
            throw new IllegalArgumentException(
                "Enter a plate number"
            );
        }
        plate = plate.trim()
          .toUpperCase(locale.ROOT)
          .replaceAll("\\s+", " ");

          if(!plate.matches("[a-Z0-9 -]{2,20}")
            || !plate.matches(".*[0-9].*")) {
                throw new IllegalArgumentException(
                    "Invalid plate number"
                );
            }
          return plate;
    }
}