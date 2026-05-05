package mq;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import jq.m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends kq.h {
    public a(Context context, Looper looper, kq.e eVar, jq.d dVar, m mVar) {
        super(context, looper, 449, eVar, dVar, mVar);
    }

    @Override // kq.c
    @NonNull
    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // kq.c
    @NonNull
    protected final String F() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // kq.c
    protected final boolean I() {
        return true;
    }

    @Override // kq.c
    public final int m() {
        return 253600000;
    }

    @Override // kq.c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new b(iBinder);
    }

    @Override // kq.c
    public final hq.c[] v() {
        return vq.d.f81527c;
    }
}
