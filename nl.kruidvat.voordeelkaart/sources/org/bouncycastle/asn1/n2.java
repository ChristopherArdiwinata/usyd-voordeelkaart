package org.bouncycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
abstract class n2 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final InputStream f58601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58602b;

    n2(InputStream inputStream, int i11) {
        this.f58601a = inputStream;
        this.f58602b = i11;
    }

    int e() {
        return this.f58602b;
    }

    protected void f(boolean z11) {
        InputStream inputStream = this.f58601a;
        if (inputStream instanceof k2) {
            ((k2) inputStream).k(z11);
        }
    }
}
