package de.ollie.carp.vtt.swing.component.edit.battlemap;

import de.ollie.carp.vtt.core.service.model.BattleMap;
import de.ollie.carp.vtt.swing.UserContext;
import de.ollie.carp.vtt.swing.component.EditDialogComponentFactory;
import de.ollie.carp.vtt.swing.component.ItemProvider;
import de.ollie.carp.vtt.swing.component.edit.AbstractEditJInternalFrame;
import java.util.Map;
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
public class BattleMapEditJInternalFrame extends AbstractEditJInternalFrame<BattleMap> {

	@Getter
	private boolean newObject;

	public BattleMapEditJInternalFrame(
		BattleMap toEdit,
		EditDialogComponentFactory editDialogComponentFactory,
		Observer<BattleMap> observer,
		JDesktopPane desktopPane,
		boolean newObject
	) {
		super(desktopPane, "Battle Map", toEdit, editDialogComponentFactory, observer, Map.of());
		this.newObject = newObject;
		prepare();
	}

	@Override
	protected JPanel createEditorPanel(BattleMap toEdit, Map<String, ItemProvider<?>> itemProviders) {
		editPanel = new BattleMapEditJPanel(toEdit, itemProviders);
		return editPanel;
	}

	@Override
	protected boolean isEditable() {
		System.out.println(
			"pub:" +
			UserContext.isManagePublicRightSet() +
			"\npri:" +
			UserContext.isManagePrivateRightSet() +
			"\nuid:" +
			UserContext.getUserId() +
			"\nteo:" +
			getToEdit().getOwner() +
			"\nino:" +
			isNewObject()
		);
		return (
			UserContext.isManagePublicRightSet() ||
			(
				(UserContext.getUserId().equals(getToEdit().getOwner()) || isNewObject()) &&
				UserContext.isManagePrivateRightSet()
			)
		);
	}
}
