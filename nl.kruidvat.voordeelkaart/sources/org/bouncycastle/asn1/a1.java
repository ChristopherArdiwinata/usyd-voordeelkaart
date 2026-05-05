package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
class a1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f58521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f58522b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f58523c;

    a1(b0 b0Var) {
        this.f58521a = b0Var;
    }

    private v e() throws IOException {
        f fVarG = this.f58521a.g();
        if (fVarG == null) {
            return null;
        }
        if (fVarG instanceof v) {
            return (v) fVarG;
        }
        throw new IOException("unknown object encountered: " + fVarG.getClass());
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        v vVarE;
        if (this.f58523c == null) {
            if (!this.f58522b || (vVarE = e()) == null) {
                return -1;
            }
            this.f58522b = false;
            this.f58523c = vVarE.a();
        }
        while (true) {
            int i11 = this.f58523c.read();
            if (i11 >= 0) {
                return i11;
            }
            v vVarE2 = e();
            if (vVarE2 == null) {
                this.f58523c = null;
                return -1;
            }
            this.f58523c = vVarE2.a();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        v vVarE;
        int i13 = 0;
        if (this.f58523c == null) {
            if (!this.f58522b || (vVarE = e()) == null) {
                return -1;
            }
            this.f58522b = false;
            this.f58523c = vVarE.a();
        }
        while (true) {
            int i14 = this.f58523c.read(bArr, i11 + i13, i12 - i13);
            if (i14 >= 0) {
                i13 += i14;
                if (i13 == i12) {
                    return i13;
                }
            } else {
                v vVarE2 = e();
                if (vVarE2 == null) {
                    this.f58523c = null;
                    if (i13 < 1) {
                        return -1;
                    }
                    return i13;
                }
                this.f58523c = vVarE2.a();
            }
        }
    }
}
