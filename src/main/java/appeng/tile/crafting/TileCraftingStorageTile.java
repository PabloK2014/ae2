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

package appeng.tile.crafting;


import appeng.api.AEApi;
import appeng.api.definitions.IBlocks;
import appeng.block.crafting.BlockCraftingUnit;
import net.minecraft.item.ItemStack;

import java.util.Optional;


public class TileCraftingStorageTile extends TileCraftingTile {
    private static final int KILO_SCALAR = 1024;

    @Override
    protected ItemStack getItemFromTile(final Object obj) {
        final IBlocks blocks = AEApi.instance().definitions().blocks();
        final int storage = ((TileCraftingTile) obj).getStorageBytes() / KILO_SCALAR;
        final long storageLong = ((TileCraftingTile) obj).getStorageBytesLong();
        Optional<ItemStack> is;

        if (storageLong != 0) {
            is = blocks.craftingStorage2g().maybeStack(1);
        } else {
            switch (storage) {
                case 1:
                    is = blocks.craftingStorage1k().maybeStack(1);
                    break;
                case 4:
                    is = blocks.craftingStorage4k().maybeStack(1);
                    break;
                case 16:
                    is = blocks.craftingStorage16k().maybeStack(1);
                    break;
                case 64:
                    is = blocks.craftingStorage64k().maybeStack(1);
                    break;
                case 1024:
                    is = blocks.craftingStorage1m().maybeStack(1);
                    break;
                case 4096:
                    is = blocks.craftingStorage4m().maybeStack(1);
                    break;
                case 16384:
                    is = blocks.craftingStorage16m().maybeStack(1);
                    break;
                case 65536:
                    is = blocks.craftingStorage64m().maybeStack(1);
                    break;
                case 262144:
                    is = blocks.craftingStorage256m().maybeStack(1);
                    break;
                case 1048576:
                    is = blocks.craftingStorage1g().maybeStack(1);
                    break;
                default:
                    is = Optional.empty();
                    break;
            }
        }
        return is.orElseGet(() -> super.getItemFromTile(obj));
    }

    @Override
    public boolean isAccelerator() {
        return false;
    }

    @Override
    public boolean isStorage() {
        return true;
    }

    @Override
    public int getStorageBytes() {
        if (this.world == null || this.notLoaded() || this.isInvalid()) {
            return 0;
        }

        final BlockCraftingUnit unit = (BlockCraftingUnit) this.world.getBlockState(this.pos).getBlock();
        switch (unit.type) {
            default:
            case STORAGE_1K:
                return KILO_SCALAR;
            case STORAGE_4K:
                return 4 * KILO_SCALAR;
            case STORAGE_16K:
                return 16 * KILO_SCALAR;
            case STORAGE_64K:
                return 64 * KILO_SCALAR;
            case STORAGE_1MB:
                return 1024 * KILO_SCALAR;
            case STORAGE_4MB:
                return 4096 * KILO_SCALAR;
            case STORAGE_16MB:
                return 16384 * KILO_SCALAR;
            case STORAGE_64MB:
                return 65536 * KILO_SCALAR;
            case STORAGE_256MB:
                return 262144 * KILO_SCALAR;
            case STORAGE_1GB:
                return 1048576 * KILO_SCALAR;
            case STORAGE_2GB:
                return Integer.MAX_VALUE;
            case STORAGE_CREATIVE:
                return Integer.MAX_VALUE;
        }
    }

    @Override
    public long getStorageBytesLong() {
        if (this.world == null || this.notLoaded() || this.isInvalid()) {
            return 0;
        }

        final BlockCraftingUnit unit = (BlockCraftingUnit) this.world.getBlockState(this.pos).getBlock();
        if (unit.type != BlockCraftingUnit.CraftingUnitType.STORAGE_CREATIVE) {
            return 0;
        } else {
            return Long.MAX_VALUE;
        }
    }
}
