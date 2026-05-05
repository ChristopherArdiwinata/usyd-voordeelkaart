package org.bouncycastle.eac;

/* JADX INFO: loaded from: classes6.dex */
public class EACException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58675a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58675a;
    }
}
