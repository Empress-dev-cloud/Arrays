public class TaskA {
    public static void main(String[] args) {

//        String[] relatives = {"Donna", "Robert", "Rena", "Rebbeca","Alvin"};
        String[] relatives = new String[5];

        relatives[0] = "Donna";
        relatives[1] = "Robert";
        relatives[2] = "Rena";
        relatives[3] = "Rebbeca";
        relatives[4] = "Alvin";

//        for (int i = 0; i < relatives.length; i++){
//            System.out.println(relatives[i]);

        for (String relative : relatives){
            System.out.println(relative);
        }

        }

        }


