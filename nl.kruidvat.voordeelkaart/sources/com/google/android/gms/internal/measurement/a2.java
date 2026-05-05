package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a2 extends n0 implements c2 {
    a2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.c2
    public final void G(String str, String str2, Bundle bundle, long j11) throws RemoteException {
        Parcel parcelA = A();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        p0.c(parcelA, bundle);
        parcelA.writeLong(j11);
        C(1, parcelA);
    }

    @Override // com.google.android.gms.internal.measurement.c2
    public final int h() throws RemoteException {
        Parcel parcelW = w(2, A());
        int i11 = parcelW.readInt();
        parcelW.recycle();
        return i11;
    }
}
