package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n8 implements r8 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ConcurrentMap f15548i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f15549j = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f15550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f15551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f15552c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile Map f15556g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ContentObserver f15553d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f15554e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f15555f = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f15557h = new ArrayList();

    private n8(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        ct.o.n(contentResolver);
        ct.o.n(uri);
        this.f15550a = contentResolver;
        this.f15551b = uri;
        this.f15552c = runnable;
    }

    public static n8 c(final ContentResolver contentResolver, final Uri uri, final Runnable runnable) {
        n8 n8Var = (n8) f15548i.computeIfAbsent(uri, new Function() { // from class: com.google.android.gms.internal.measurement.m8
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return n8.g(contentResolver, uri, runnable, (Uri) obj);
            }
        });
        try {
            if (!n8Var.f15554e) {
                return n8Var;
            }
            synchronized (n8Var) {
                try {
                    if (n8Var.f15554e) {
                        k8 k8Var = new k8(n8Var, null);
                        n8Var.f15550a.registerContentObserver(n8Var.f15551b, false, k8Var);
                        n8Var.f15553d = k8Var;
                        n8Var.f15554e = false;
                    }
                } finally {
                }
            }
            return n8Var;
        } catch (SecurityException unused) {
            return null;
        }
    }

    static void f() {
        Iterator it = f15548i.values().iterator();
        while (it.hasNext()) {
            n8 n8Var = (n8) it.next();
            synchronized (n8Var) {
                try {
                    if (n8Var.f15554e) {
                        n8Var.f15554e = false;
                    } else {
                        ContentObserver contentObserver = n8Var.f15553d;
                        if (contentObserver != null) {
                            n8Var.f15550a.unregisterContentObserver(contentObserver);
                            n8Var.f15553d = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            it.remove();
        }
    }

    static /* synthetic */ n8 g(ContentResolver contentResolver, Uri uri, Runnable runnable, Uri uri2) {
        return new n8(contentResolver, uri, runnable);
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public final /* bridge */ /* synthetic */ Object b(String str) {
        return (String) d().get(str);
    }

    public final Map d() {
        Map map;
        Map map2 = this.f15556g;
        if (map2 == null) {
            synchronized (this.f15555f) {
                map2 = this.f15556g;
                if (map2 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) r8.a(new q8() { // from class: com.google.android.gms.internal.measurement.l8
                                @Override // com.google.android.gms.internal.measurement.q8
                                public final /* synthetic */ Object zza() {
                                    return this.f15489a.h();
                                }
                            });
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException e11) {
                        Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e11);
                        map = Collections.EMPTY_MAP;
                    }
                    this.f15556g = map;
                    map2 = map;
                }
            }
        }
        return map2 != null ? map2 : Collections.EMPTY_MAP;
    }

    public final void e() {
        synchronized (this.f15555f) {
            this.f15556g = null;
            this.f15552c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f15557h.iterator();
                while (it.hasNext()) {
                    ((o8) it.next()).zza();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final /* synthetic */ Map h() {
        ContentResolver contentResolver = this.f15550a;
        Uri uri = this.f15551b;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return Collections.EMPTY_MAP;
            }
            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, f15549j, null, null, null);
            try {
                if (cursorQuery == null) {
                    Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                    return Collections.EMPTY_MAP;
                }
                int count = cursorQuery.getCount();
                if (count == 0) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                Map aVar = count <= 256 ? new f2.a(count) : new HashMap(count, 1.0f);
                while (cursorQuery.moveToNext()) {
                    aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
                }
                if (cursorQuery.isAfterLast()) {
                    cursorQuery.close();
                    return aVar;
                }
                Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                Map map2 = Collections.EMPTY_MAP;
                cursorQuery.close();
                return map2;
            } finally {
            }
        } catch (RemoteException e11) {
            Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e11);
            return Collections.EMPTY_MAP;
        } finally {
            contentProviderClientAcquireUnstableContentProviderClient.release();
        }
    }
}
