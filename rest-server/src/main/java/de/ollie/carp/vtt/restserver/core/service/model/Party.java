package de.ollie.carp.vtt.restserver.core.service.model;

import de.ollie.carp.vtt.core.shared.model.OwnerProvider;
import java.util.UUID;
import lombok.Generated;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
public interface Party extends OwnerProvider {
	UUID getId();
	String getName();
	UUID getOwner();
	RuleSystem getRuleSystem();

	void setId(UUID id);
	void setName(String name);
	void setOwner(UUID owner);
	void setRuleSystem(RuleSystem ruleSystem);
}
