package com.google.firebase.remoteconfig.internal;

import com.adjust.sdk.Constants;

/* JADX INFO: compiled from: FirebaseRemoteConfigValueImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class w implements sw.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20201b;

    w(String str, int i11) {
        this.f20200a = str;
        this.f20201b = i11;
    }

    private String e() {
        return a().trim();
    }

    private void f() {
        if (this.f20200a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    @Override // sw.j
    public String a() {
        if (this.f20201b == 0) {
            return "";
        }
        f();
        return this.f20200a;
    }

    @Override // sw.j
    public long b() {
        if (this.f20201b == 0) {
            return 0L;
        }
        String strE = e();
        try {
            return Long.valueOf(strE).longValue();
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strE, Constants.LONG), e11);
        }
    }

    @Override // sw.j
    public double c() {
        if (this.f20201b == 0) {
            return 0.0d;
        }
        String strE = e();
        try {
            return Double.valueOf(strE).doubleValue();
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strE, "double"), e11);
        }
    }

    @Override // sw.j
    public boolean d() throws IllegalArgumentException {
        if (this.f20201b == 0) {
            return false;
        }
        String strE = e();
        if (o.f20136f.matcher(strE).matches()) {
            return true;
        }
        if (o.f20137g.matcher(strE).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strE, "boolean"));
    }

    @Override // sw.j
    public int g() {
        return this.f20201b;
    }
}
