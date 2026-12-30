public interface Q8_QueueEligible {
    int getPriority();
    default boolean isHighPriority() {
        return getPriority() <= 2;
    }
}
