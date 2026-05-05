package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;
import kq.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class pb implements ServiceConnection, c.a, c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f16507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile j5 f16508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ vb f16509c;

    protected pb(vb vbVar) {
        Objects.requireNonNull(vbVar);
        this.f16509c = vbVar;
    }

    @Override // kq.c.a
    public final void A(int i11) {
        w6 w6Var = this.f16509c.f16952a;
        w6Var.b().o();
        w6Var.a().v().a("Service connection suspended");
        w6Var.b().t(new lb(this));
    }

    @Override // kq.c.b
    public final void C(@NonNull ConnectionResult connectionResult) {
        vb vbVar = this.f16509c;
        vbVar.f16952a.b().o();
        p5 p5VarY = vbVar.f16952a.y();
        if (p5VarY != null) {
            p5VarY.w().b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f16507a = false;
            this.f16508b = null;
        }
        this.f16509c.f16952a.b().t(new ob(this, connectionResult));
    }

    public final void a(Intent intent) {
        vb vbVar = this.f16509c;
        vbVar.h();
        Context contextD = vbVar.f16952a.d();
        pq.a aVarB = pq.a.b();
        synchronized (this) {
            try {
                if (this.f16507a) {
                    this.f16509c.f16952a.a().w().a("Connection attempt already in progress");
                    return;
                }
                vb vbVar2 = this.f16509c;
                vbVar2.f16952a.a().w().a("Using local app measurement service");
                this.f16507a = true;
                aVarB.a(contextD, intent, vbVar2.M(), 129);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        if (this.f16508b != null && (this.f16508b.l() || this.f16508b.b())) {
            this.f16508b.k();
        }
        this.f16508b = null;
    }

    public final void c() {
        vb vbVar = this.f16509c;
        vbVar.h();
        Context contextD = vbVar.f16952a.d();
        synchronized (this) {
            try {
                if (this.f16507a) {
                    this.f16509c.f16952a.a().w().a("Connection attempt already in progress");
                    return;
                }
                if (this.f16508b != null && (this.f16508b.b() || this.f16508b.l())) {
                    this.f16509c.f16952a.a().w().a("Already awaiting connection attempt");
                    return;
                }
                this.f16508b = new j5(contextD, Looper.getMainLooper(), this, this);
                this.f16509c.f16952a.a().w().a("Connecting to remote service");
                this.f16507a = true;
                kq.q.l(this.f16508b);
                this.f16508b.q();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final /* synthetic */ void d(boolean z11) {
        this.f16507a = false;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f16509c.f16952a.b().o();
        synchronized (this) {
            if (iBinder == null) {
                this.f16507a = false;
                this.f16509c.f16952a.a().o().a("Service connected with null binder");
                return;
            }
            mr.d d5Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    d5Var = iInterfaceQueryLocalInterface instanceof mr.d ? (mr.d) iInterfaceQueryLocalInterface : new d5(iBinder);
                    this.f16509c.f16952a.a().w().a("Bound to IMeasurementService interface");
                } else {
                    this.f16509c.f16952a.a().o().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f16509c.f16952a.a().o().a("Service connect failed to get IMeasurementService");
            }
            if (d5Var == null) {
                this.f16507a = false;
                try {
                    pq.a aVarB = pq.a.b();
                    vb vbVar = this.f16509c;
                    aVarB.c(vbVar.f16952a.d(), vbVar.M());
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f16509c.f16952a.b().t(new hb(this, d5Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        w6 w6Var = this.f16509c.f16952a;
        w6Var.b().o();
        w6Var.a().v().a("Service disconnected");
        w6Var.b().t(new ib(this, componentName));
    }

    @Override // kq.c.a
    public final void w(Bundle bundle) {
        this.f16509c.f16952a.b().o();
        synchronized (this) {
            try {
                kq.q.l(this.f16508b);
                this.f16509c.f16952a.b().t(new kb(this, (mr.d) this.f16508b.D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f16508b = null;
                this.f16507a = false;
            }
        }
    }
}
