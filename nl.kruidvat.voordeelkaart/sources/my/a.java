package my;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: BarcodeMatrix.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f50115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f50116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f50117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f50118d;

    a(int i11, int i12) {
        b[] bVarArr = new b[i11];
        this.f50115a = bVarArr;
        int length = bVarArr.length;
        for (int i13 = 0; i13 < length; i13++) {
            this.f50115a[i13] = new b(((i12 + 4) * 17) + 1);
        }
        this.f50118d = i12 * 17;
        this.f50117c = i11;
        this.f50116b = -1;
    }

    b a() {
        return this.f50115a[this.f50116b];
    }

    public byte[][] b(int i11, int i12) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f50117c * i12, this.f50118d * i11);
        int i13 = this.f50117c * i12;
        for (int i14 = 0; i14 < i13; i14++) {
            bArr[(i13 - i14) - 1] = this.f50115a[i14 / i12].b(i11);
        }
        return bArr;
    }

    void c() {
        this.f50116b++;
    }
}
