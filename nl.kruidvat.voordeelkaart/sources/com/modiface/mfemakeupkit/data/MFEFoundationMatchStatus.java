package com.modiface.mfemakeupkit.data;

/* JADX INFO: loaded from: classes4.dex */
public enum MFEFoundationMatchStatus {
    Matched,
    Mismatched,
    Unavailable;

    private static String[] getEnumNames() {
        MFEFoundationMatchStatus[] mFEFoundationMatchStatusArrValues = values();
        String[] strArr = new String[mFEFoundationMatchStatusArrValues.length];
        for (int i11 = 0; i11 < mFEFoundationMatchStatusArrValues.length; i11++) {
            strArr[i11] = mFEFoundationMatchStatusArrValues[i11].name();
        }
        return strArr;
    }
}
