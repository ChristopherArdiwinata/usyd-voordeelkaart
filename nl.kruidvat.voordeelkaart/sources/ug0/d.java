package ug0;

import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class d implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f76167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f76168b;

    public d(b bVar, byte[] bArr) {
        this.f76167a = bVar;
        this.f76168b = ti0.a.f(bArr);
    }

    public b a() {
        return this.f76167a;
    }

    public byte[] b() {
        return ti0.a.f(this.f76168b);
    }
}
