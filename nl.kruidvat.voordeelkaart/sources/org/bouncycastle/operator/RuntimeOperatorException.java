package org.bouncycastle.operator;

/* JADX INFO: loaded from: classes6.dex */
public class RuntimeOperatorException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58712a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58712a;
    }
}
