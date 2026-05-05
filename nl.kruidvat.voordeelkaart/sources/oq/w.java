package oq;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends kq.h {
    protected w(Context context, Looper looper, kq.e eVar, jq.d dVar, jq.m mVar) {
        super(context, looper, 308, eVar, dVar, mVar);
    }

    @Override // kq.c
    @NonNull
    protected final String E() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // kq.c
    @NonNull
    protected final String F() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // kq.c
    protected final boolean I() {
        return true;
    }

    @Override // kq.c
    public final boolean T() {
        return true;
    }

    @Override // kq.c
    public final int m() {
        return 17895000;
    }

    @Override // kq.c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder);
    }

    @Override // kq.c
    public final hq.c[] v() {
        return vq.g.f81531b;
    }
}
