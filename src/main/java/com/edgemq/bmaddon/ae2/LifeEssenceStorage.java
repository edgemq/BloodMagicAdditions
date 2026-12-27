package com.edgemq.bmaddon.ae2;

/** Implemented by AE2 cell inventories through a mixin to recognize this addon's Life Essence cells. */
public interface LifeEssenceStorage {
    boolean bmaddon$isLifeEssenceCell();
}
