package org.bouncycastle.cert;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class CertIOException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58658a;

    public CertIOException(String str, Throwable th2) {
        super(str);
        this.f58658a = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58658a;
    }
}
