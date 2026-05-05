package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.spec.InvalidKeySpecException;

/* JADX INFO: loaded from: classes6.dex */
public class ExtendedInvalidKeySpecException extends InvalidKeySpecException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58698a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58698a;
    }
}
