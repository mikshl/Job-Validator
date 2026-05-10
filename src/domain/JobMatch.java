package domain;

public class JobMatch {
    private final UserID userID;
    private final VacancyId vacancyId;
    private final double score;

    public JobMatch(UserID userID, VacancyId vacancyId, double score) {
        this.userID = userID;
        this.vacancyId = vacancyId;
        this.score = score;
    }
}
