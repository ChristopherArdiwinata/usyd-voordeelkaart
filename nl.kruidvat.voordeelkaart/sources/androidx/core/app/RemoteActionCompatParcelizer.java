package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f6288a = (IconCompat) versionedParcel.v(remoteActionCompat.f6288a, 1);
        remoteActionCompat.f6289b = versionedParcel.l(remoteActionCompat.f6289b, 2);
        remoteActionCompat.f6290c = versionedParcel.l(remoteActionCompat.f6290c, 3);
        remoteActionCompat.f6291d = (PendingIntent) versionedParcel.r(remoteActionCompat.f6291d, 4);
        remoteActionCompat.f6292e = versionedParcel.h(remoteActionCompat.f6292e, 5);
        remoteActionCompat.f6293f = versionedParcel.h(remoteActionCompat.f6293f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.M(remoteActionCompat.f6288a, 1);
        versionedParcel.D(remoteActionCompat.f6289b, 2);
        versionedParcel.D(remoteActionCompat.f6290c, 3);
        versionedParcel.H(remoteActionCompat.f6291d, 4);
        versionedParcel.z(remoteActionCompat.f6292e, 5);
        versionedParcel.z(remoteActionCompat.f6293f, 6);
    }
}
