package com.google.firebase.perf.util;

import android.os.Bundle;

/* JADX INFO: compiled from: ImmutableBundle.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kw.a f20002b = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f20003a;

    public f() {
        this(new Bundle());
    }

    private g<Integer> d(String str) {
        if (!a(str)) {
            return g.a();
        }
        try {
            return g.b((Integer) this.f20003a.get(str));
        } catch (ClassCastException e11) {
            f20002b.b("Metadata key %s contains type other than int: %s", str, e11.getMessage());
            return g.a();
        }
    }

    public boolean a(String str) {
        return str != null && this.f20003a.containsKey(str);
    }

    public g<Boolean> b(String str) {
        if (!a(str)) {
            return g.a();
        }
        try {
            return g.b((Boolean) this.f20003a.get(str));
        } catch (ClassCastException e11) {
            f20002b.b("Metadata key %s contains type other than boolean: %s", str, e11.getMessage());
            return g.a();
        }
    }

    public g<Double> c(String str) {
        if (!a(str)) {
            return g.a();
        }
        Object obj = this.f20003a.get(str);
        if (obj == null) {
            return g.a();
        }
        if (obj instanceof Float) {
            return g.e(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return g.e((Double) obj);
        }
        f20002b.b("Metadata key %s contains type other than double: %s", str);
        return g.a();
    }

    public g<Long> e(String str) {
        return d(str).d() ? g.e(Long.valueOf(r3.c().intValue())) : g.a();
    }

    public f(Bundle bundle) {
        this.f20003a = (Bundle) bundle.clone();
    }
}
