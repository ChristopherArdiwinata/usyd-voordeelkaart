package org.bouncycastle.operator;

/* JADX INFO: loaded from: classes6.dex */
public class OperatorException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58710a;

    public OperatorException(String str, Throwable th2) {
        super(str);
        this.f58710a = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58710a;
    }
}
