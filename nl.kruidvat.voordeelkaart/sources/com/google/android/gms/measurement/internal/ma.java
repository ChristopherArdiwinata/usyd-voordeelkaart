package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ma implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ae f16408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f16409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.w1 f16410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ vb f16411f;

    ma(vb vbVar, String str, String str2, ae aeVar, boolean z11, com.google.android.gms.internal.measurement.w1 w1Var) {
        this.f16406a = str;
        this.f16407b = str2;
        this.f16408c = aeVar;
        this.f16409d = z11;
        this.f16410e = w1Var;
        Objects.requireNonNull(vbVar);
        this.f16411f = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e11;
        Bundle bundle2 = new Bundle();
        try {
            vb vbVar = this.f16411f;
            mr.d dVarN = vbVar.N();
            if (dVarN == null) {
                w6 w6Var = vbVar.f16952a;
                w6Var.a().o().c("Failed to get user properties; not connected to service", this.f16406a, this.f16407b);
                w6Var.C().f0(this.f16410e, bundle2);
                return;
            }
            ae aeVar = this.f16408c;
            kq.q.l(aeVar);
            List<ud> listX2 = dVarN.X2(this.f16406a, this.f16407b, this.f16409d, aeVar);
            int i11 = yd.f16931k;
            bundle = new Bundle();
            if (listX2 != null) {
                for (ud udVar : listX2) {
                    String str = udVar.f16728e;
                    if (str != null) {
                        bundle.putString(udVar.f16725b, str);
                    } else {
                        Long l11 = udVar.f16727d;
                        if (l11 != null) {
                            bundle.putLong(udVar.f16725b, l11.longValue());
                        } else {
                            Double d11 = udVar.f16730g;
                            if (d11 != null) {
                                bundle.putDouble(udVar.f16725b, d11.doubleValue());
                            }
                        }
                    }
                }
            }
            try {
                try {
                    vbVar.J();
                    w6 w6Var2 = vbVar.f16952a;
                    w6Var2.C().f0(this.f16410e, bundle);
                } catch (RemoteException e12) {
                    e11 = e12;
                    this.f16411f.f16952a.a().o().c("Failed to get user properties; remote exception", this.f16406a, e11);
                    vb vbVar2 = this.f16411f;
                    vbVar2.f16952a.C().f0(this.f16410e, bundle);
                }
            } catch (Throwable th2) {
                th = th2;
                bundle2 = bundle;
                vb vbVar3 = this.f16411f;
                vbVar3.f16952a.C().f0(this.f16410e, bundle2);
                throw th;
            }
        } catch (RemoteException e13) {
            bundle = bundle2;
            e11 = e13;
        } catch (Throwable th3) {
            th = th3;
            vb vbVar32 = this.f16411f;
            vbVar32.f16952a.C().f0(this.f16410e, bundle2);
            throw th;
        }
    }
}
