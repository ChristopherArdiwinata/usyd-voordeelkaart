package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ASN1Exception extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58514a;

    ASN1Exception(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58514a;
    }

    ASN1Exception(String str, Throwable th2) {
        super(str);
        this.f58514a = th2;
    }
}
