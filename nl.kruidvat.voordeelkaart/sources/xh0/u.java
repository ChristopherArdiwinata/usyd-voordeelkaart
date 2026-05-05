package xh0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public final class u implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87554b;

    protected u(int i11, byte[] bArr) {
        this.f87553a = i11;
        this.f87554b = bArr;
    }

    public int a() {
        return this.f87553a;
    }

    public byte[] b() {
        return a0.c(this.f87554b);
    }
}
