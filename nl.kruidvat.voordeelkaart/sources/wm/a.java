package wm;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import hm.f;

/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f84318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f84319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f84320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f84321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f84322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f84323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f84324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f84325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f84326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f84327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f84328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f84329l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f84330m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f84331n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f84332o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f84333p;

    public a(f fVar, T t11, T t12, Interpolator interpolator, float f11, Float f12) {
        this.f84326i = -3987645.8f;
        this.f84327j = -3987645.8f;
        this.f84328k = 784923401;
        this.f84329l = 784923401;
        this.f84330m = Float.MIN_VALUE;
        this.f84331n = Float.MIN_VALUE;
        this.f84332o = null;
        this.f84333p = null;
        this.f84318a = fVar;
        this.f84319b = t11;
        this.f84320c = t12;
        this.f84321d = interpolator;
        this.f84322e = null;
        this.f84323f = null;
        this.f84324g = f11;
        this.f84325h = f12;
    }

    public boolean a(float f11) {
        return f11 >= f() && f11 < c();
    }

    public a<T> b(T t11, T t12) {
        return new a<>(t11, t12);
    }

    public float c() {
        if (this.f84318a == null) {
            return 1.0f;
        }
        if (this.f84331n == Float.MIN_VALUE) {
            if (this.f84325h == null) {
                this.f84331n = 1.0f;
            } else {
                float f11 = f();
                this.f84331n = (float) (((double) f11) + (((double) (this.f84325h.floatValue() - this.f84324g)) / ((double) this.f84318a.e())));
            }
        }
        return this.f84331n;
    }

    public float d() {
        if (this.f84327j == -3987645.8f) {
            this.f84327j = ((Float) this.f84320c).floatValue();
        }
        return this.f84327j;
    }

    public int e() {
        if (this.f84329l == 784923401) {
            this.f84329l = ((Integer) this.f84320c).intValue();
        }
        return this.f84329l;
    }

    public float f() {
        f fVar = this.f84318a;
        if (fVar == null) {
            return 0.0f;
        }
        if (this.f84330m == Float.MIN_VALUE) {
            this.f84330m = (this.f84324g - fVar.p()) / this.f84318a.e();
        }
        return this.f84330m;
    }

    public float g() {
        if (this.f84326i == -3987645.8f) {
            this.f84326i = ((Float) this.f84319b).floatValue();
        }
        return this.f84326i;
    }

    public int h() {
        if (this.f84328k == 784923401) {
            this.f84328k = ((Integer) this.f84319b).intValue();
        }
        return this.f84328k;
    }

    public boolean i() {
        return this.f84321d == null && this.f84322e == null && this.f84323f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f84319b + ", endValue=" + this.f84320c + ", startFrame=" + this.f84324g + ", endFrame=" + this.f84325h + ", interpolator=" + this.f84321d + '}';
    }

    public a(f fVar, T t11, T t12, Interpolator interpolator, Interpolator interpolator2, float f11, Float f12) {
        this.f84326i = -3987645.8f;
        this.f84327j = -3987645.8f;
        this.f84328k = 784923401;
        this.f84329l = 784923401;
        this.f84330m = Float.MIN_VALUE;
        this.f84331n = Float.MIN_VALUE;
        this.f84332o = null;
        this.f84333p = null;
        this.f84318a = fVar;
        this.f84319b = t11;
        this.f84320c = t12;
        this.f84321d = null;
        this.f84322e = interpolator;
        this.f84323f = interpolator2;
        this.f84324g = f11;
        this.f84325h = f12;
    }

    protected a(f fVar, T t11, T t12, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f11, Float f12) {
        this.f84326i = -3987645.8f;
        this.f84327j = -3987645.8f;
        this.f84328k = 784923401;
        this.f84329l = 784923401;
        this.f84330m = Float.MIN_VALUE;
        this.f84331n = Float.MIN_VALUE;
        this.f84332o = null;
        this.f84333p = null;
        this.f84318a = fVar;
        this.f84319b = t11;
        this.f84320c = t12;
        this.f84321d = interpolator;
        this.f84322e = interpolator2;
        this.f84323f = interpolator3;
        this.f84324g = f11;
        this.f84325h = f12;
    }

    public a(T t11) {
        this.f84326i = -3987645.8f;
        this.f84327j = -3987645.8f;
        this.f84328k = 784923401;
        this.f84329l = 784923401;
        this.f84330m = Float.MIN_VALUE;
        this.f84331n = Float.MIN_VALUE;
        this.f84332o = null;
        this.f84333p = null;
        this.f84318a = null;
        this.f84319b = t11;
        this.f84320c = t11;
        this.f84321d = null;
        this.f84322e = null;
        this.f84323f = null;
        this.f84324g = Float.MIN_VALUE;
        this.f84325h = Float.valueOf(Float.MAX_VALUE);
    }

    private a(T t11, T t12) {
        this.f84326i = -3987645.8f;
        this.f84327j = -3987645.8f;
        this.f84328k = 784923401;
        this.f84329l = 784923401;
        this.f84330m = Float.MIN_VALUE;
        this.f84331n = Float.MIN_VALUE;
        this.f84332o = null;
        this.f84333p = null;
        this.f84318a = null;
        this.f84319b = t11;
        this.f84320c = t12;
        this.f84321d = null;
        this.f84322e = null;
        this.f84323f = null;
        this.f84324g = Float.MIN_VALUE;
        this.f84325h = Float.valueOf(Float.MAX_VALUE);
    }
}
