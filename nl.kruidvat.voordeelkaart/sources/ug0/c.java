package ug0;

import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class c implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f76163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f76164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f76165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f76166d;

    public c(b bVar, byte[] bArr) {
        if (bArr.length != 64) {
            throw new IllegalArgumentException("incorrect length for seed");
        }
        this.f76166d = true;
        this.f76165c = bVar;
        this.f76163a = ti0.a.f(bArr);
        this.f76164b = null;
    }

    public b a() {
        return this.f76165c;
    }

    public byte[] b() {
        if (e()) {
            throw new IllegalStateException("KeySpec represents seed");
        }
        return ti0.a.f(this.f76163a);
    }

    public byte[] c() {
        if (e()) {
            throw new IllegalStateException("KeySpec represents long form");
        }
        return ti0.a.f(this.f76164b);
    }

    public byte[] d() {
        if (e()) {
            return ti0.a.f(this.f76163a);
        }
        throw new IllegalStateException("KeySpec represents long form");
    }

    public boolean e() {
        return this.f76166d;
    }

    public c(b bVar, byte[] bArr, byte[] bArr2) {
        this.f76166d = false;
        this.f76165c = bVar;
        this.f76163a = ti0.a.f(bArr);
        this.f76164b = ti0.a.f(bArr2);
    }
}
