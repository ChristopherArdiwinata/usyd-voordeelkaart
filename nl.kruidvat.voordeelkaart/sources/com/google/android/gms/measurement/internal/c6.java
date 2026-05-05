package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ d6 f16042d;

    public c6(d6 d6Var, String str, String str2) {
        Objects.requireNonNull(d6Var);
        this.f16042d = d6Var;
        kq.q.f(str);
        this.f16039a = str;
    }

    public final String a() {
        if (!this.f16040b) {
            this.f16040b = true;
            d6 d6Var = this.f16042d;
            this.f16041c = d6Var.p().getString(this.f16039a, null);
        }
        return this.f16041c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f16042d.p().edit();
        editorEdit.putString(this.f16039a, str);
        editorEdit.apply();
        this.f16041c = str;
    }
}
