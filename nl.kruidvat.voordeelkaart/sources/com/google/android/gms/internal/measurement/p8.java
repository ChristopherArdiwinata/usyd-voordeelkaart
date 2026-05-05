package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f2.l1 f15598a;

    p8(f2.l1 l1Var) {
        this.f15598a = l1Var;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        f2.l1 l1Var = uri != null ? (f2.l1) this.f15598a.get(uri.toString()) : null;
        if (l1Var == null) {
            return null;
        }
        return (String) l1Var.get("".concat(str3));
    }
}
