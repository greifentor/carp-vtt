package de.ollie.carp.vtt.restserver.persistence.jpa.dbo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.Data;
import lombok.Generated;
import lombok.ToString.Exclude;
import lombok.experimental.Accessors;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Accessors(chain = true)
@Data
@Generated
@Entity(name = "TokenDbo")
@Table(name = "TOKEN")
public class TokenDbo {

	@Id
	@Column(name = "ID", nullable = false)
	private UUID id;

	@Exclude
	@Column(name = "IMAGE", nullable = true)
	private byte[] image;

	@Column(name = "NAME", nullable = false)
	private String name;

	@Column(name = "OWNER", nullable = true)
	private UUID owner;

	@Enumerated(EnumType.STRING)
	@Column(name = "TOKEN_SIZE", nullable = true)
	private TokenSizeDbo tokenSize;
}
