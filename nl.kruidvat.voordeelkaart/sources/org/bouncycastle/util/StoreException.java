package org.bouncycastle.util;

/* JADX INFO: loaded from: classes6.dex */
public class StoreException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58718a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58718a;
    }
}
