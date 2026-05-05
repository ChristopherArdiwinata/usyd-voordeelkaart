package org.bouncycastle.jce.exception;

import java.security.cert.CertPathBuilderException;

/* JADX INFO: loaded from: classes6.dex */
public class ExtCertPathBuilderException extends CertPathBuilderException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58701a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58701a;
    }
}
