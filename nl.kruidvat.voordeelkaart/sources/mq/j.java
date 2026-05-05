package mq;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import jq.m;
import kq.x;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends kq.h {

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final x f50002x1;

    public j(Context context, Looper looper, kq.e eVar, x xVar, jq.d dVar, m mVar) {
        super(context, looper, 270, eVar, dVar, mVar);
        this.f50002x1 = xVar;
    }

    @Override // kq.c
    protected final Bundle A() {
        return this.f50002x1.d();
    }

    @Override // kq.c
    @NonNull
    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // kq.c
    @NonNull
    protected final String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // kq.c
    protected final boolean I() {
        return true;
    }

    @Override // kq.c
    public final int m() {
        return 203400000;
    }

    @Override // kq.c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new c(iBinder);
    }

    @Override // kq.c
    public final hq.c[] v() {
        return vq.d.f81527c;
    }
}
