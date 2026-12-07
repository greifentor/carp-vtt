package de.ollie.carp.vtt.restserver.core.service.model;

import java.util.UUID;
import lombok.Data;
import lombok.Generated;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Data
@Generated
public class DndTokenMapDataImpl implements DndTokenMapData {

	private int currentHitPoints;
	private int deathSavingThrowsFail;
	private int deathSavingThrowsSuccess;
	private UUID id;
	private int temporaryHitPoints;
}
