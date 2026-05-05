package com.modiface.mfemakeupkit.effects;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class MFEMakeupLipLayer extends MFEMakeupLayer implements Cloneable {
    public float blurFactor;
    public float blurFactorInnerBottom;
    public float blurFactorInnerTop;
    public Placement placement;
    public Style style;

    public enum Placement {
        Full,
        InnerHorizontal,
        OuterHorizontal,
        InnerVertical,
        OuterVertical;

        private static String[] getEnumNames() {
            Placement[] placementArrValues = values();
            String[] strArr = new String[placementArrValues.length];
            for (int i11 = 0; i11 < placementArrValues.length; i11++) {
                strArr[i11] = placementArrValues[i11].name();
            }
            return strArr;
        }
    }

    public enum Style {
        Default,
        Brilliant,
        Metallic;

        private static String[] getEnumNames() {
            Style[] styleArrValues = values();
            String[] strArr = new String[styleArrValues.length];
            for (int i11 = 0; i11 < styleArrValues.length; i11++) {
                strArr[i11] = styleArrValues[i11].name();
            }
            return strArr;
        }
    }

    public MFEMakeupLipLayer() {
        this.blurFactor = 0.7f;
        this.blurFactorInnerTop = 0.7f;
        this.blurFactorInnerBottom = 0.7f;
        this.style = Style.Default;
        this.placement = Placement.Full;
    }

    @Override // com.modiface.mfemakeupkit.effects.MFEMakeupLayer
    @NonNull
    /* JADX INFO: renamed from: clone */
    public MFEMakeupLipLayer mo63clone() {
        MFEMakeupLipLayer mFEMakeupLipLayer = new MFEMakeupLipLayer();
        copyBasePropertiesToOther(mFEMakeupLipLayer);
        mFEMakeupLipLayer.blurFactor = this.blurFactor;
        mFEMakeupLipLayer.blurFactorInnerTop = this.blurFactorInnerTop;
        mFEMakeupLipLayer.blurFactorInnerBottom = this.blurFactorInnerBottom;
        mFEMakeupLipLayer.style = this.style;
        mFEMakeupLipLayer.placement = this.placement;
        return mFEMakeupLipLayer;
    }

    public MFEMakeupLipLayer(MFEMakeupProduct mFEMakeupProduct, Style style) {
        super(mFEMakeupProduct);
        this.blurFactor = 0.7f;
        this.blurFactorInnerTop = 0.7f;
        this.blurFactorInnerBottom = 0.7f;
        Style style2 = Style.Default;
        this.style = style2;
        this.placement = Placement.Full;
        this.style = style == null ? style2 : style;
    }
}
