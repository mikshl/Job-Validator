package domain;

import java.util.UUID;

public class VacancyId {
    private UUID value;

    public VacancyId(UUID value){
        this.value = value;
    }

    public static VacancyId newId(){
        return new VacancyId(UUID.randomUUID());
    }
}
