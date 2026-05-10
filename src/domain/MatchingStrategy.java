package domain;

public interface MatchingStrategy {
    JobMatch match(UserProfile userprofile, Vacancy vacancy);
}
