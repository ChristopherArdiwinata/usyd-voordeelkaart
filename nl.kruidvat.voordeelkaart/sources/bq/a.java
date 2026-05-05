package bq;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import mp.b;
import mp.c;

/* JADX INFO: compiled from: IGetInstallReferrerService.java */
/* JADX INFO: loaded from: classes4.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: bq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IGetInstallReferrerService.java */
    public static abstract class AbstractBinderC0170a extends b implements a {

        /* JADX INFO: renamed from: bq.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IGetInstallReferrerService.java */
        public static class C0171a extends mp.a implements a {
            C0171a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // bq.a
            public final Bundle r0(Bundle bundle) throws RemoteException {
                Parcel parcelW = w();
                c.b(parcelW, bundle);
                Parcel parcelA = A(parcelW);
                Bundle bundle2 = (Bundle) c.a(parcelA, Bundle.CREATOR);
                parcelA.recycle();
                return bundle2;
            }
        }

        public static a w(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0171a(iBinder);
        }
    }

    Bundle r0(Bundle bundle) throws RemoteException;
}
