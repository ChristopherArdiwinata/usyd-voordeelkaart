package org.bouncycastle.eac;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class EACIOException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58676a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58676a;
    }
}
