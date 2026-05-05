package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a9 implements xd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w9 f15887a;

    a9(w9 w9Var) {
        Objects.requireNonNull(w9Var);
        this.f15887a = w9Var;
    }

    @Override // com.google.android.gms.measurement.internal.xd
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f15887a.p("auto", "_err", bundle);
        } else {
            this.f15887a.w("auto", "_err", bundle, str);
        }
    }
}
