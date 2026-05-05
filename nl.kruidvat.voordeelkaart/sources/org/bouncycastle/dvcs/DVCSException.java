package org.bouncycastle.dvcs;

/* JADX INFO: loaded from: classes6.dex */
public class DVCSException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58674a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58674a;
    }
}
