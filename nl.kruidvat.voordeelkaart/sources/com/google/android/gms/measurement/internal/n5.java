package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f16426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ p5 f16427d;

    n5(p5 p5Var, int i11, boolean z11, boolean z12) {
        Objects.requireNonNull(p5Var);
        this.f16427d = p5Var;
        this.f16424a = i11;
        this.f16425b = z11;
        this.f16426c = z12;
    }

    public final void a(String str) {
        this.f16427d.y(this.f16424a, this.f16425b, this.f16426c, str, null, null, null);
    }

    public final void b(String str, Object obj) {
        this.f16427d.y(this.f16424a, this.f16425b, this.f16426c, str, obj, null, null);
    }

    public final void c(String str, Object obj, Object obj2) {
        this.f16427d.y(this.f16424a, this.f16425b, this.f16426c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f16427d.y(this.f16424a, this.f16425b, this.f16426c, str, obj, obj2, obj3);
    }
}
