package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
class l2 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f58588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f58589b = a();

    public l2(byte[] bArr) {
        this.f58588a = new n(bArr, true);
    }

    private Object a() {
        try {
            return this.f58588a.E();
        } catch (IOException e11) {
            throw new ASN1ParsingException("malformed ASN.1: " + e11, e11);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f58589b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f58589b;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f58589b = a();
        return obj;
    }
}
