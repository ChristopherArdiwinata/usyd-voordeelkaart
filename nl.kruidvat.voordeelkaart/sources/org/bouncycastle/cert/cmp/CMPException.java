package org.bouncycastle.cert.cmp;

/* JADX INFO: loaded from: classes6.dex */
public class CMPException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58660a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58660a;
    }
}
