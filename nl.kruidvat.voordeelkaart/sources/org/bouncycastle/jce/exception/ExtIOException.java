package org.bouncycastle.jce.exception;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ExtIOException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58704a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58704a;
    }
}
