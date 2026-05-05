package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import wv.j;

/* JADX INFO: compiled from: GmsRpc.java */
/* JADX INFO: loaded from: classes4.dex */
class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f19724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f19725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gq.c f19726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final yv.b<rw.i> f19727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final yv.b<wv.j> f19728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zv.e f19729f;

    d0(com.google.firebase.f fVar, i0 i0Var, yv.b<rw.i> bVar, yv.b<wv.j> bVar2, zv.e eVar) {
        this(fVar, i0Var, new gq.c(fVar.k()), bVar, bVar2, eVar);
    }

    public static /* synthetic */ String a(d0 d0Var, sr.j jVar) {
        d0Var.getClass();
        return d0Var.g((Bundle) jVar.m(IOException.class));
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private sr.j<String> c(sr.j<Bundle> jVar) {
        return jVar.i(new androidx.privacysandbox.ads.adservices.measurement.g(), new sr.c() { // from class: com.google.firebase.messaging.c0
            @Override // sr.c
            public final Object a(sr.j jVar2) {
                return d0.a(this.f19709a, jVar2);
            }
        });
    }

    private String d() {
        try {
            return b(MessageDigest.getInstance("SHA-1").digest(this.f19724a.m().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String g(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean h(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private void i(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        j.a aVarB;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f19724a.n().c());
        bundle.putString("gmsv", Integer.toString(this.f19725b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f19725b.a());
        bundle.putString("app_ver_name", this.f19725b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((com.google.firebase.installations.f) sr.m.a(this.f19729f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException e11) {
            e = e11;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e12) {
            e = e12;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) sr.m.a(this.f19729f.getId()));
        bundle.putString("cliv", "fcm-25.0.1");
        wv.j jVar = this.f19728e.get();
        rw.i iVar = this.f19727d.get();
        if (jVar == null || iVar == null || (aVarB = jVar.b("fire-iid")) == j.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.b()));
        bundle.putString("Firebase-Client", iVar.a());
    }

    private sr.j<Bundle> k(String str, String str2, Bundle bundle) {
        try {
            i(str, str2, bundle);
            return this.f19726c.c(bundle);
        } catch (InterruptedException | ExecutionException e11) {
            return sr.m.e(e11);
        }
    }

    sr.j<gq.a> e() {
        return this.f19726c.a();
    }

    sr.j<String> f() {
        return c(k(i0.c(this.f19724a), "*", new Bundle()));
    }

    sr.j<Void> j(boolean z11) {
        return this.f19726c.d(z11);
    }

    sr.j<?> l(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return c(k(str, "/topics/" + str2, bundle));
    }

    sr.j<?> m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return c(k(str, "/topics/" + str2, bundle));
    }

    d0(com.google.firebase.f fVar, i0 i0Var, gq.c cVar, yv.b<rw.i> bVar, yv.b<wv.j> bVar2, zv.e eVar) {
        this.f19724a = fVar;
        this.f19725b = i0Var;
        this.f19726c = cVar;
        this.f19727d = bVar;
        this.f19728e = bVar2;
        this.f19729f = eVar;
    }
}
