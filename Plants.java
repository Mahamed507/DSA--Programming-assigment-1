public class Plants {

    private String plantName; // this instance variable represents what type of plant it is.
    private int plantAge;  // this instance variable represents the plants age.


    public Plants(String plantName, int plantAge){  //<---- This is the Constructor
        this.plantName = plantName;
        this.plantAge = plantAge;
    }


    // Then Implementing getters and setter , which another word for those is encapsulation.
    public void setPlantName(String plantName){
        this.plantName = plantName;
    }
    public void setPlantAge(int plantAge){
        this.plantAge = plantAge;
    }

    public String getPlantName(){
        return this.plantName;
    }
    public int getPlantAge(){
        return this.plantAge;
    }

    // create a toString() method
    public String toString(){
        return    getPlantName()+ " "+getPlantAge();
    }

    // create equals method

    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof Plants)) return false;

        Plants other = (Plants) obj;

        return this.plantAge == other.plantAge &&
                this.plantName.equalsIgnoreCase(other.plantName);


    }









    }


