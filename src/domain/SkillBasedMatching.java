package domain;

public class SkillBasedMatching implements MatchingStrategy{
    @Override
    public JobMatch match(UserProfile userprofile, Vacancy vacancy) {
        long overlap = userprofile.countSkillOverlapWith(vacancy);
        double score = userprofile.hasEnoughExperience(vacancy)
                ? overlap
                : overlap / 2.0;
        return new JobMatch(userprofile.id(), vacancy.id(), score);
    }
}
