package de.ollie.carp.vtt.swing.component.edit.token;

import de.ollie.carp.vtt.core.service.model.Token;
import de.ollie.carp.vtt.swing.UserContext;
import de.ollie.carp.vtt.swing.component.EditDialogComponentFactory;
import de.ollie.carp.vtt.swing.component.ItemProvider;
import de.ollie.carp.vtt.swing.component.edit.AbstractEditJInternalFrame;
import java.util.Map;
import java.util.UUID;
import javax.swing.JDesktopPane;
import javax.swing.JPanel;
import lombok.Generated;
import lombok.Getter;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
public class TokenEditJInternalFrame extends AbstractEditJInternalFrame<Token> {

	@Getter
	private boolean newObject;

	public TokenEditJInternalFrame(
		Token toEdit,
		EditDialogComponentFactory editDialogComponentFactory,
		Observer<Token> observer,
		JDesktopPane desktopPane,
		boolean newObject
	) {
		super(desktopPane, "Token", toEdit, editDialogComponentFactory, observer, Map.of());
		this.newObject = newObject;
		prepare();
	}

	@Override
	protected JPanel createEditorPanel(Token toEdit, Map<String, ItemProvider<?>> itemProviders) {
		editPanel = new TokenEditJPanel(toEdit, itemProviders);
		return editPanel;
	}

	@Override
	protected boolean isEditable() {
		return (
			UserContext.isManagePublicRightSet() ||
			(
				(UserContext.getUserId().equals(getToEdit().getOwner()) || isNewObject()) &&
				UserContext.isManagePrivateRightSet()
			)
		);
	}
}
