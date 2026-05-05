package org.bouncycastle.cert.cmp;

/* JADX INFO: loaded from: classes6.dex */
public class CMPRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58661a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58661a;
    }
}
