package de.ollie.carp.vtt.swing.component.edit.battlemap;

import static de.ollie.carp.vtt.swing.SwingConstants.HGAP;
import static de.ollie.carp.vtt.swing.SwingConstants.VGAP;

import de.ollie.carp.vtt.core.service.model.BattleMap;
import de.ollie.carp.vtt.core.service.model.BattleMapImpl;
import de.ollie.carp.vtt.core.shared.model.OwnerProvider;
import de.ollie.carp.vtt.swing.UserContext;
import de.ollie.carp.vtt.swing.component.FileUploadField;
import de.ollie.carp.vtt.swing.component.ItemProvider;
import de.ollie.carp.vtt.swing.component.edit.AbstractEditPanel;
import java.awt.GridLayout;
import java.util.Map;
import java.util.UUID;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JTextField;
import lombok.Generated;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
public class BattleMapEditJPanel extends AbstractEditPanel<BattleMap> {

	private JTextField textFieldName;
	private FileUploadField uploadFieldImageContent;
	private JCheckBox checkBoxPublic;

	public BattleMapEditJPanel(BattleMap toEdit, Map<String, ItemProvider<?>> itemProviders) {
		super(toEdit, itemProviders);
		prepare();
	}

	@Override
	protected JPanel createLabelPanel(BattleMap toEdit) {
		return UserContext.isManagePublicRightSet()
			? createLabelSubPanel("Name:", "Image Content:", "Public:")
			: createLabelSubPanel("Name:", "Image Content:");
	}

	@Override
	protected JPanel createComponentPanel(BattleMap toEdit, Map<String, ItemProvider<?>> itemProviders) {
		JPanel p = new JPanel(new GridLayout(UserContext.isManagePublicRightSet() ? 2 + 1 : 2, 1, HGAP, VGAP));
		textFieldName = new JTextField(toEdit.getName(), 40);
		p.add(textFieldName);
		uploadFieldImageContent =
			new FileUploadField(toEdit.getImageContent() != null ? toEdit.getImageContent().length : -1);
		p.add(uploadFieldImageContent);
		checkBoxPublic = new JCheckBox();
		if (UserContext.isManagePublicRightSet()) {
			checkBoxPublic = new JCheckBox();
			checkBoxPublic.setSelected(toEdit.getOwner() == null);
			p.add(checkBoxPublic);
		}
		return p;
	}

	@Override
	public BattleMap getCurrentContent() {
		BattleMap model = new BattleMapImpl();
		model.setId(toEdit.getId());
		model.setName(textFieldName.getText());
		model.setImageContent(
			uploadFieldImageContent.hasContent() ? uploadFieldImageContent.getContent() : toEdit.getImageContent()
		);
		model.setOwner(
			UserContext.isManagePublicRightSet() && checkBoxPublic.isSelected() ? null : UserContext.getUserId()
		);
		return model;
	}
}
