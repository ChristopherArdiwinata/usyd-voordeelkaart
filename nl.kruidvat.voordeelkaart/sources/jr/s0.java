package jr;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import ir.g;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42670a = "s0";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f42671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile v0 f42672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Queue f42673d = new ConcurrentLinkedQueue();

    public static v0 a(Context context, g.a aVar) throws GooglePlayServicesNotAvailableException {
        kq.q.l(context);
        String str = f42670a;
        Log.d(str, "preferredRenderer: ".concat(String.valueOf(aVar)));
        if (f42672c == null) {
            int iG = com.google.android.gms.common.c.g(context, 13400000);
            if (iG != 0) {
                throw new GooglePlayServicesNotAvailableException(iG);
            }
            f42672c = d(context, aVar);
            try {
                int iG2 = f42672c.g();
                String packageName = context.getPackageName();
                if (iG2 != 2 || packageName.equals("com.google.android.apps.photos")) {
                    Log.d(str, "not early loading native code");
                } else {
                    Log.d(str, "early loading native code");
                    try {
                        f42672c.M(sq.d.t3(c(context, aVar)));
                    } catch (RemoteException e11) {
                        throw new RuntimeRemoteException(e11);
                    } catch (UnsatisfiedLinkError unused) {
                        Log.w(f42670a, "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                        f42671b = null;
                        f42672c = d(context, g.a.LEGACY);
                    }
                }
                try {
                    v0 v0Var = f42672c;
                    Context contextC = c(context, aVar);
                    Objects.requireNonNull(contextC);
                    v0Var.Y0(sq.d.t3(contextC.getResources()), 20000000);
                    while (true) {
                        Queue queue = f42673d;
                        if (queue.isEmpty()) {
                            break;
                        }
                        try {
                            ((ir.s) kq.q.l((ir.s) queue.poll())).a(f42672c);
                        } catch (RemoteException e12) {
                            throw new RuntimeRemoteException(e12);
                        }
                    }
                } catch (RemoteException e13) {
                    throw new RuntimeRemoteException(e13);
                }
            } catch (RemoteException e14) {
                throw new RuntimeRemoteException(e14);
            }
        }
        return f42672c;
    }

    private static Context b(Exception exc, Context context) {
        Log.e(f42670a, "Failed to load maps module, use pre-Chimera", exc);
        return com.google.android.gms.common.c.d(context);
    }

    private static Context c(Context context, g.a aVar) {
        Context contextB;
        Context context2 = f42671b;
        if (context2 != null) {
            return context2;
        }
        String str = aVar == g.a.LEGACY ? "com.google.android.gms.maps_legacy_dynamite" : "com.google.android.gms.maps_core_dynamite";
        try {
            contextB = DynamiteModule.e(context, DynamiteModule.f15173b, str).b();
        } catch (Exception e11) {
            if (str.equals("com.google.android.gms.maps_dynamite")) {
                contextB = b(e11, context);
            } else {
                try {
                    Log.d(f42670a, "Attempting to load maps_dynamite again.");
                    contextB = DynamiteModule.e(context, DynamiteModule.f15173b, "com.google.android.gms.maps_dynamite").b();
                } catch (Exception e12) {
                    contextB = b(e12, context);
                }
            }
        }
        f42671b = contextB;
        if (contextB != null) {
            return contextB;
        }
        throw new RuntimeException("Unable to load maps module, maps container context is null");
    }

    private static v0 d(Context context, g.a aVar) {
        Log.i(f42670a, "Making Creator dynamically");
        try {
            IBinder iBinder = (IBinder) e(((ClassLoader) kq.q.l(c(context, aVar).getClassLoader())).loadClass("com.google.android.gms.maps.internal.CreatorImpl"));
            if (iBinder == null) {
                throw new RuntimeException("Unable to load maps module, IBinder for com.google.android.gms.maps.internal.CreatorImpl is null");
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
            return iInterfaceQueryLocalInterface instanceof v0 ? (v0) iInterfaceQueryLocalInterface : new u0(iBinder);
        } catch (ClassNotFoundException e11) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e11);
        }
    }

    private static Object e(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e11) {
            throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()), e11);
        } catch (InstantiationException e12) {
            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls.getName()), e12);
        }
    }
}
