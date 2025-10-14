public class StringToArray1 {
        public static void main(String[] args) {
            String kalimat = "ini kelas pemrograman mobile";

            String[] kataArray = kalimat.split(" ");

            for (int i = 0; i < kataArray.length; i++) {
                System.out.println("Elemen ke-" + i + ": " + kataArray[i]);
            }
      }

    }


