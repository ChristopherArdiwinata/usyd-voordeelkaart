package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes6.dex */
public class ASN1ParsingException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58515a;

    public ASN1ParsingException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58515a;
    }

    public ASN1ParsingException(String str, Throwable th2) {
        super(str);
        this.f58515a = th2;
    }
}
