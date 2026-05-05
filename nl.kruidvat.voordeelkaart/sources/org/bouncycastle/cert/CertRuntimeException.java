package org.bouncycastle.cert;

/* JADX INFO: loaded from: classes6.dex */
public class CertRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58659a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58659a;
    }
}
