public class PlantsArrayDriver {


    public int overallAvg(Plants[] a) {
        int sum = 0;
        int counter = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != null) {
                sum += a[i].getPlantAge();  // add plant age, not the whole object
                counter++;
            }
        }

        if (counter == 0) {
            return 0;  // avoid division by zero
        }

        return sum / counter;  // integer division is fine
    }


    public int count(Plants[] a , Plants o){
int count = 0;
        for(int i =0; i< a.length; i++){
           if(a[i] != null){
               if(a[i].equals(o)){
                   count++;
               }
           }
        }
return count;
    }


    public int groupAvg(Plants[] a, String s){
        int sum =0;
        int count = 0;
        for(int i =0; i<a.length; i++){
            if(a[i] != null){
                if(a[i].getPlantName().equalsIgnoreCase(s)){
                    sum+=a[i].getPlantAge();
                    count++;
                }
            }

        } if(count ==0) return 0;
        return sum/count;


    }

    public Plants[] lessThan(Plants[] a, int i){
        Plants[] newArr = new Plants[a.length];
        for(int j= 0; j<a.length; j++){
            if(a[j] != null) {
                if (a[j].getPlantAge() < i) {
                    newArr[j] = a[j];
                }
            }

        }
        return newArr;
    }

    public void groupEdit(Plants[] a , String s , int n){
        for(int i =0; i<a.length; i++){
            if(a[i] != null){
                if(a[i].getPlantName().equalsIgnoreCase(s)){
                  int c = a[i].getPlantAge();
                  int u = c + n;
                  a[i].setPlantAge(u);

                }
            }
        }
    }


}
