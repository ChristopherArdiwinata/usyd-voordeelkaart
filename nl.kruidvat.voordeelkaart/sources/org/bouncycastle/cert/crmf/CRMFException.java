package org.bouncycastle.cert.crmf;

/* JADX INFO: loaded from: classes6.dex */
public class CRMFException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58662a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58662a;
    }
}
