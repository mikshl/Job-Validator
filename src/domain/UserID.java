package domain;

import java.util.UUID;

public class UserID {
    private UUID value;

    public UserID(UUID value){
        this.value = value;
    }

    public static UserID newId(){
        return new UserID(UUID.randomUUID());
    }

}
