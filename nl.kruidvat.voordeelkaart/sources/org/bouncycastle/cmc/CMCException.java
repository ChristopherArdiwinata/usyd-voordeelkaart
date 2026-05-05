package org.bouncycastle.cmc;

/* JADX INFO: loaded from: classes6.dex */
public class CMCException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f58667a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58667a;
    }
}
