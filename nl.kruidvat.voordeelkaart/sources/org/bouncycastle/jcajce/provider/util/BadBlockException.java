package org.bouncycastle.jcajce.provider.util;

import javax.crypto.BadPaddingException;

/* JADX INFO: loaded from: classes6.dex */
public class BadBlockException extends BadPaddingException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f58700a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58700a;
    }
}
