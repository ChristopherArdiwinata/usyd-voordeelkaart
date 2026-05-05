package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class vb extends e5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pb f16771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private mr.d f16772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Boolean f16773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f16774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduledExecutorService f16775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final qc f16776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f16777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final x f16778j;

    protected vb(w6 w6Var) {
        super(w6Var);
        this.f16777i = new ArrayList();
        this.f16776h = new qc(w6Var.e());
        this.f16771c = new pb(this);
        this.f16774f = new va(this, w6Var);
        this.f16778j = new za(this, w6Var);
    }

    private final boolean R() {
        this.f16952a.c();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void J() {
        h();
        this.f16776h.a();
        this.f16952a.w();
        this.f16774f.b(((Long) c5.Z.b(null)).longValue());
    }

    private final void T(Runnable runnable) throws IllegalStateException {
        h();
        if (W()) {
            runnable.run();
            return;
        }
        List list = this.f16777i;
        long size = list.size();
        w6 w6Var = this.f16952a;
        w6Var.w();
        if (size >= 1000) {
            w6Var.a().o().a("Discarding data. Max runnable queue size reached");
            return;
        }
        list.add(runnable);
        this.f16778j.b(60000L);
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void L() {
        h();
        n5 n5VarW = this.f16952a.a().w();
        List list = this.f16777i;
        n5VarW.b("Processing queued up service tasks", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e11) {
                this.f16952a.a().o().b("Task exception while flushing queue", e11);
            }
        }
        this.f16777i.clear();
        this.f16778j.d();
    }

    private final ae V(boolean z11) {
        Pair pairB;
        w6 w6Var = this.f16952a;
        w6Var.c();
        f5 f5VarL = this.f16952a.L();
        String string = null;
        if (z11) {
            w6 w6Var2 = w6Var.a().f16952a;
            if (w6Var2.x().f16063e != null && (pairB = w6Var2.x().f16063e.b()) != null && pairB != d6.A) {
                String strValueOf = String.valueOf(pairB.second);
                String str = (String) pairB.first;
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
                sb2.append(strValueOf);
                sb2.append(":");
                sb2.append(str);
                string = sb2.toString();
            }
        }
        return f5VarL.o(string);
    }

    public final void A() {
        h();
        j();
        pb pbVar = this.f16771c;
        pbVar.b();
        try {
            pq.a.b().c(this.f16952a.d(), pbVar);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f16772d = null;
    }

    public final void B(com.google.android.gms.internal.measurement.w1 w1Var, g0 g0Var, String str) {
        h();
        j();
        w6 w6Var = this.f16952a;
        if (w6Var.C().X(12451000) == 0) {
            T(new ya(this, g0Var, str, w1Var));
        } else {
            w6Var.a().r().a("Not bundling data. Service unavailable or out of date");
            w6Var.C().d0(w1Var, new byte[0]);
        }
    }

    final boolean C() {
        h();
        j();
        return !y() || this.f16952a.C().W() >= ((Integer) c5.K0.b(null)).intValue();
    }

    final boolean D() {
        h();
        j();
        return !y() || this.f16952a.C().W() >= 241200;
    }

    final /* synthetic */ void E() {
        mr.d dVar = this.f16772d;
        if (dVar == null) {
            this.f16952a.a().o().a("Failed to send storage consent settings to service");
            return;
        }
        try {
            ae aeVarV = V(false);
            kq.q.l(aeVarV);
            dVar.u0(aeVarV);
            J();
        } catch (RemoteException e11) {
            this.f16952a.a().o().b("Failed to send storage consent settings to the service", e11);
        }
    }

    final /* synthetic */ void F() {
        mr.d dVar = this.f16772d;
        if (dVar == null) {
            this.f16952a.a().o().a("Failed to send Dma consent settings to service");
            return;
        }
        try {
            ae aeVarV = V(false);
            kq.q.l(aeVarV);
            dVar.H0(aeVarV);
            J();
        } catch (RemoteException e11) {
            this.f16952a.a().o().b("Failed to send Dma consent settings to the service", e11);
        }
    }

    final /* synthetic */ void G(AtomicReference atomicReference, ae aeVar, Bundle bundle) {
        mr.d dVar;
        synchronized (atomicReference) {
            try {
                dVar = this.f16772d;
            } catch (RemoteException e11) {
                this.f16952a.a().o().b("Failed to request trigger URIs; remote exception", e11);
                atomicReference.notifyAll();
            }
            if (dVar == null) {
                this.f16952a.a().o().a("Failed to request trigger URIs; not connected to service");
                return;
            }
            kq.q.l(aeVar);
            dVar.e2(aeVar, bundle, new na(this, atomicReference));
            J();
        }
    }

    final /* synthetic */ void H(AtomicReference atomicReference, ae aeVar, mr.e0 e0Var) {
        mr.d dVar;
        synchronized (atomicReference) {
            try {
                dVar = this.f16772d;
            } catch (RemoteException e11) {
                this.f16952a.a().o().b("[sgtm] Failed to get upload batches; remote exception", e11);
                atomicReference.notifyAll();
            }
            if (dVar == null) {
                this.f16952a.a().o().a("[sgtm] Failed to get upload batches; not connected to service");
                return;
            }
            kq.q.l(aeVar);
            dVar.y0(aeVar, e0Var, new oa(this, atomicReference));
            J();
        }
    }

    final /* synthetic */ void I(ae aeVar, g gVar) {
        mr.d dVar = this.f16772d;
        if (dVar == null) {
            this.f16952a.a().o().a("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            dVar.w2(aeVar, gVar);
            J();
        } catch (RemoteException e11) {
            this.f16952a.a().o().c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(gVar.f16195a), e11);
        }
    }

    final /* synthetic */ void K(ComponentName componentName) {
        h();
        if (this.f16772d != null) {
            this.f16772d = null;
            this.f16952a.a().w().b("Disconnected from device MeasurementService", componentName);
            h();
            w();
        }
    }

    final /* synthetic */ pb M() {
        return this.f16771c;
    }

    final /* synthetic */ mr.d N() {
        return this.f16772d;
    }

    final /* synthetic */ void O(mr.d dVar) {
        this.f16772d = null;
    }

    final /* synthetic */ ScheduledExecutorService P() {
        return this.f16775g;
    }

    final /* synthetic */ void Q(ScheduledExecutorService scheduledExecutorService) {
        this.f16775g = scheduledExecutorService;
    }

    public final boolean W() {
        h();
        j();
        return this.f16772d != null;
    }

    protected final void X() {
        h();
        j();
        T(new ab(this, V(true)));
    }

    protected final void Y(boolean z11) {
        h();
        j();
        if (C()) {
            T(new bb(this, V(false)));
        }
    }

    protected final void Z(boolean z11) {
        h();
        j();
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.ub
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16720a.E();
            }
        });
    }

    protected final void a0() {
        h();
        j();
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.qb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16572a.F();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void b0(mr.d r59, lq.a r60, com.google.android.gms.measurement.internal.ae r61) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.vb.b0(mr.d, lq.a, com.google.android.gms.measurement.internal.ae):void");
    }

    protected final void c0(g0 g0Var, String str) {
        kq.q.l(g0Var);
        h();
        j();
        R();
        T(new cb(this, true, V(true), this.f16952a.E().p(g0Var), g0Var, str));
    }

    protected final void d0(i iVar) {
        kq.q.l(iVar);
        h();
        j();
        this.f16952a.c();
        T(new db(this, true, V(true), this.f16952a.E().r(iVar), new i(iVar), iVar));
    }

    protected final void e0(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        j();
        T(new eb(this, atomicReference, null, str2, str3, V(false)));
    }

    protected final void f0(com.google.android.gms.internal.measurement.w1 w1Var, String str, String str2) {
        h();
        j();
        T(new fb(this, str, str2, V(false), w1Var));
    }

    protected final void g0(AtomicReference atomicReference, String str, String str2, String str3, boolean z11) {
        h();
        j();
        T(new gb(this, atomicReference, null, str2, str3, V(false), z11));
    }

    protected final void h0(com.google.android.gms.internal.measurement.w1 w1Var, String str, String str2, boolean z11) {
        h();
        j();
        T(new ma(this, str, str2, V(false), z11, w1Var));
    }

    protected final void i0(final AtomicReference atomicReference, final Bundle bundle) {
        h();
        j();
        final ae aeVarV = V(false);
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.rb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16600a.G(atomicReference, aeVarV, bundle);
            }
        });
    }

    protected final void j0(final AtomicReference atomicReference, final mr.e0 e0Var) {
        h();
        j();
        final ae aeVarV = V(false);
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.sb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16651a.H(atomicReference, aeVarV, e0Var);
            }
        });
    }

    protected final void k0(final g gVar) {
        h();
        j();
        final ae aeVarV = V(true);
        kq.q.l(aeVarV);
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.tb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f16687a.I(aeVarV, gVar);
            }
        });
    }

    protected final mr.a l0() {
        h();
        j();
        mr.d dVar = this.f16772d;
        if (dVar == null) {
            w();
            this.f16952a.a().v().a("Failed to get consents; not connected to service yet.");
            return null;
        }
        ae aeVarV = V(false);
        kq.q.l(aeVarV);
        try {
            mr.a aVarD2 = dVar.D2(aeVarV);
            J();
            return aVarD2;
        } catch (RemoteException e11) {
            this.f16952a.a().o().b("Failed to get consents; remote exception", e11);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.e5
    protected final boolean m() {
        return false;
    }

    protected final void o(ud udVar) {
        h();
        j();
        R();
        T(new pa(this, V(true), this.f16952a.E().q(udVar), udVar));
    }

    protected final void p() {
        h();
        j();
        ae aeVarV = V(false);
        R();
        this.f16952a.E().o();
        T(new qa(this, aeVarV));
    }

    public final void q(AtomicReference atomicReference) {
        h();
        j();
        T(new ra(this, atomicReference, V(false)));
    }

    public final void r(com.google.android.gms.internal.measurement.w1 w1Var) {
        h();
        j();
        T(new sa(this, V(false), w1Var));
    }

    protected final void s() {
        h();
        j();
        ae aeVarV = V(true);
        R();
        this.f16952a.w().H(null, c5.f15983c1);
        this.f16952a.E().u();
        T(new ta(this, aeVarV, true));
    }

    protected final void t() {
        h();
        j();
        T(new ua(this, V(true)));
    }

    protected final void u(da daVar) {
        h();
        j();
        T(new wa(this, daVar));
    }

    public final void v(Bundle bundle) {
        h();
        j();
        e0 e0Var = new e0(bundle);
        R();
        T(new xa(this, true, V(false), this.f16952a.w().H(null, c5.f15983c1) && this.f16952a.E().s(e0Var), e0Var, bundle));
    }

    final void w() {
        h();
        j();
        if (W()) {
            return;
        }
        if (y()) {
            this.f16771c.c();
            return;
        }
        w6 w6Var = this.f16952a;
        if (w6Var.w().m()) {
            return;
        }
        w6Var.c();
        List<ResolveInfo> listQueryIntentServices = w6Var.d().getPackageManager().queryIntentServices(new Intent().setClassName(w6Var.d(), "com.google.android.gms.measurement.AppMeasurementService"), WXMediaMessage.THUMB_LENGTH_LIMIT);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            w6Var.a().o().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextD = w6Var.d();
        w6Var.c();
        intent.setComponent(new ComponentName(contextD, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f16771c.a(intent);
    }

    final Boolean x() {
        return this.f16773e;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final boolean y() {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.vb.y():boolean");
    }

    protected final void z(mr.d dVar) {
        h();
        kq.q.l(dVar);
        this.f16772d = dVar;
        J();
        L();
    }
}
