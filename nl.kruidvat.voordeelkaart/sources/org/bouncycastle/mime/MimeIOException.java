package org.bouncycastle.mime;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class MimeIOException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58707a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58707a;
    }
}
