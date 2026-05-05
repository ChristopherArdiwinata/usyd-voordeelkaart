package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ d6 f15880e;

    public a6(d6 d6Var, String str, long j11) {
        Objects.requireNonNull(d6Var);
        this.f15880e = d6Var;
        kq.q.f(str);
        this.f15876a = str;
        this.f15877b = j11;
    }

    public final long a() {
        if (!this.f15878c) {
            this.f15878c = true;
            d6 d6Var = this.f15880e;
            this.f15879d = d6Var.p().getLong(this.f15876a, this.f15877b);
        }
        return this.f15879d;
    }

    public final void b(long j11) {
        SharedPreferences.Editor editorEdit = this.f15880e.p().edit();
        editorEdit.putLong(this.f15876a, j11);
        editorEdit.apply();
        this.f15879d = j11;
    }
}
