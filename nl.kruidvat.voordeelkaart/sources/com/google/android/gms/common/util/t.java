package com.google.android.gms.common.util;

import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t {
    public static boolean a() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
