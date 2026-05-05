package ir;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import jr.s0;
import jr.v0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f39992a = "g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f39993b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f39994c = a.LEGACY;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public enum a {
        LEGACY,
        LATEST
    }

    private g() {
    }

    public static synchronized int a(@NonNull Context context) {
        return b(context, null, null);
    }

    public static synchronized int b(@NonNull Context context, a aVar, i iVar) {
        kq.q.m(context, "Context is null");
        Log.d(f39992a, "preferredRenderer: ".concat(String.valueOf(aVar)));
        if (!f39993b) {
            try {
                v0 v0VarA = s0.a(context, aVar);
                try {
                    b.c(v0VarA.f());
                    kr.c.b(v0VarA.j());
                    int i11 = 1;
                    f39993b = true;
                    if (aVar != null) {
                        int iOrdinal = aVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new RuntimeException(null, null);
                            }
                            i11 = 2;
                        }
                    } else {
                        i11 = 0;
                    }
                    try {
                        if (v0VarA.g() == 2) {
                            f39994c = a.LATEST;
                        }
                        v0VarA.Q0(sq.d.t3(context), i11);
                    } catch (RemoteException e11) {
                        Log.e(f39992a, "Failed to retrieve renderer type or log initialization.", e11);
                    }
                    Log.d(f39992a, "loadedRenderer: ".concat(String.valueOf(f39994c)));
                    if (iVar != null) {
                        iVar.a(f39994c);
                    }
                } catch (RemoteException e12) {
                    throw new RuntimeRemoteException(e12);
                }
            } catch (GooglePlayServicesNotAvailableException e13) {
                return e13.f15031a;
            }
        } else if (iVar != null) {
            iVar.a(f39994c);
        }
        return 0;
    }
}
