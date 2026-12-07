package de.ollie.carp.vtt.restserver.core.service.model;

import de.ollie.carp.vtt.core.shared.model.OwnerProvider;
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
public class PartyImpl implements Party {

	private UUID id;
	private String name;
	private UUID owner;
	private RuleSystem ruleSystem;
}
