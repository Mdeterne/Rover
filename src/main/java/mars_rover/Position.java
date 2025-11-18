package mars_rover;

import java.util.Objects;

public record Position (Coordonate coordonate, boolean obstacle){

	
	public Position{
		Objects.requireNonNull(coordonate);
		Objects.requireNonNull(obstacle);
	}
}
