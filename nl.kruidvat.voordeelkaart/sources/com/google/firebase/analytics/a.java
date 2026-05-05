package com.google.firebase.analytics;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.u3;
import java.util.List;
import java.util.Map;
import mr.z;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u3 f18955a;

    a(u3 u3Var) {
        this.f18955a = u3Var;
    }

    @Override // mr.z
    public final void a(String str, String str2, Bundle bundle) {
        this.f18955a.u(str, str2, bundle);
    }

    @Override // mr.z
    public final void b(Bundle bundle) {
        this.f18955a.w(bundle);
    }

    @Override // mr.z
    public final String c() {
        return this.f18955a.b();
    }

    @Override // mr.z
    public final String d() {
        return this.f18955a.a();
    }

    @Override // mr.z
    public final void e(String str) {
        this.f18955a.E(str);
    }

    @Override // mr.z
    public final void f(String str) {
        this.f18955a.D(str);
    }

    @Override // mr.z
    public final int g(String str) {
        return this.f18955a.e(str);
    }

    @Override // mr.z
    public final Map h(String str, String str2, boolean z11) {
        return this.f18955a.c(str, str2, z11);
    }

    @Override // mr.z
    public final void i(String str, String str2, Bundle bundle) {
        this.f18955a.x(str, str2, bundle);
    }

    @Override // mr.z
    public final String j() {
        return this.f18955a.H();
    }

    @Override // mr.z
    public final List k(String str, String str2) {
        return this.f18955a.y(str, str2);
    }

    @Override // mr.z
    public final long m() {
        return this.f18955a.I();
    }

    @Override // mr.z
    public final String v() {
        return this.f18955a.G();
    }
}
