package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ d6 f16906e;

    public y5(d6 d6Var, String str, boolean z11) {
        Objects.requireNonNull(d6Var);
        this.f16906e = d6Var;
        kq.q.f(str);
        this.f16902a = str;
        this.f16903b = z11;
    }

    public final boolean a() {
        if (!this.f16904c) {
            this.f16904c = true;
            d6 d6Var = this.f16906e;
            this.f16905d = d6Var.p().getBoolean(this.f16902a, this.f16903b);
        }
        return this.f16905d;
    }

    public final void b(boolean z11) {
        SharedPreferences.Editor editorEdit = this.f16906e.p().edit();
        editorEdit.putBoolean(this.f16902a, z11);
        editorEdit.apply();
        this.f16905d = z11;
    }
}
