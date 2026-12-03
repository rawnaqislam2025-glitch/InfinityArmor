package net.example.infinityarmor;

import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;

/**
 * 1.16.5 Yarn biped armor overlay.
 *
 * Yarn 1.16.5+build.10 names the biped model parts:
 * head, hat, body, leftArm, rightArm, leftLeg, and rightLeg.
 * The armor chest shell is attached to body; hat is not needed here.
 */
public class InfinityArmorModel<T extends LivingEntity> extends BipedEntityModel<T> {

    private final boolean bootsOnly;

    public InfinityArmorModel() {
        this(false);
    }

    /**
     * @param bootsOnly true creates only the boot shell; false creates the
     *                  helmet, chest, arms, and leggings shells.
     */
    public InfinityArmorModel(boolean bootsOnly) {
        super(0.0F);
        this.bootsOnly = bootsOnly;

        // Head shell and crest.
        this.head.setTextureOffset(0, 0)
                .addCuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.65F);
        this.head.setTextureOffset(24, 0)
                .addCuboid(-1.0F, -9.0F, -1.0F, 2.0F, 1.0F, 2.0F, 0.0F);
        // Side fins are attached to the head, so they follow head rotation.
        this.head.setTextureOffset(0, 0)
                .addCuboid(-5.0F, -5.0F, -1.0F, 1.0F, 2.0F, 2.0F, 0.0F);
        this.head.setTextureOffset(0, 0)
                .addCuboid(4.0F, -5.0F, -1.0F, 1.0F, 2.0F, 2.0F, 0.0F);

        // Chestplate shell (+0.65F), attached to the 1.16.5 Yarn body part.
        this.body.setTextureOffset(16, 16)
                .addCuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 0.65F);

        // Shoulder caps and arm shells. Attached directly to rotating arm pivots.
        this.rightArm.setTextureOffset(40, 16)
                .addCuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.65F);
        this.leftArm.setTextureOffset(40, 16)
                .addCuboid(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.65F);
        this.rightArm.setTextureOffset(40, 16)
                .addCuboid(-3.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, 0.75F);
        this.leftArm.setTextureOffset(40, 16)
                .addCuboid(-1.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, 0.75F);

        if (bootsOnly) {
            // Boot shells are in a dedicated model instance so they do not
            // render together with the leggings shell.
            this.rightLeg.setTextureOffset(0, 16)
                    .addCuboid(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, 0.65F);
            this.leftLeg.setTextureOffset(0, 16)
                    .addCuboid(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, 0.65F);
        } else {
            // Legging shells (+0.25F).
            this.rightLeg.setTextureOffset(0, 16)
                    .addCuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.25F);
            this.leftLeg.setTextureOffset(0, 16)
                    .addCuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.25F);
        }
    }

    /**
     * Restricts rendering to the armor region associated with the equipped slot.
     * The vanilla part pivots remain intact, preserving head turns, arm swings,
     * walking, riding, and sneaking pose synchronization.
     */
    public void setSlotVisibility(EquipmentSlot slot) {
        this.setVisible(false);

        switch (slot) {
            case HEAD:
                this.head.visible = true;
                break;
            case CHEST:
                this.body.visible = true;
                this.leftArm.visible = true;
                this.rightArm.visible = true;
                break;
            case LEGS:
                this.body.visible = true;
                this.leftLeg.visible = true;
                this.rightLeg.visible = true;
                break;
            case FEET:
                this.leftLeg.visible = true;
                this.rightLeg.visible = true;
                break;
            default:
                break;
        }
    }
}
