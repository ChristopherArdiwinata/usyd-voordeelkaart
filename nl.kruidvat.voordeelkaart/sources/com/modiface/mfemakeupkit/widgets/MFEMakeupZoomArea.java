package com.modiface.mfemakeupkit.widgets;

/* JADX INFO: loaded from: classes4.dex */
public enum MFEMakeupZoomArea {
    None,
    LeftEye,
    RightEye,
    LeftCheek,
    RightCheek,
    Lips,
    LeftBrow,
    RightBrow;

    public static String[] getEnumNames() {
        MFEMakeupZoomArea[] mFEMakeupZoomAreaArrValues = values();
        String[] strArr = new String[mFEMakeupZoomAreaArrValues.length];
        for (int i11 = 0; i11 < mFEMakeupZoomAreaArrValues.length; i11++) {
            strArr[i11] = mFEMakeupZoomAreaArrValues[i11].name();
        }
        return strArr;
    }
}
