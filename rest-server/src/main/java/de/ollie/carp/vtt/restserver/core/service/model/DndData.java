package de.ollie.carp.vtt.restserver.core.service.model;

import java.util.UUID;
import lombok.Data;
import lombok.Generated;
import lombok.experimental.Accessors;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Deprecated
@Accessors(chain = true)
@Data
@Generated
public class DndData {

	private UUID id;
	private int currentHitPoints;
	private int maxHitPoints;
}
