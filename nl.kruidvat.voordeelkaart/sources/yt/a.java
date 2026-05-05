package yt;

import java.util.Arrays;
import xt.k;

/* JADX INFO: compiled from: Bytes.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f91206a;

    private a(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        this.f91206a = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, i12);
    }

    public static a a(byte[] bArr) {
        if (bArr != null) {
            return b(bArr, 0, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public static a b(byte[] bArr, int i11, int i12) {
        if (bArr != null) {
            return new a(bArr, i11, i12);
        }
        throw new NullPointerException("data must be non-null");
    }

    public int c() {
        return this.f91206a.length;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(((a) obj).f91206a, this.f91206a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f91206a);
    }

    public String toString() {
        return "Bytes(" + k.b(this.f91206a) + ")";
    }
}
