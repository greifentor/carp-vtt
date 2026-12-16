package de.ollie.carp.vtt.graphics.manager;

import de.ollie.carp.vtt.graphics.manager.model.TokenPaintManager;
import java.awt.Graphics2D;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class DefaultTokenPaintManager implements TokenPaintManager {

	@Override
	public void postPaint(Graphics2D graphics, int x, int y) {
		// NOP
	}

	@Override
	public void prePaint(Graphics2D graphics, int x, int y) {
		// NOP
	}

	public void decreaseHitPoints(int decrease) {
		// NOP
	}
}
