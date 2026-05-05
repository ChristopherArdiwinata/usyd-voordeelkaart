package org.bouncycastle.jce.provider;

/* JADX INFO: loaded from: classes6.dex */
public class AnnotatedException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58705a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58705a;
    }
}
