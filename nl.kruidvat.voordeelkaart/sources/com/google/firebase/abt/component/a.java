package com.google.firebase.abt.component;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import zt.b;

/* JADX INFO: compiled from: AbtComponent.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, b> f18950a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f18951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yv.b<cu.a> f18952c;

    protected a(Context context, yv.b<cu.a> bVar) {
        this.f18951b = context;
        this.f18952c = bVar;
    }

    protected b a(String str) {
        return new b(this.f18951b, this.f18952c, str);
    }

    public synchronized b b(String str) {
        try {
            if (!this.f18950a.containsKey(str)) {
                this.f18950a.put(str, a(str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f18950a.get(str);
    }
}
