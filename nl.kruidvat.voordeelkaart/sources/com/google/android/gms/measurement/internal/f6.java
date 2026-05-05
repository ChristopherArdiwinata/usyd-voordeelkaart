package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f6 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g6 f16166b;

    f6(g6 g6Var, String str) {
        Objects.requireNonNull(g6Var);
        this.f16166b = g6Var;
        this.f16165a = str;
    }

    final /* synthetic */ String a() {
        return this.f16165a;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f16166b.f16207a.a().r().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.s0 s0VarA = com.google.android.gms.internal.measurement.r0.A(iBinder);
            if (s0VarA == null) {
                this.f16166b.f16207a.a().r().a("Install Referrer Service implementation was not found");
                return;
            }
            w6 w6Var = this.f16166b.f16207a;
            w6Var.a().w().a("Install Referrer Service connected");
            w6Var.b().t(new e6(this, s0VarA, this));
        } catch (RuntimeException e11) {
            this.f16166b.f16207a.a().r().b("Exception occurred while calling Install Referrer API", e11);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f16166b.f16207a.a().w().a("Install Referrer Service disconnected");
    }
}
