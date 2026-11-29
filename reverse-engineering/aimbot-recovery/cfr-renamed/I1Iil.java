/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 */
package dev.virel.obf;

import dev.virel.obf.iIi1;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(value=EnvType.CLIENT)
public final class I1Iil<E extends Enum<E>>
extends iIi1<E> {
    private final /* synthetic */ Class<E> lIII11;

    public /* synthetic */ I1Iil(String string, Class<E> clazz, E e) {
        super(string, e);
        this.lIII11 = clazz;
    }
}
