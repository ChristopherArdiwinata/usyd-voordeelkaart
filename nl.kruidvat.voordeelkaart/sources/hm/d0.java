package hm;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: LottieImageAsset.java */
/* JADX INFO: loaded from: classes3.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f35402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f35403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f35404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f35405f;

    public d0(int i11, int i12, String str, String str2, String str3) {
        this.f35400a = i11;
        this.f35401b = i12;
        this.f35402c = str;
        this.f35403d = str2;
        this.f35404e = str3;
    }

    public d0 a(float f11) {
        d0 d0Var = new d0((int) (this.f35400a * f11), (int) (this.f35401b * f11), this.f35402c, this.f35403d, this.f35404e);
        Bitmap bitmap = this.f35405f;
        if (bitmap != null) {
            d0Var.g(Bitmap.createScaledBitmap(bitmap, d0Var.f35400a, d0Var.f35401b, true));
        }
        return d0Var;
    }

    public Bitmap b() {
        return this.f35405f;
    }

    public String c() {
        return this.f35403d;
    }

    public int d() {
        return this.f35401b;
    }

    public String e() {
        return this.f35402c;
    }

    public int f() {
        return this.f35400a;
    }

    public void g(Bitmap bitmap) {
        this.f35405f = bitmap;
    }
}
