package l20;

import android.graphics.Path;
import android.graphics.PointF;
import g20.k;
import java.util.Arrays;

/* JADX INFO: compiled from: PDRectangle.java */
/* JADX INFO: loaded from: classes5.dex */
public class g implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f45765b = new g(612.0f, 792.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f45766c = new g(612.0f, 1008.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f45767d = new g(2383.937f, 3370.3938f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f45768e = new g(1683.7795f, 2383.937f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f45769f = new g(1190.5513f, 1683.7795f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f45770g = new g(841.8898f, 1190.5513f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f45771h = new g(595.27563f, 841.8898f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f45772i = new g(419.52756f, 595.27563f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f45773j = new g(297.63782f, 419.52756f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.a f45774a;

    public g() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public boolean a(float f11, float f12) {
        return f11 >= d() && f11 <= f() && f12 >= e() && f12 <= g();
    }

    public g20.a b() {
        return this.f45774a;
    }

    public float c() {
        return g() - e();
    }

    public float d() {
        return ((k) this.f45774a.X0(0)).r0();
    }

    @Override // l20.c
    public g20.b d0() {
        return this.f45774a;
    }

    public float e() {
        return ((k) this.f45774a.X0(1)).r0();
    }

    public float f() {
        return ((k) this.f45774a.X0(2)).r0();
    }

    public float g() {
        return ((k) this.f45774a.X0(3)).r0();
    }

    public float h() {
        return f() - d();
    }

    public void i(float f11) {
        this.f45774a.W1(0, new g20.f(f11));
    }

    public void j(float f11) {
        this.f45774a.W1(1, new g20.f(f11));
    }

    public void k(float f11) {
        this.f45774a.W1(2, new g20.f(f11));
    }

    public void l(float f11) {
        this.f45774a.W1(3, new g20.f(f11));
    }

    public Path m() {
        float fD = d();
        float fE = e();
        float f11 = f();
        float fG = g();
        Path path = new Path();
        path.moveTo(fD, fE);
        path.lineTo(f11, fE);
        path.lineTo(f11, fG);
        path.lineTo(fD, fG);
        path.close();
        return path;
    }

    public Path n(a30.c cVar) {
        float fD = d();
        float fE = e();
        float f11 = f();
        float fG = g();
        PointF pointFW = cVar.w(fD, fE);
        PointF pointFW2 = cVar.w(f11, fE);
        PointF pointFW3 = cVar.w(f11, fG);
        PointF pointFW4 = cVar.w(fD, fG);
        Path path = new Path();
        path.moveTo(pointFW.x, pointFW.y);
        path.lineTo(pointFW2.x, pointFW2.y);
        path.lineTo(pointFW3.x, pointFW3.y);
        path.lineTo(pointFW4.x, pointFW4.y);
        path.close();
        return path;
    }

    public String toString() {
        return "[" + d() + "," + e() + "," + f() + "," + g() + "]";
    }

    public g(float f11, float f12) {
        this(0.0f, 0.0f, f11, f12);
    }

    public g(float f11, float f12, float f13, float f14) {
        g20.a aVar = new g20.a();
        this.f45774a = aVar;
        aVar.A0(new g20.f(f11));
        aVar.A0(new g20.f(f12));
        aVar.A0(new g20.f(f11 + f13));
        aVar.A0(new g20.f(f12 + f14));
    }

    public g(z10.a aVar) {
        g20.a aVar2 = new g20.a();
        this.f45774a = aVar2;
        aVar2.A0(new g20.f(aVar.b()));
        aVar2.A0(new g20.f(aVar.c()));
        aVar2.A0(new g20.f(aVar.d()));
        aVar2.A0(new g20.f(aVar.e()));
    }

    public g(g20.a aVar) {
        float[] fArrCopyOf = Arrays.copyOf(aVar.Y1(), 4);
        g20.a aVar2 = new g20.a();
        this.f45774a = aVar2;
        aVar2.A0(new g20.f(Math.min(fArrCopyOf[0], fArrCopyOf[2])));
        aVar2.A0(new g20.f(Math.min(fArrCopyOf[1], fArrCopyOf[3])));
        aVar2.A0(new g20.f(Math.max(fArrCopyOf[0], fArrCopyOf[2])));
        aVar2.A0(new g20.f(Math.max(fArrCopyOf[1], fArrCopyOf[3])));
    }
}
