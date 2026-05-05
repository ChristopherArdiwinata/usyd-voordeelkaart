package org.bouncycastle.openssl;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class PEMException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Exception f58709a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58709a;
    }
}
