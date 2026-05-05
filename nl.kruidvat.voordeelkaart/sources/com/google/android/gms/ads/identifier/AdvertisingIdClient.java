package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kq.q;
import uq.e;
import uq.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class AdvertisingIdClient {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f14971h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile AdvertisingIdClient f14972i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    hq.a f14973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f14974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f14975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f14976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    b f14977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f14978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f14979g;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@18.3.0 */
    public static final class Info {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f14981b;

        @Deprecated
        public Info(String str, boolean z11) {
            this.f14980a = str;
            this.f14981b = z11;
        }

        public String getId() {
            return this.f14980a;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.f14981b;
        }

        @NonNull
        public String toString() {
            String str = this.f14980a;
            int length = String.valueOf(str).length();
            boolean z11 = this.f14981b;
            StringBuilder sb2 = new StringBuilder(length + 2 + String.valueOf(z11).length());
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(z11);
            return sb2.toString();
        }
    }

    public AdvertisingIdClient(@NonNull Context context) {
        this(context, 30000L, false, false);
    }

    private final Info g(int i11) throws IOException {
        Info info;
        q.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            f();
            q.l(this.f14973a);
            q.l(this.f14974b);
            try {
                info = new Info(this.f14974b.e(), this.f14974b.N(true));
            } catch (RemoteException e11) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                throw new IOException("Remote exception", e11);
            }
        }
        c();
        return info;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.ads.identifier.AdvertisingIdClient.Info getAdvertisingIdInfo(@androidx.annotation.NonNull android.content.Context r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(android.content.Context):com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
    }

    protected final void b(boolean z11) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        IOException iOException;
        q.k("Calling this from your main thread can lead to deadlock");
        if (z11) {
            c();
        }
        synchronized (this) {
            try {
                if (this.f14975c) {
                    return;
                }
                Context context = this.f14978f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iH = com.google.android.gms.common.b.f().h(context, 12451000);
                    if (iH != 0 && iH != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    hq.a aVar = new hq.a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!pq.a.b().a(context, intent, aVar, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f14973a = aVar;
                        try {
                            try {
                                this.f14974b = e.w(aVar.a(10000L, TimeUnit.MILLISECONDS));
                                this.f14975c = true;
                            } catch (InterruptedException unused) {
                                throw new IOException("Interrupted exception");
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException(9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final void c() {
        synchronized (this.f14976d) {
            b bVar = this.f14977e;
            if (bVar != null) {
                bVar.f14985c.countDown();
                try {
                    this.f14977e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j11 = this.f14979g;
            if (j11 > 0) {
                this.f14977e = new b(this, j11);
            }
        }
    }

    public final void d() {
        q.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                Context context = this.f14978f;
                if (context == null || this.f14973a == null) {
                    return;
                }
                try {
                    if (this.f14975c) {
                        pq.a.b().c(context, this.f14973a);
                    }
                } catch (Throwable th2) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th2);
                }
                this.f14975c = false;
                this.f14974b = null;
                this.f14973a = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    final boolean e(Info info, boolean z11, float f11, long j11, String str, Throwable th2) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (info != null) {
            map.put("limit_ad_tracking", true != info.isLimitAdTrackingEnabled() ? d.R2 : "1");
            String id2 = info.getId();
            if (id2 != null) {
                map.put("ad_id_size", Integer.toString(id2.length()));
            }
        }
        if (th2 != null) {
            map.put("error", th2.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j11));
        new a(this, map).start();
        return true;
    }

    final synchronized void f() throws IOException {
        try {
            if (!this.f14975c) {
                try {
                    Log.d("AdvertisingIdClient", "AdvertisingIdClient is not bounded. Starting to bind it...");
                    b(false);
                    Log.d("AdvertisingIdClient", "AdvertisingIdClient is bounded");
                    if (!this.f14975c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e11) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e11);
                }
            }
        } finally {
        }
    }

    protected final void finalize() throws Throwable {
        d();
        super.finalize();
    }

    public AdvertisingIdClient(@NonNull Context context, long j11, boolean z11, boolean z12) {
        this.f14976d = new Object();
        q.l(context);
        this.f14978f = context.getApplicationContext();
        this.f14975c = false;
        this.f14979g = j11;
    }

    public static void a(boolean z11) {
    }
}
