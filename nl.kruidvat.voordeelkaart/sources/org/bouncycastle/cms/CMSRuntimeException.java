package org.bouncycastle.cms;

/* JADX INFO: loaded from: classes6.dex */
public class CMSRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Exception f58670a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58670a;
    }
}
