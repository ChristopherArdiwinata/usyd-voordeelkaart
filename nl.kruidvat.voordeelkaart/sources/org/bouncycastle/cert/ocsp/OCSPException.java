package org.bouncycastle.cert.ocsp;

/* JADX INFO: loaded from: classes6.dex */
public class OCSPException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58665a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58665a;
    }
}
