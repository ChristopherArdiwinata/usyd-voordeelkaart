package r6;

import java.util.Arrays;

/* JADX INFO: compiled from: TypedBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int[] f64714a = new int[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f64715b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f64716c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f64717d = new int[10];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float[] f64718e = new float[10];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f64719f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int[] f64720g = new int[5];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String[] f64721h = new String[5];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f64722i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int[] f64723j = new int[4];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean[] f64724k = new boolean[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f64725l = 0;

    public void a(int i11, float f11) {
        int i12 = this.f64719f;
        int[] iArr = this.f64717d;
        if (i12 >= iArr.length) {
            this.f64717d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f64718e;
            this.f64718e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f64717d;
        int i13 = this.f64719f;
        iArr2[i13] = i11;
        float[] fArr2 = this.f64718e;
        this.f64719f = i13 + 1;
        fArr2[i13] = f11;
    }

    public void b(int i11, int i12) {
        int i13 = this.f64716c;
        int[] iArr = this.f64714a;
        if (i13 >= iArr.length) {
            this.f64714a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f64715b;
            this.f64715b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f64714a;
        int i14 = this.f64716c;
        iArr3[i14] = i11;
        int[] iArr4 = this.f64715b;
        this.f64716c = i14 + 1;
        iArr4[i14] = i12;
    }

    public void c(int i11, String str) {
        int i12 = this.f64722i;
        int[] iArr = this.f64720g;
        if (i12 >= iArr.length) {
            this.f64720g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f64721h;
            this.f64721h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f64720g;
        int i13 = this.f64722i;
        iArr2[i13] = i11;
        String[] strArr2 = this.f64721h;
        this.f64722i = i13 + 1;
        strArr2[i13] = str;
    }

    public String toString() {
        return "TypedBundle{mCountInt=" + this.f64716c + ", mCountFloat=" + this.f64719f + ", mCountString=" + this.f64722i + ", mCountBoolean=" + this.f64725l + '}';
    }
}
