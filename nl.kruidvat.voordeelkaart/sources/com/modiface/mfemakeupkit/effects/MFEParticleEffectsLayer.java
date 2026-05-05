package com.modiface.mfemakeupkit.effects;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class MFEParticleEffectsLayer extends MFEMakeupLayer implements Cloneable {
    public String effectJSONPath;
    public Style style;

    public enum Style {
        None,
        Bubbles,
        Hearts,
        Stars,
        Custom
    }

    public MFEParticleEffectsLayer(Style style) {
        this.style = style;
        this.effectJSONPath = "";
    }

    @Override // com.modiface.mfemakeupkit.effects.MFEMakeupLayer
    @NonNull
    /* JADX INFO: renamed from: clone */
    public MFEParticleEffectsLayer mo63clone() {
        MFEParticleEffectsLayer mFEParticleEffectsLayer = new MFEParticleEffectsLayer(this.style);
        copyBasePropertiesToOther(mFEParticleEffectsLayer);
        mFEParticleEffectsLayer.effectJSONPath = this.effectJSONPath;
        return mFEParticleEffectsLayer;
    }

    public MFEParticleEffectsLayer(String str) {
        this.style = Style.Custom;
        this.effectJSONPath = str;
    }
}
