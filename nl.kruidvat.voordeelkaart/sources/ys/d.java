package ys;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ys.f
    public final void c1(String str, Bundle bundle, h hVar) throws RemoteException {
        Parcel parcelW = w();
        parcelW.writeString(str);
        int i11 = c.f91177a;
        parcelW.writeInt(1);
        bundle.writeToParcel(parcelW, 0);
        parcelW.writeStrongBinder(hVar);
        A(2, parcelW);
    }
}
