package com.google.android.gms.measurement;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.internal.w6;
import com.google.android.gms.measurement.internal.w9;
import java.util.List;
import java.util.Map;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w6 f15860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w9 f15861b;

    public a(@NonNull w6 w6Var) {
        super(null);
        q.l(w6Var);
        this.f15860a = w6Var;
        this.f15861b = w6Var.B();
    }

    @Override // mr.z
    public final void a(String str, String str2, Bundle bundle) {
        this.f15861b.p(str, str2, bundle);
    }

    @Override // mr.z
    public final void b(Bundle bundle) {
        this.f15861b.M(bundle);
    }

    @Override // mr.z
    public final String c() {
        return this.f15861b.R();
    }

    @Override // mr.z
    public final String d() {
        return this.f15861b.Q();
    }

    @Override // mr.z
    public final void e(String str) {
        w6 w6Var = this.f15860a;
        w6Var.M().j(str, w6Var.e().c());
    }

    @Override // mr.z
    public final void f(String str) {
        w6 w6Var = this.f15860a;
        w6Var.M().i(str, w6Var.e().c());
    }

    @Override // mr.z
    public final int g(String str) {
        this.f15861b.L(str);
        return 25;
    }

    @Override // mr.z
    public final Map h(String str, String str2, boolean z11) {
        return this.f15861b.C(str, str2, z11);
    }

    @Override // mr.z
    public final void i(String str, String str2, Bundle bundle) {
        this.f15860a.B().O(str, str2, bundle);
    }

    @Override // mr.z
    public final String j() {
        return this.f15861b.D();
    }

    @Override // mr.z
    public final List k(String str, String str2) {
        return this.f15861b.P(str, str2);
    }

    @Override // mr.z
    public final long m() {
        return this.f15860a.C().p0();
    }

    @Override // mr.z
    public final String v() {
        return this.f15861b.S();
    }
}
