import java.util.Scanner;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception {

        Plants[] plantsArr = new Plants[20];

        System.out.println("Enter the file name.");
        Scanner in = new Scanner(System.in);
        String theFile = in.nextLine();

        File f = new File(theFile);

        Scanner fileReader = new Scanner(f);// reads the file.

        int i =0;

        while(fileReader.hasNext()){
            String name = fileReader.next();
            int age = fileReader.nextInt();

            Plants p = new Plants(name , age);

            plantsArr[i] = p;
            i++;
        }

        System.out.println("Plants loaded from file: ");
        for(int j = 0; j<i; j++){
            System.out.println(plantsArr[j]);
        }

        System.out.println("\n--- Testing Methods ---");
        System.out.println("Overall Avg: " + overallAvg(plantsArr));
        System.out.println("Count Rose age 2: " + count(plantsArr, new Plants("rose", 2)));
        System.out.println("Group Avg (Rose): " + groupAvg(plantsArr, "rose"));

        Plants[] under5 = lessThan(plantsArr, 5);
        System.out.println("Plants younger than 5:");
        for (Plants p : under5) {
            if (p != null) System.out.println(p);
        }



        System.out.println("Adding 10 years to all Roses...");
        groupEdit(plantsArr, "rose", 10);
        for (int j = 0; j < i; j++) {
            System.out.println(plantsArr[j]);
        }





        fileReader.close();
        in.close();
    }

    public static int overallAvg(Plants[] a) {
        int sum = 0, count = 0;
        for (Plants p : a) {
            if (p != null) {
                sum += p.getPlantAge();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }

    public static int count(Plants[] a, Plants o) {
        int c = 0;
        for (Plants p : a) {
            if (p != null && p.equals(o)) c++;
        }
        return c;
    }

    public static int groupAvg(Plants[] a, String s) {
        int sum = 0, count = 0;
        for (Plants p : a) {
            if (p != null && p.getPlantName().equalsIgnoreCase(s)) {
                sum += p.getPlantAge();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }



    public static Plants[] lessThan(Plants[] a, int i) {
        Plants[] tmp = new Plants[a.length];
        int k = 0;
        for (Plants p : a) {
            if (p != null && p.getPlantAge() < i) {
                tmp[k++] = p;
            }
        }
        Plants[] result = new Plants[k];
        for (int j = 0; j < k; j++) {
            result[j] = tmp[j];
        }
        return result;
    }


    public static void groupEdit(Plants[] a, String s, int n) {
        for (Plants p : a) {
            if (p != null && p.getPlantName().equalsIgnoreCase(s)) {
                p.setPlantAge(p.getPlantAge() + n);
            }
        }
    }




    }
