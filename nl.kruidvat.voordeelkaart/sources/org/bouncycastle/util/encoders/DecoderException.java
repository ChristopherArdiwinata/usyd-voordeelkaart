package org.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes6.dex */
public class DecoderException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58720a;

    DecoderException(String str, Throwable th2) {
        super(str);
        this.f58720a = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58720a;
    }
}
