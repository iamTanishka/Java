package loops;

import javax.xml.transform.Source;

public class starloop {
    public static void main(String [] args) {
        for (int i = 1; i < 5; i++) {
            for (int j = i; j < i + 5; j++) {
                System.out.print((char)(64 + j));
            }
            System.out.println(" ");
        }

        for (int i = 1; i < 5; i++) {
                    // Print spaces
                    for (int j = 5; j > i; j--) {
                        System.out.print(" ");
                    }

                    // Print stars
                    for (int k = 1; k <=i; k++) {
                        System.out.print(" *");
                    }

                    // Move to next line
                    System.out.println();
                }
          for(int i=5; i>=1; i--){
              for(int j=5; j>i; j--) {
                  System.out.print(" ");
              }
                  for (int k=1; k<=i;k++){
                      System.out.print(" *");
                  }
              System.out.println();
          }
//                // Bottom half
//        for (int i = rows - 1; i >= 1; i--) {
//            // Print spaces
//            for (int j = 1; j <= rows - i; j++) {
//                System.out.print(" ");
//            }
//
//            // Print stars
//            for (int k = 1; k <= 2 * i - 1; k++) {
//                System.out.print("*");
//            }
//
//            // Move to next line
//            System.out.println();
//        }
            }
        }
