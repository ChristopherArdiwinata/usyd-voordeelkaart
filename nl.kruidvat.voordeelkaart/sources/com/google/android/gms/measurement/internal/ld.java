package com.google.android.gms.measurement.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ld {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.gms.internal.measurement.z6 f16378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List f16379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List f16380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f16381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ pd f16382e;

    /* synthetic */ ld(pd pdVar, byte[] bArr) {
        Objects.requireNonNull(pdVar);
        this.f16382e = pdVar;
    }

    private static final long b(com.google.android.gms.internal.measurement.n6 n6Var) {
        return ((n6Var.J() / 1000) / 60) / 60;
    }

    public final boolean a(long j11, com.google.android.gms.internal.measurement.n6 n6Var) {
        kq.q.l(n6Var);
        if (this.f16380c == null) {
            this.f16380c = new ArrayList();
        }
        if (this.f16379b == null) {
            this.f16379b = new ArrayList();
        }
        if (!this.f16380c.isEmpty() && b((com.google.android.gms.internal.measurement.n6) this.f16380c.get(0)) != b(n6Var)) {
            return false;
        }
        long jA = this.f16381d + ((long) n6Var.a());
        pd pdVar = this.f16382e;
        if (!pdVar.B0().H(null, c5.f15989e1)) {
            pdVar.B0();
            if (jA >= m.o()) {
                return false;
            }
        } else if (!this.f16380c.isEmpty()) {
            pdVar.B0();
            if (jA >= m.o()) {
                return false;
            }
        }
        this.f16381d = jA;
        this.f16380c.add(n6Var);
        this.f16379b.add(Long.valueOf(j11));
        int size = this.f16380c.size();
        pdVar.B0();
        return size < Math.max(1, ((Integer) c5.f16005k.b(null)).intValue());
    }
}
