package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.cg;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n7 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g0 f16430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y7 f16432c;

    n7(y7 y7Var, g0 g0Var, String str) {
        this.f16430a = g0Var;
        this.f16431b = str;
        Objects.requireNonNull(y7Var);
        this.f16432c = y7Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        ba baVar;
        v5 v5VarJ0;
        byte[] bArr;
        pd pdVar;
        wd wdVar;
        pd pdVar2;
        v5 v5Var;
        w6 w6Var;
        com.google.android.gms.internal.measurement.y6 y6Var;
        Bundle bundle;
        String str;
        boolean z11;
        Object obj;
        com.google.android.gms.internal.measurement.u6 u6Var;
        c0 c0VarA;
        long j11;
        byte[] bArr2;
        y7 y7Var = this.f16432c;
        y7Var.y3().E();
        ba baVarJ0 = y7Var.y3().J0();
        baVarJ0.h();
        w6 w6Var2 = baVarJ0.f16952a;
        w6.q();
        g0 g0Var = this.f16430a;
        kq.q.l(g0Var);
        String str2 = this.f16431b;
        kq.q.f(str2);
        String str3 = g0Var.f16198a;
        if (!"_iap".equals(str3) && !"_iapx".equals(str3)) {
            baVarJ0.f16952a.a().v().c("Generating a payload for this event is not available. package_name, event_name", str2, str3);
            return null;
        }
        pd pdVar3 = baVarJ0.f16779b;
        com.google.android.gms.internal.measurement.u6 u6VarL = com.google.android.gms.internal.measurement.x6.L();
        pdVar3.F0().r0();
        try {
            v5VarJ0 = pdVar3.F0().J0(str2);
        } catch (Throwable th2) {
            th = th2;
            baVar = baVarJ0;
        }
        if (v5VarJ0 != null) {
            if (v5VarJ0.d()) {
                com.google.android.gms.internal.measurement.y6 y6VarK0 = com.google.android.gms.internal.measurement.z6.k0();
                y6VarK0.X(1);
                y6VarK0.x("android");
                if (!TextUtils.isEmpty(v5VarJ0.o0())) {
                    y6VarK0.H(v5VarJ0.o0());
                }
                if (!TextUtils.isEmpty(v5VarJ0.H0())) {
                    y6VarK0.F((String) kq.q.l(v5VarJ0.H0()));
                }
                if (!TextUtils.isEmpty(v5VarJ0.D0())) {
                    y6VarK0.J((String) kq.q.l(v5VarJ0.D0()));
                }
                if (v5VarJ0.F0() != -2147483648L) {
                    y6VarK0.G0((int) v5VarJ0.F0());
                }
                y6VarK0.K(v5VarJ0.J0());
                y6VarK0.O0(v5VarJ0.b());
                String strR0 = v5VarJ0.r0();
                if (!TextUtils.isEmpty(strR0)) {
                    y6VarK0.y0(strR0);
                }
                y6VarK0.Y0(v5VarJ0.X());
                d8 d8VarG = baVarJ0.f16779b.g(str2);
                y6VarK0.V(v5VarJ0.L0());
                if (w6Var2.g() && baVarJ0.f16952a.w().k(y6VarK0.G()) && d8VarG.o(mr.r.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                    y6VarK0.J0(null);
                }
                y6VarK0.R0(d8VarG.k());
                if (d8VarG.o(mr.r.AD_STORAGE) && v5VarJ0.P()) {
                    Pair pairM = pdVar3.L0().m(v5VarJ0.o0(), d8VarG);
                    if (v5VarJ0.P() && !TextUtils.isEmpty((CharSequence) pairM.first)) {
                        try {
                            y6VarK0.N(ba.m((String) pairM.first, Long.toString(g0Var.f16201d)));
                            Object obj2 = pairM.second;
                            if (obj2 != null) {
                                y6VarK0.Q(((Boolean) obj2).booleanValue());
                            }
                        } catch (SecurityException e11) {
                            baVarJ0.f16952a.a().v().b("Resettable device id encryption failed", e11.getMessage());
                            bArr = new byte[0];
                            pdVar = baVarJ0.f16779b;
                            pdVar.F0().t0();
                            return bArr;
                        }
                    }
                }
                w6 w6Var3 = baVarJ0.f16952a;
                w6Var3.K().l();
                y6VarK0.B(Build.MODEL);
                w6Var3.K().l();
                y6VarK0.z(Build.VERSION.RELEASE);
                y6VarK0.E((int) w6Var3.K().o());
                y6VarK0.D(w6Var3.K().p());
                try {
                    if (d8VarG.o(mr.r.ANALYTICS_STORAGE) && v5VarJ0.p0() != null) {
                        y6VarK0.T(ba.m((String) kq.q.l(v5VarJ0.p0()), Long.toString(g0Var.f16201d)));
                    }
                    if (!TextUtils.isEmpty(v5VarJ0.x0())) {
                        y6VarK0.E0((String) kq.q.l(v5VarJ0.x0()));
                    }
                    String strO0 = v5VarJ0.o0();
                    pd pdVar4 = baVarJ0.f16779b;
                    List listC0 = pdVar4.F0().C0(strO0);
                    Iterator it = listC0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            wdVar = null;
                            break;
                        }
                        wdVar = (wd) it.next();
                        if ("_lte".equals(wdVar.f16856c)) {
                            break;
                        }
                    }
                    if (wdVar == null || wdVar.f16858e == null) {
                        wd wdVar2 = new wd(strO0, "auto", "_lte", baVarJ0.f16952a.e().a(), 0L);
                        listC0.add(wdVar2);
                        pdVar4.F0().A0(wdVar2);
                    }
                    com.google.android.gms.internal.measurement.q7[] q7VarArr = new com.google.android.gms.internal.measurement.q7[listC0.size()];
                    for (int i11 = 0; i11 < listC0.size(); i11++) {
                        com.google.android.gms.internal.measurement.p7 p7VarP = com.google.android.gms.internal.measurement.q7.P();
                        p7VarP.w(((wd) listC0.get(i11)).f16856c);
                        p7VarP.v(((wd) listC0.get(i11)).f16857d);
                        pdVar4.K0().G(p7VarP, ((wd) listC0.get(i11)).f16858e);
                        q7VarArr[i11] = (com.google.android.gms.internal.measurement.q7) p7VarP.s();
                    }
                    y6VarK0.p1(Arrays.asList(q7VarArr));
                    pd pdVar5 = baVarJ0.f16779b;
                    pdVar5.n(v5VarJ0, y6VarK0);
                    pdVar5.o(v5VarJ0, y6VarK0);
                    q5 q5VarA = q5.a(g0Var);
                    w6 w6Var4 = baVarJ0.f16952a;
                    yd ydVarC = w6Var4.C();
                    Bundle bundle2 = q5VarA.f16552d;
                    ydVarC.w(bundle2, pdVar4.F0().G(str2));
                    w6Var4.C().u(q5VarA, w6Var4.w().w(str2));
                    bundle2.putLong("_c", 1L);
                    w6Var4.a().v().a("Marking in-app purchase as real-time");
                    bundle2.putLong("_r", 1L);
                    String str4 = g0Var.f16200c;
                    bundle2.putString("_o", str4);
                    if (w6Var4.C().P(y6VarK0.G(), v5VarJ0.l0())) {
                        w6Var4.C().A(bundle2, "_dbg", 1L);
                        w6Var4.C().A(bundle2, "_r", 1L);
                    }
                    u uVarF0 = pdVar4.F0();
                    String str5 = g0Var.f16198a;
                    c0 c0VarV0 = uVarF0.v0(str2, str5);
                    if (c0VarV0 == null) {
                        v5Var = v5VarJ0;
                        w6Var = w6Var4;
                        y6Var = y6VarK0;
                        pdVar2 = pdVar5;
                        obj = null;
                        bundle = bundle2;
                        str = str4;
                        c0VarA = new c0(str2, str5, 0L, 0L, 0L, g0Var.f16201d, 0L, null, null, null, null);
                        z11 = true;
                        j11 = 0;
                        u6Var = u6VarL;
                    } else {
                        pdVar2 = pdVar5;
                        v5Var = v5VarJ0;
                        w6Var = w6Var4;
                        y6Var = y6VarK0;
                        bundle = bundle2;
                        str = str4;
                        z11 = true;
                        obj = null;
                        u6Var = u6VarL;
                        long j12 = c0VarV0.f15965f;
                        c0VarA = c0VarV0.a(g0Var.f16201d);
                        j11 = j12;
                    }
                    c0 c0Var = c0VarA;
                    pdVar4.F0().w0(c0Var);
                    w6 w6Var5 = baVarJ0.f16952a;
                    long j13 = g0Var.f16201d;
                    boolean z12 = z11;
                    v5 v5Var2 = v5Var;
                    com.google.android.gms.internal.measurement.y6 y6Var2 = y6Var;
                    pd pdVar6 = pdVar2;
                    try {
                        b0 b0Var = new b0(w6Var5, str, str2, str5, j13, j11, bundle);
                        com.google.android.gms.internal.measurement.m6 m6VarO = com.google.android.gms.internal.measurement.n6.O();
                        m6VarO.L(b0Var.f15918d);
                        m6VarO.H(b0Var.f15916b);
                        m6VarO.N(b0Var.f15919e);
                        e0 e0Var = b0Var.f15920f;
                        d0 d0Var = new d0(e0Var);
                        while (d0Var.hasNext()) {
                            String next = d0Var.next();
                            com.google.android.gms.internal.measurement.q6 q6VarQ = com.google.android.gms.internal.measurement.r6.Q();
                            q6VarQ.w(next);
                            Object objF = e0Var.f(next);
                            if (objF != null) {
                                pdVar4.K0().H(q6VarQ, objF);
                                m6VarO.C(q6VarQ);
                            }
                        }
                        y6Var2.f1(m6VarO);
                        com.google.android.gms.internal.measurement.a7 a7VarE = com.google.android.gms.internal.measurement.c7.E();
                        com.google.android.gms.internal.measurement.o6 o6VarE = com.google.android.gms.internal.measurement.p6.E();
                        o6VarE.w(c0Var.f15962c);
                        o6VarE.v(str5);
                        a7VarE.v(o6VarE);
                        y6Var2.M0(a7VarE);
                        y6Var2.B0(pdVar4.I0().m(v5Var2.o0(), Collections.EMPTY_LIST, y6Var2.j1(), Long.valueOf(m6VarO.K()), Long.valueOf(m6VarO.K()), false));
                        if (m6VarO.J()) {
                            y6Var2.u1(m6VarO.K());
                            y6Var2.w1(m6VarO.K());
                        }
                        long jB0 = v5Var2.B0();
                        if (jB0 != 0) {
                            y6Var2.v(jB0);
                        }
                        long jZ0 = v5Var2.z0();
                        if (jZ0 != 0) {
                            y6Var2.x1(jZ0);
                        } else if (jB0 != 0) {
                            y6Var2.x1(jB0);
                        }
                        String strT0 = v5Var2.t0();
                        cg.a();
                        if (w6Var.w().H(str2, c5.N0) && strT0 != null) {
                            y6Var2.S0(strT0);
                        }
                        v5Var2.l();
                        y6Var2.W((int) v5Var2.g());
                        w6Var.w().A();
                        y6Var2.L(133005L);
                        y6Var2.r1(w6Var.e().a());
                        y6Var2.z0(z12);
                        pdVar6.x(y6Var2.G(), y6Var2);
                        u6Var.z(y6Var2);
                        v5Var2.A0(y6Var2.t1());
                        v5Var2.C0(y6Var2.v1());
                        pdVar4.F0().K0(v5Var2, false, false);
                        pdVar4.F0().s0();
                        pdVar4.F0().t0();
                        try {
                            return pdVar4.K0().V(((com.google.android.gms.internal.measurement.x6) u6Var.s()).f());
                        } catch (IOException e12) {
                            baVarJ0.f16952a.a().o().c("Data loss. Failed to bundle and serialize. appId", p5.x(str2), e12);
                            return obj;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        baVar = baVarJ0;
                    }
                } catch (SecurityException e13) {
                    baVar = baVarJ0;
                    try {
                        baVar.f16952a.a().v().b("app instance id encryption failed", e13.getMessage());
                        bArr = new byte[0];
                        pdVar = baVar.f16779b;
                        pdVar.F0().t0();
                        return bArr;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } else {
                baVarJ0.f16952a.a().v().b("Log and bundle disabled. package_name", str2);
                bArr2 = new byte[0];
            }
            baVar.f16779b.F0().t0();
            throw th;
        }
        baVarJ0.f16952a.a().v().b("Log and bundle not available. package_name", str2);
        bArr2 = new byte[0];
        pdVar3.F0().t0();
        return bArr2;
    }
}
