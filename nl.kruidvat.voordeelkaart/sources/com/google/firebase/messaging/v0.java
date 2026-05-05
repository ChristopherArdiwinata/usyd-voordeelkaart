package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SharedPreferencesQueue.java */
/* JADX INFO: loaded from: classes4.dex */
final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f19806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19808c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f19810e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ArrayDeque<String> f19809d = new ArrayDeque<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19811f = false;

    private v0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f19806a = sharedPreferences;
        this.f19807b = str;
        this.f19808c = str2;
        this.f19810e = executor;
    }

    private boolean b(boolean z11) {
        if (z11 && !this.f19811f) {
            i();
        }
        return z11;
    }

    static v0 c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        v0 v0Var = new v0(sharedPreferences, str, str2, executor);
        v0Var.d();
        return v0Var;
    }

    private void d() {
        synchronized (this.f19809d) {
            try {
                this.f19809d.clear();
                String string = this.f19806a.getString(this.f19807b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f19808c)) {
                    String[] strArrSplit = string.split(this.f19808c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f19809d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        synchronized (this.f19809d) {
            this.f19806a.edit().putString(this.f19807b, g()).commit();
        }
    }

    private void i() {
        this.f19810e.execute(new Runnable() { // from class: com.google.firebase.messaging.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.f19804a.h();
            }
        });
    }

    public String e() {
        String strPeek;
        synchronized (this.f19809d) {
            strPeek = this.f19809d.peek();
        }
        return strPeek;
    }

    public boolean f(Object obj) {
        boolean zB;
        synchronized (this.f19809d) {
            zB = b(this.f19809d.remove(obj));
        }
        return zB;
    }

    @NonNull
    public String g() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f19809d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(this.f19808c);
        }
        return sb2.toString();
    }
}
