package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h8 implements e8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f15404a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f15405b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f15406c = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap f15407d = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f15408e = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f15409f = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f15410g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15411h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String[] f15412i = new String[0];

    @Override // com.google.android.gms.internal.measurement.e8
    public final String a(ContentResolver contentResolver, String str, String str2) {
        String string;
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                String str3 = null;
                if (this.f15405b == null) {
                    this.f15404a.set(false);
                    this.f15405b = new HashMap(16, 1.0f);
                    this.f15410g = new Object();
                    contentResolver.registerContentObserver(d8.f15324a, true, new g8(this, null));
                } else if (this.f15404a.getAndSet(false)) {
                    this.f15405b.clear();
                    this.f15406c.clear();
                    this.f15407d.clear();
                    this.f15408e.clear();
                    this.f15409f.clear();
                    this.f15410g = new Object();
                    this.f15411h = false;
                }
                Object obj = this.f15410g;
                if (this.f15405b.containsKey(str)) {
                    String str4 = (String) this.f15405b.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                try {
                    Uri uri = d8.f15324a;
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            throw new zzjk("Unable to acquire ContentProviderClient");
                        }
                        try {
                            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                            try {
                                if (cursorQuery == null) {
                                    throw new zzjk("ContentProvider query returned null cursor");
                                }
                                if (cursorQuery.moveToFirst()) {
                                    string = cursorQuery.getString(1);
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                } else {
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                    string = null;
                                }
                                if (string != null && string.equals(null)) {
                                    string = null;
                                }
                                synchronized (this) {
                                    try {
                                        if (obj == this.f15410g) {
                                            this.f15405b.put(str, string);
                                        }
                                    } finally {
                                    }
                                }
                                if (string != null) {
                                    return string;
                                }
                                return null;
                            } finally {
                            }
                        } catch (RemoteException e11) {
                            throw new zzjk("ContentProvider query failed", e11);
                        }
                    } catch (Throwable th2) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th2;
                    }
                } catch (zzjk unused) {
                    return null;
                }
            } finally {
            }
        }
    }

    final /* synthetic */ AtomicBoolean b() {
        return this.f15404a;
    }
}
