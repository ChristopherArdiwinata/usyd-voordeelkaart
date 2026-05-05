package com.modiface.mfemakeupkit.data;

/* JADX INFO: loaded from: classes4.dex */
public class MFEMakeupRenderingParameters {
    public final boolean applyFaceChartEffect;
    public final boolean showDebugPoints;

    public MFEMakeupRenderingParameters(boolean z11, boolean z12) {
        this.showDebugPoints = z11;
        this.applyFaceChartEffect = z12;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MFEMakeupRenderingParameters m61clone() {
        return new MFEMakeupRenderingParameters(this.showDebugPoints, this.applyFaceChartEffect);
    }

    public MFEMakeupRenderingParameters(boolean z11) {
        this(z11, false);
    }
}
