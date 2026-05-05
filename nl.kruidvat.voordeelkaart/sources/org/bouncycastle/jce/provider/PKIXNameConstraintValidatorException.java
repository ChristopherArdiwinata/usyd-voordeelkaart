package org.bouncycastle.jce.provider;

/* JADX INFO: loaded from: classes6.dex */
public class PKIXNameConstraintValidatorException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58706a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58706a;
    }
}
