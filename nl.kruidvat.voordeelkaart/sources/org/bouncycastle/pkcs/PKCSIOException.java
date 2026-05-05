package org.bouncycastle.pkcs;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class PKCSIOException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58714a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58714a;
    }
}
