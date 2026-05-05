package org.bouncycastle.cert.crmf;

/* JADX INFO: loaded from: classes6.dex */
public class CRMFRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58663a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58663a;
    }
}
