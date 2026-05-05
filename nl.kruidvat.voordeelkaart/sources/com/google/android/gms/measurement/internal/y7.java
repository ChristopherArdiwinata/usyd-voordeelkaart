package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzmr;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class y7 extends mr.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pd f16909a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f16910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f16911g;

    public y7(pd pdVar, String str) {
        kq.q.l(pdVar);
        this.f16909a = pdVar;
        this.f16911g = null;
    }

    private final void A3(ae aeVar, boolean z11) {
        kq.q.l(aeVar);
        String str = aeVar.f15893a;
        kq.q.f(str);
        B3(str, false);
        this.f16909a.N0().o(aeVar.f15894b);
    }

    private final void B3(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            this.f16909a.a().o().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z11) {
            try {
                if (this.f16910f == null) {
                    boolean z12 = true;
                    if (!"com.google.android.gms".equals(this.f16911g)) {
                        pd pdVar = this.f16909a;
                        if (!com.google.android.gms.common.util.o.a(pdVar.d(), Binder.getCallingUid()) && !com.google.android.gms.common.e.a(pdVar.d()).c(Binder.getCallingUid())) {
                            z12 = false;
                        }
                    }
                    this.f16910f = Boolean.valueOf(z12);
                }
                if (this.f16910f.booleanValue()) {
                    return;
                }
            } catch (SecurityException e11) {
                this.f16909a.a().o().b("Measurement Service called with invalid calling package. appId", p5.x(str));
                throw e11;
            }
        }
        if (this.f16911g == null && com.google.android.gms.common.d.k(this.f16909a.d(), Binder.getCallingUid(), str)) {
            this.f16911g = str;
        }
        if (str.equals(this.f16911g)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    private final void z3(g0 g0Var, ae aeVar) {
        pd pdVar = this.f16909a;
        pdVar.E();
        pdVar.k(g0Var, aeVar);
    }

    final void A(Runnable runnable) {
        kq.q.l(runnable);
        pd pdVar = this.f16909a;
        if (pdVar.b().p()) {
            runnable.run();
        } else {
            pdVar.b().v(runnable);
        }
    }

    final /* synthetic */ void C(ae aeVar) {
        pd pdVar = this.f16909a;
        pdVar.E();
        pdVar.P0(aeVar);
    }

    @Override // mr.d
    public final List C0(ae aeVar, Bundle bundle) {
        A3(aeVar, false);
        kq.q.l(aeVar.f15893a);
        pd pdVar = this.f16909a;
        if (!pdVar.B0().H(null, c5.Z0)) {
            try {
                return (List) this.f16909a.b().r(new q7(this, aeVar, bundle)).get();
            } catch (InterruptedException | ExecutionException e11) {
                this.f16909a.a().o().c("Failed to get trigger URIs. appId", p5.x(aeVar.f15893a), e11);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) pdVar.b().s(new p7(this, aeVar, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e12) {
            this.f16909a.a().o().c("Failed to get trigger URIs. appId", p5.x(aeVar.f15893a), e12);
            return Collections.EMPTY_LIST;
        }
    }

    final void C3(g0 g0Var, ae aeVar) {
        pd pdVar = this.f16909a;
        o6 o6VarD0 = pdVar.D0();
        String str = aeVar.f15893a;
        com.google.android.gms.internal.measurement.c1 c1Var = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.c1) o6VarD0.f16459j.d(str);
        if (c1Var == null) {
            this.f16909a.a().w().b("EES not loaded for", aeVar.f15893a);
            z3(g0Var, aeVar);
            return;
        }
        try {
            Map mapZ = pdVar.K0().Z(g0Var.f16199b.A(), true);
            String str2 = g0Var.f16198a;
            String strA = mr.s.a(str2);
            if (strA != null) {
                str2 = strA;
            }
            if (c1Var.b(new com.google.android.gms.internal.measurement.b(str2, g0Var.f16201d, mapZ))) {
                if (c1Var.c()) {
                    pd pdVar2 = this.f16909a;
                    pdVar2.a().w().b("EES edited event", g0Var.f16198a);
                    z3(pdVar2.K0().m(c1Var.e().c()), aeVar);
                } else {
                    z3(g0Var, aeVar);
                }
                if (c1Var.d()) {
                    for (com.google.android.gms.internal.measurement.b bVar : c1Var.e().f()) {
                        pd pdVar3 = this.f16909a;
                        pdVar3.a().w().b("EES logging created event", bVar.b());
                        z3(pdVar3.K0().m(bVar), aeVar);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            this.f16909a.a().o().c("EES error. appId, eventName", aeVar.f15894b, g0Var.f16198a);
        }
        this.f16909a.a().w().b("EES was not applied to event", g0Var.f16198a);
        z3(g0Var, aeVar);
    }

    @Override // mr.d
    public final mr.a D2(ae aeVar) {
        A3(aeVar, false);
        kq.q.f(aeVar.f15893a);
        try {
            return (mr.a) this.f16909a.b().s(new k7(this, aeVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            this.f16909a.a().o().c("Failed to get consent. appId", p5.x(aeVar.f15893a), e11);
            return new mr.a(null);
        }
    }

    final g0 D3(g0 g0Var, ae aeVar) {
        e0 e0Var;
        if ("_cmp".equals(g0Var.f16198a) && (e0Var = g0Var.f16199b) != null && e0Var.y() != 0) {
            String strW = e0Var.w("_cis");
            if ("referrer broadcast".equals(strW) || "referrer API".equals(strW)) {
                this.f16909a.a().u().b("Event has been filtered ", g0Var.toString());
                return new g0("_cmpx", e0Var, g0Var.f16200c, g0Var.f16201d);
            }
        }
        return g0Var;
    }

    final void E3(Runnable runnable) {
        kq.q.l(runnable);
        pd pdVar = this.f16909a;
        if (pdVar.b().p()) {
            runnable.run();
        } else {
            pdVar.b().t(runnable);
        }
    }

    @Override // mr.d
    public final List F(String str, String str2, String str3, boolean z11) {
        B3(str, true);
        try {
            List<wd> list = (List) this.f16909a.b().r(new e7(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (wd wdVar : list) {
                if (z11 || !yd.N(wdVar.f16856c)) {
                    arrayList.add(new ud(wdVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e11) {
            e = e11;
            this.f16909a.a().o().c("Failed to get user properties as. appId", p5.x(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e12) {
            e = e12;
            this.f16909a.a().o().c("Failed to get user properties as. appId", p5.x(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // mr.d
    public final void F0(g0 g0Var, ae aeVar) {
        kq.q.l(g0Var);
        A3(aeVar, false);
        E3(new l7(this, g0Var, aeVar));
    }

    @Override // mr.d
    public final void G0(ae aeVar) {
        A3(aeVar, false);
        E3(new h7(this, aeVar));
    }

    @Override // mr.d
    public final void H0(final ae aeVar) {
        kq.q.f(aeVar.f15893a);
        kq.q.l(aeVar.f15911x);
        A(new Runnable() { // from class: com.google.android.gms.measurement.internal.r7
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16589a.t3(aeVar);
            }
        });
    }

    @Override // mr.d
    public final void H2(final Bundle bundle, final ae aeVar) {
        A3(aeVar, false);
        final String str = aeVar.f15893a;
        kq.q.l(str);
        E3(new Runnable() { // from class: com.google.android.gms.measurement.internal.w7
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16815a.x3(bundle, str, aeVar);
            }
        });
    }

    @Override // mr.d
    public final void I(i iVar, ae aeVar) {
        kq.q.l(iVar);
        kq.q.l(iVar.f16260c);
        A3(aeVar, false);
        i iVar2 = new i(iVar);
        iVar2.f16258a = aeVar.f15893a;
        E3(new b7(this, iVar2, aeVar));
    }

    @Override // mr.d
    public final byte[] M0(g0 g0Var, String str) {
        kq.q.f(str);
        kq.q.l(g0Var);
        B3(str, true);
        pd pdVar = this.f16909a;
        n5 n5VarV = pdVar.a().v();
        i5 i5VarM0 = pdVar.M0();
        String str2 = g0Var.f16198a;
        n5VarV.b("Log and bundle. event", i5VarM0.a(str2));
        long jB = pdVar.e().b() / 1000000;
        try {
            byte[] bArr = (byte[]) pdVar.b().s(new n7(this, g0Var, str)).get();
            if (bArr == null) {
                pdVar.a().o().b("Log and bundle returned null. appId", p5.x(str));
                bArr = new byte[0];
            }
            pdVar.a().v().d("Log and bundle processed. event, size, time_ms", pdVar.M0().a(str2), Integer.valueOf(bArr.length), Long.valueOf((pdVar.e().b() / 1000000) - jB));
            return bArr;
        } catch (InterruptedException e11) {
            e = e11;
            pd pdVar2 = this.f16909a;
            pdVar2.a().o().d("Failed to log and bundle. appId, event, error", p5.x(str), pdVar2.M0().a(g0Var.f16198a), e);
            return null;
        } catch (ExecutionException e12) {
            e = e12;
            pd pdVar22 = this.f16909a;
            pdVar22.a().o().d("Failed to log and bundle. appId, event, error", p5.x(str), pdVar22.M0().a(g0Var.f16198a), e);
            return null;
        }
    }

    @Override // mr.d
    public final void M1(g0 g0Var, String str, String str2) {
        kq.q.l(g0Var);
        kq.q.f(str);
        B3(str, true);
        E3(new m7(this, g0Var, str));
    }

    @Override // mr.d
    public final void N0(i iVar) {
        kq.q.l(iVar);
        kq.q.l(iVar.f16260c);
        kq.q.f(iVar.f16258a);
        B3(iVar.f16258a, true);
        E3(new c7(this, new i(iVar)));
    }

    @Override // mr.d
    public final void Q2(ae aeVar) {
        A3(aeVar, false);
        E3(new y6(this, aeVar));
    }

    @Override // mr.d
    public final void S1(long j11, String str, String str2, String str3) {
        E3(new a7(this, str2, str3, str, j11));
    }

    @Override // mr.d
    public final void T0(ud udVar, ae aeVar) {
        kq.q.l(udVar);
        A3(aeVar, false);
        E3(new o7(this, udVar, aeVar));
    }

    @Override // mr.d
    public final void T1(ae aeVar) {
        String str = aeVar.f15893a;
        kq.q.f(str);
        B3(str, false);
        E3(new i7(this, aeVar));
    }

    @Override // mr.d
    public final void V2(ae aeVar) {
        A3(aeVar, false);
        E3(new z6(this, aeVar));
    }

    @Override // mr.d
    public final List X2(String str, String str2, boolean z11, ae aeVar) {
        A3(aeVar, false);
        String str3 = aeVar.f15893a;
        kq.q.l(str3);
        try {
            List<wd> list = (List) this.f16909a.b().r(new d7(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (wd wdVar : list) {
                if (z11 || !yd.N(wdVar.f16856c)) {
                    arrayList.add(new ud(wdVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e11) {
            e = e11;
            this.f16909a.a().o().c("Failed to query user properties. appId", p5.x(aeVar.f15893a), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e12) {
            e = e12;
            this.f16909a.a().o().c("Failed to query user properties. appId", p5.x(aeVar.f15893a), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // mr.d
    public final void e2(final ae aeVar, final Bundle bundle, final mr.g gVar) {
        A3(aeVar, false);
        final String str = (String) kq.q.l(aeVar.f15893a);
        this.f16909a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.s7
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16639a.u3(aeVar, bundle, gVar, str);
            }
        });
    }

    @Override // mr.d
    public final List g3(String str, String str2, ae aeVar) {
        A3(aeVar, false);
        String str3 = aeVar.f15893a;
        kq.q.l(str3);
        try {
            return (List) this.f16909a.b().r(new f7(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e11) {
            this.f16909a.a().o().b("Failed to get conditional user properties", e11);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // mr.d
    public final String l1(ae aeVar) {
        A3(aeVar, false);
        return this.f16909a.p0(aeVar);
    }

    @Override // mr.d
    public final List n0(String str, String str2, String str3) {
        B3(str, true);
        try {
            return (List) this.f16909a.b().r(new g7(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e11) {
            this.f16909a.a().o().b("Failed to get conditional user properties as", e11);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // mr.d
    public final void o3(ae aeVar) {
        kq.q.f(aeVar.f15893a);
        kq.q.l(aeVar.f15911x);
        A(new j7(this, aeVar));
    }

    @Override // mr.d
    public final List r1(ae aeVar, boolean z11) {
        A3(aeVar, false);
        String str = aeVar.f15893a;
        kq.q.l(str);
        try {
            List<wd> list = (List) this.f16909a.b().r(new x6(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (wd wdVar : list) {
                if (z11 || !yd.N(wdVar.f16856c)) {
                    arrayList.add(new ud(wdVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e11) {
            e = e11;
            this.f16909a.a().o().c("Failed to get user properties. appId", p5.x(aeVar.f15893a), e);
            return null;
        } catch (ExecutionException e12) {
            e = e12;
            this.f16909a.a().o().c("Failed to get user properties. appId", p5.x(aeVar.f15893a), e);
            return null;
        }
    }

    final /* synthetic */ void t3(ae aeVar) {
        pd pdVar = this.f16909a;
        pdVar.E();
        pdVar.Q0(aeVar);
    }

    @Override // mr.d
    public final void u0(final ae aeVar) {
        kq.q.f(aeVar.f15893a);
        kq.q.l(aeVar.f15911x);
        A(new Runnable() { // from class: com.google.android.gms.measurement.internal.x7
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16873a.C(aeVar);
            }
        });
    }

    final /* synthetic */ void u3(ae aeVar, Bundle bundle, mr.g gVar, String str) {
        pd pdVar = this.f16909a;
        pdVar.E();
        try {
            gVar.i1(pdVar.q0(aeVar, bundle));
        } catch (RemoteException e11) {
            this.f16909a.a().o().c("Failed to return trigger URIs for app", str, e11);
        }
    }

    final /* synthetic */ void v3(String str, mr.e0 e0Var, mr.j jVar) {
        pd pdVar = this.f16909a;
        pdVar.E();
        pdVar.b().h();
        pdVar.O0();
        List<sd> listO = pdVar.F0().o(str, e0Var, ((Integer) c5.B.b(null)).intValue());
        ArrayList arrayList = new ArrayList();
        for (sd sdVar : listO) {
            if (pdVar.t(str, sdVar.e())) {
                int i11 = sdVar.i();
                if (i11 > 0) {
                    if (i11 <= ((Integer) c5.f16037z.b(null)).intValue()) {
                        if (pdVar.e().a() >= sdVar.h() + Math.min(((Long) c5.f16033x.b(null)).longValue() * (1 << (i11 - 1)), ((Long) c5.f16035y.b(null)).longValue())) {
                        }
                    }
                    pdVar.a().w().d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(sdVar.c()), Long.valueOf(sdVar.h()));
                }
                wc wcVarB = sdVar.b();
                try {
                    com.google.android.gms.internal.measurement.u6 u6Var = (com.google.android.gms.internal.measurement.u6) td.W(com.google.android.gms.internal.measurement.x6.L(), wcVarB.f16848b);
                    for (int i12 = 0; i12 < u6Var.w(); i12++) {
                        com.google.android.gms.internal.measurement.y6 y6Var = (com.google.android.gms.internal.measurement.y6) u6Var.x(i12).q();
                        y6Var.r1(pdVar.e().a());
                        u6Var.y(i12, y6Var);
                    }
                    wcVarB.f16848b = ((com.google.android.gms.internal.measurement.x6) u6Var.s()).f();
                    if (Log.isLoggable(pdVar.a().z(), 2)) {
                        wcVarB.f16853g = pdVar.K0().K((com.google.android.gms.internal.measurement.x6) u6Var.s());
                    }
                    arrayList.add(wcVarB);
                } catch (zzmr unused) {
                    pdVar.a().r().b("Failed to parse queued batch. appId", str);
                }
            } else {
                pdVar.a().w().d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(sdVar.c()), sdVar.e());
            }
        }
        yc ycVar = new yc(arrayList);
        try {
            jVar.R2(ycVar);
            this.f16909a.a().w().c("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(ycVar.f16928a.size()));
        } catch (RemoteException e11) {
            this.f16909a.a().o().c("[sgtm] Failed to return upload batches for app", str, e11);
        }
    }

    @Override // mr.d
    public final void w2(final ae aeVar, final g gVar) {
        A3(aeVar, false);
        E3(new Runnable() { // from class: com.google.android.gms.measurement.internal.v7
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16763a.w3(aeVar, gVar);
            }
        });
    }

    final /* synthetic */ void w3(ae aeVar, g gVar) {
        pd pdVar = this.f16909a;
        pdVar.E();
        pdVar.r0((String) kq.q.l(aeVar.f15893a), gVar);
    }

    final /* synthetic */ void x3(Bundle bundle, String str, ae aeVar) {
        pd pdVar = this.f16909a;
        boolean zH = pdVar.B0().H(null, c5.W0);
        if (bundle.isEmpty() && zH) {
            u uVarF0 = this.f16909a.F0();
            uVarF0.h();
            uVarF0.j();
            try {
                uVarF0.u0().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e11) {
                uVarF0.f16952a.a().o().b("Error clearing default event params", e11);
                return;
            }
        }
        u uVarF02 = pdVar.F0();
        uVarF02.h();
        uVarF02.j();
        byte[] bArrF = uVarF02.f16779b.K0().J(new b0(uVarF02.f16952a, "", str, "dep", 0L, 0L, bundle)).f();
        w6 w6Var = uVarF02.f16952a;
        w6Var.a().w().c("Saving default event parameters, appId, data size", str, Integer.valueOf(bArrF.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrF);
        try {
            if (uVarF02.u0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                w6Var.a().o().b("Failed to insert default event parameters (got -1). appId", p5.x(str));
            }
        } catch (SQLiteException e12) {
            uVarF02.f16952a.a().o().c("Error storing default event parameters. appId", p5.x(str), e12);
        }
        pd pdVar2 = this.f16909a;
        u uVarF03 = pdVar2.F0();
        long j11 = aeVar.N;
        if (uVarF03.H(str, j11)) {
            pdVar2.F0().I(str, Long.valueOf(j11), null, bundle);
        }
    }

    @Override // mr.d
    public final void y0(ae aeVar, final mr.e0 e0Var, final mr.j jVar) {
        A3(aeVar, false);
        final String str = (String) kq.q.l(aeVar.f15893a);
        this.f16909a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.t7
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16678a.v3(str, e0Var, jVar);
            }
        });
    }

    final /* synthetic */ pd y3() {
        return this.f16909a;
    }
}
