package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class fa implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fa f15368b = new ea(nb.f15561b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15369a = 0;

    static {
        int i11 = s9.f15654a;
    }

    fa() {
    }

    public static fa h(byte[] bArr, int i11, int i12) {
        j(i11, i11 + i12, bArr.length);
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return new ea(bArr2);
    }

    static int j(int i11, int i12, int i13) {
        int i14 = i12 - i11;
        if ((i11 | i12 | i14 | (i13 - i12)) >= 0) {
            return i14;
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 21);
            sb2.append("Beginning index: ");
            sb2.append(i11);
            sb2.append(" < 0");
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i12 < i11) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 44 + String.valueOf(i12).length());
            sb3.append("Beginning index larger than ending index: ");
            sb3.append(i11);
            sb3.append(", ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(i12).length() + 15 + String.valueOf(i13).length());
        sb4.append("End index: ");
        sb4.append(i12);
        sb4.append(" >= ");
        sb4.append(i13);
        throw new IndexOutOfBoundsException(sb4.toString());
    }

    public abstract byte a(int i11);

    abstract byte b(int i11);

    public abstract int c();

    public abstract fa d(int i11, int i12);

    public abstract boolean equals(Object obj);

    abstract void f(w9 w9Var) throws IOException;

    protected abstract int g(int i11, int i12, int i13);

    public final int hashCode() {
        int iG = this.f15369a;
        if (iG == 0) {
            int iC = c();
            iG = g(iC, 0, iC);
            if (iG == 0) {
                iG = 1;
            }
            this.f15369a = iG;
        }
        return iG;
    }

    protected final int i() {
        return this.f15369a;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new y9(this);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(c()), c() <= 50 ? ed.a(this) : ed.a(d(0, 47)).concat("..."));
    }
}
