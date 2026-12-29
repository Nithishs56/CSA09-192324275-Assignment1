package model;

public interface QueueEligible {
    int calculatePriority();
    default boolean urgent() { return calculatePriority() == 0; }
}
