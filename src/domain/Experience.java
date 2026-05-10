package domain;

public enum Experience {
    JUNIOR(0,1),
    MIDDLE(2,4),
    SENIOR(5,10),
    PRINCIPAL(10,20);

    int minYear;
    int maxYear;

    Experience(int minYear, int maxYear){
        this.minYear = minYear;
        this.maxYear = maxYear;
    }

    public static Experience fromYear(int year){
        for (Experience experience :values()){
            if (year >= experience.minYear && year<= experience.maxYear)
                return experience;
        }
        throw new IllegalStateException("Invalid year: "+year);
    }

    public boolean isSufficient(Experience experience){
        return this.minYear<=experience.minYear;
    }

}


