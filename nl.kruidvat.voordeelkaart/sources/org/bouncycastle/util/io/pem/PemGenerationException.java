package org.bouncycastle.util.io.pem;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class PemGenerationException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58725a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58725a;
    }
}
