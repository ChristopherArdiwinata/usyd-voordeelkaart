package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes6.dex */
public class BaseWrapCipher$InvalidKeyOrParametersException extends InvalidKeyException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f58699a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58699a;
    }
}
