package com.rivalrebels.common.core;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.storage.WorldSavedData;

public class RRSaveState extends WorldSavedData {
    public RRSaveState(String name) {
        super(name);
        //TODO Auto-generated constructor stub
    }

    public void write_round() {


    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        // TODO Auto-generated method stub
        
        throw new UnsupportedOperationException("Unimplemented method 'readFromNBT'");

        //Load round data
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        // TODO Auto-generated method stub
        // If there is a round currently happening, save into nbt
        throw new UnsupportedOperationException("Unimplemented method 'writeToNBT'");
    }
}
