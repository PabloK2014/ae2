/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2013 - 2014, AlgorithmX2, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.container.implementations;

import appeng.api.implementations.IUpgradeableHost;
import appeng.container.slot.SlotFakeTypeOnly;
import appeng.parts.automation.PartExportBus;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.items.IItemHandler;

public class ContainerExportBus extends ContainerUpgradeable {

    public ContainerExportBus(final InventoryPlayer ip, final PartExportBus te) {
        super(ip, te);
    }

    @Override
    protected void setupConfig() {
        this.setupUpgrades();

        final IItemHandler inv = this.getUpgradeable().getInventoryByName("config");

        // Добавляем 36 слотов в сетке 4x9 (4 ряда по 9 слотов)
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 9; col++) {
                int slotIndex = row * 9 + col;
                int slotX = 8 + col * 18;  // начальная координата x + смещение
                int slotY = 40 + row * 18; // начальная координата y + смещение
                this.addSlotToContainer(new SlotFakeTypeOnly(inv, slotIndex, slotX, slotY));
            }
        }
    }

    @Override
    public boolean isSlotEnabled(final int idx) {
        // Все 36 слотов включены
        return idx < 36;
    }
}