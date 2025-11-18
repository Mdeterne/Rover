package mars_rover;

import java.util.Objects;

public record Coordonate (int x,int y){

	public Coordonate{
		Objects.requireNonNull(x);
		Objects.requireNonNull(y);
	}
}
