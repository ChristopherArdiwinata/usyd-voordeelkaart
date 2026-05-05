package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends n0 implements s0 {
    q0(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final Bundle g2(Bundle bundle) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, bundle);
        Parcel parcelW = w(1, parcelA);
        Bundle bundle2 = (Bundle) p0.b(parcelW, Bundle.CREATOR);
        parcelW.recycle();
        return bundle2;
    }
}
