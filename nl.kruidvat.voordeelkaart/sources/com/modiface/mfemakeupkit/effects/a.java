package com.modiface.mfemakeupkit.effects;

import androidx.annotation.NonNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public class a extends MFEMakeupLayer implements Cloneable {
    public String jsonPath;

    a() {
        this.jsonPath = null;
    }

    a(MFEMakeupProduct mFEMakeupProduct) {
        super(mFEMakeupProduct);
        this.jsonPath = null;
    }

    @Override // com.modiface.mfemakeupkit.effects.MFEMakeupLayer
    @NonNull
    /* JADX INFO: renamed from: clone */
    public a mo63clone() {
        a aVar = new a();
        copyBasePropertiesToOther(aVar);
        aVar.jsonPath = this.jsonPath;
        return aVar;
    }
}
