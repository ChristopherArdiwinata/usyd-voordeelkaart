package org.bouncycastle.jce.exception;

import java.security.cert.CertPathValidatorException;

/* JADX INFO: loaded from: classes6.dex */
public class ExtCertPathValidatorException extends CertPathValidatorException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58702a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58702a;
    }
}
