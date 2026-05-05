package org.bouncycastle.crypto.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class CipherIOException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f58673a;

    public CipherIOException(String str, Throwable th2) {
        super(str);
        this.f58673a = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58673a;
    }
}
