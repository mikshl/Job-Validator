package domain;

import java.util.Set;

public class UserProfile {
    private final UserID  userID;
    private final String name;
    private final Set<String> skills;
    private final Experience experience;

    public UserProfile(UserID userID, String name, Set<String> skills, Experience experience) {
        this.userID = userID;
        this.name = name;
        this.skills = skills;
        this.experience = experience;
    }

    public long countSkillOverlapWith(final Vacancy vacancy){
        return skills.stream()
                .filter(vacancy::requaredSkill)
                .count();
    }

    public boolean hasEnoughExperience(final Vacancy vacancy){
        return experience.isSufficient(vacancy.requeredExperience());
    }

    public UserID id(){
        return userID;
    }

}
