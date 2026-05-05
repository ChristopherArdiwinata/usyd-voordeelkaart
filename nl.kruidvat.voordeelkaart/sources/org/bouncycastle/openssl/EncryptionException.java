package org.bouncycastle.openssl;

/* JADX INFO: loaded from: classes6.dex */
public class EncryptionException extends PEMException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Throwable f58708b;

    @Override // org.bouncycastle.openssl.PEMException, java.lang.Throwable
    public Throwable getCause() {
        return this.f58708b;
    }
}
