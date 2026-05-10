package domain;

import java.util.Set;

public class Vacancy {
    private final VacancyId vacancyId;
    private final String name;
    private final String company;
    private final Set<String> tags;
    private final Experience requeredExperience;


    public Vacancy(VacancyId vacancyId, String name, String company, Set<String> tags, Experience requeredExperience) {
        this.vacancyId = vacancyId;
        this.name = name;
        this.company = company;
        this.tags = tags;
        this.requeredExperience = requeredExperience;
    }


    public boolean requaredSkill(String skill){
        return tags.contains(skill);
    }

    public Experience requeredExperience(){
        return requeredExperience;
    }

    public VacancyId id(){
        return vacancyId;
    }

}
