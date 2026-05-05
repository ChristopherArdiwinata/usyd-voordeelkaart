package org.bouncycastle.cert;

/* JADX INFO: loaded from: classes6.dex */
public class CertException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58657a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58657a;
    }
}
