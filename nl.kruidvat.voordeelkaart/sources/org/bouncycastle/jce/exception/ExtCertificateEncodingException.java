package org.bouncycastle.jce.exception;

import java.security.cert.CertificateEncodingException;

/* JADX INFO: loaded from: classes6.dex */
public class ExtCertificateEncodingException extends CertificateEncodingException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58703a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58703a;
    }
}
