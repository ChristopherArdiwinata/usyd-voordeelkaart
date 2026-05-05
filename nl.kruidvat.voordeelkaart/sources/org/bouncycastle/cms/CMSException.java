package org.bouncycastle.cms;

/* JADX INFO: loaded from: classes6.dex */
public class CMSException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Exception f58669a;

    public CMSException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58669a;
    }

    public CMSException(String str, Exception exc) {
        super(str);
        this.f58669a = exc;
    }
}
