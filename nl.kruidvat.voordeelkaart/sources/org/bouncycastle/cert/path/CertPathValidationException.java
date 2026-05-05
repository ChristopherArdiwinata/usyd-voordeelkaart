package org.bouncycastle.cert.path;

/* JADX INFO: loaded from: classes6.dex */
public class CertPathValidationException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Exception f58666a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58666a;
    }
}
