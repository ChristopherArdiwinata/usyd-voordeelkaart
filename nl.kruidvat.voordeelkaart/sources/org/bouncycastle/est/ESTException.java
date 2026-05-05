package org.bouncycastle.est;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ESTException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58678b;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58677a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + " HTTP Status Code: " + this.f58678b;
    }
}
