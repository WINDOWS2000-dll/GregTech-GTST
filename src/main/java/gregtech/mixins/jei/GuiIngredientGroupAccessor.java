package gregtech.mixins.jei;

import mezz.jei.gui.ingredients.GuiIngredientGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import it.unimi.dsi.fastutil.ints.IntSet;

@Mixin(value = GuiIngredientGroup.class, remap = false)
public interface GuiIngredientGroupAccessor {

    // HEI's inputSlots field is an IntSet (FastUtil), unlike upstream JEI's boxed Set<Integer>.
    @Accessor(value = "inputSlots")
    IntSet getInputSlotIndexes();
}
