package b0;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.modiface.mfecommon.utils.h;

/* JADX INFO: compiled from: INotificationSideChannel.java */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f9308d = "android$support$v4$app$INotificationSideChannel".replace('$', h.f20778d);

    /* JADX INFO: renamed from: b0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: INotificationSideChannel.java */
    public static abstract class AbstractBinderC0148a extends Binder implements a {

        /* JADX INFO: renamed from: b0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: INotificationSideChannel.java */
        private static class C0149a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f9309a;

            C0149a(IBinder iBinder) {
                this.f9309a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f9309a;
            }

            @Override // b0.a
            public void i3(String str, int i11, String str2, Notification notification) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f9308d);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str2);
                    b.b(parcelObtain, notification, 0);
                    this.f9309a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static a w(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.f9308d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0149a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: compiled from: INotificationSideChannel.java */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void b(Parcel parcel, T t11, int i11) {
            if (t11 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t11.writeToParcel(parcel, i11);
            }
        }
    }

    void i3(String str, int i11, String str2, Notification notification) throws RemoteException;
}
