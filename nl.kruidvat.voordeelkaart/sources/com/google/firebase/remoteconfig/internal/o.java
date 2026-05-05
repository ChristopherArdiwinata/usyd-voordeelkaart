package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: compiled from: ConfigGetParameterHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f20135e = Charset.forName(Constants.ENCODING);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Pattern f20136f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Pattern f20137g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.google.android.gms.common.util.d<String, g>> f20138a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f20139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f20140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f20141d;

    public o(Executor executor, f fVar, f fVar2) {
        this.f20139b = executor;
        this.f20140c = fVar;
        this.f20141d = fVar2;
    }

    private void c(final String str, final g gVar) {
        if (gVar == null) {
            return;
        }
        synchronized (this.f20138a) {
            try {
                for (final com.google.android.gms.common.util.d<String, g> dVar : this.f20138a) {
                    this.f20139b.execute(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            dVar.accept(str, gVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static g e(f fVar) {
        return fVar.f();
    }

    private static Set<String> f(f fVar) {
        HashSet hashSet = new HashSet();
        g gVarE = e(fVar);
        if (gVarE != null) {
            Iterator<String> itKeys = gVarE.g().keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    private static String g(f fVar, String str) {
        g gVarE = e(fVar);
        if (gVarE == null) {
            return null;
        }
        try {
            return gVarE.g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static void i(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    public void b(com.google.android.gms.common.util.d<String, g> dVar) {
        synchronized (this.f20138a) {
            this.f20138a.add(dVar);
        }
    }

    public Map<String, sw.j> d() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(f(this.f20140c));
        hashSet.addAll(f(this.f20141d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, h(str));
        }
        return map;
    }

    public sw.j h(String str) {
        String strG = g(this.f20140c, str);
        if (strG != null) {
            c(str, e(this.f20140c));
            return new w(strG, 2);
        }
        String strG2 = g(this.f20141d, str);
        if (strG2 != null) {
            return new w(strG2, 1);
        }
        i(str, "FirebaseRemoteConfigValue");
        return new w("", 0);
    }
}
