package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b2 extends o0 implements c2 {
    public b2() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.o0
    protected final boolean w(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            Bundle bundle = (Bundle) p0.b(parcel, Bundle.CREATOR);
            long j11 = parcel.readLong();
            p0.f(parcel);
            G(string, string2, bundle, j11);
            parcel2.writeNoException();
        } else {
            if (i11 != 2) {
                return false;
            }
            int iH = h();
            parcel2.writeNoException();
            parcel2.writeInt(iH);
        }
        return true;
    }
}
