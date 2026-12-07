package de.ollie.carp.vtt.restserver.core.service.model;

import java.util.UUID;
import lombok.Generated;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
public interface User {
	UUID getId();
	String getKey();
	String getRights();

	void setId(UUID id);
	void setKey(String key);
	void setRights(String rights);
}
