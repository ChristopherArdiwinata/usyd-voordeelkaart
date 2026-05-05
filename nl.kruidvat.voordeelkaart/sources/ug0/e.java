package ug0;

import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes6.dex */
public class e implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f76169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f76170b;

    public e(byte[] bArr) {
        this(bArr, null);
    }

    public e(byte[] bArr, byte[] bArr2) {
        this.f76169a = ti0.a.f(bArr);
        this.f76170b = ti0.a.f(bArr2);
    }
}
