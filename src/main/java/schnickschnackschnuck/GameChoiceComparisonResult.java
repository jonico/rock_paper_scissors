package schnickschnackschnuck;

public enum GameChoiceComparisonResult {
	win, lose, tie, unknown;

	public GameChoiceComparisonResult negate() {
		return switch (this) {
		case win -> lose;
		case lose -> win;
		case tie -> tie;
		case unknown -> unknown;
		default -> unknown;
		};
	}
}
