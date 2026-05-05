package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u1 extends n0 implements w1 {
    u1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.w1
    public final void B(Bundle bundle) throws RemoteException {
        Parcel parcelA = A();
        p0.c(parcelA, bundle);
        C(1, parcelA);
    }
}
