package cs.akjan.rvdemo1;

public class Country {

    private String name;
    private String capital;
    private  String Population;

    public Country(String name, String capital, String population) {
        this.name = name;
        this.capital = capital;
        Population = population;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPopulation() {
        return Population;
    }

    public void setPopulation(String population) {
        Population = population;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }
}
