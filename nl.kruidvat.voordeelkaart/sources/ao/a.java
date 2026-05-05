package ao;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import ao.a;
import com.bumptech.glide.load.resource.bitmap.r;
import com.bumptech.glide.load.resource.bitmap.t;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Map;

/* JADX INFO: compiled from: BaseRequestOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private Resources.Theme A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8779a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f8783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f8785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8786h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8791m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f8793o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8794p;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f8798y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8780b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private ln.a f8781c = ln.a.f48710e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private com.bumptech.glide.g f8782d = com.bumptech.glide.g.NORMAL;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8787i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8788j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8789k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    private jn.e f8790l = eo.a.c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8792n = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private jn.g f8795q = new jn.g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private Map<Class<?>, jn.k<?>> f8796r = new fo.b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private Class<?> f8797x = Object.class;
    private boolean E = true;

    private boolean M(int i11) {
        return N(this.f8779a, i11);
    }

    private static boolean N(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    @NonNull
    private T W(@NonNull com.bumptech.glide.load.resource.bitmap.l lVar, @NonNull jn.k<Bitmap> kVar) {
        return (T) f0(lVar, kVar, false);
    }

    @NonNull
    private T e0(@NonNull com.bumptech.glide.load.resource.bitmap.l lVar, @NonNull jn.k<Bitmap> kVar) {
        return (T) f0(lVar, kVar, true);
    }

    @NonNull
    private T f0(@NonNull com.bumptech.glide.load.resource.bitmap.l lVar, @NonNull jn.k<Bitmap> kVar, boolean z11) {
        T t11 = z11 ? (T) n0(lVar, kVar) : (T) X(lVar, kVar);
        t11.E = true;
        return t11;
    }

    public final float B() {
        return this.f8780b;
    }

    public final Resources.Theme C() {
        return this.A;
    }

    @NonNull
    public final Map<Class<?>, jn.k<?>> D() {
        return this.f8796r;
    }

    public final boolean E() {
        return this.F;
    }

    public final boolean F() {
        return this.C;
    }

    protected final boolean G() {
        return this.B;
    }

    public final boolean H(a<?> aVar) {
        return Float.compare(aVar.f8780b, this.f8780b) == 0 && this.f8784f == aVar.f8784f && fo.l.e(this.f8783e, aVar.f8783e) && this.f8786h == aVar.f8786h && fo.l.e(this.f8785g, aVar.f8785g) && this.f8794p == aVar.f8794p && fo.l.e(this.f8793o, aVar.f8793o) && this.f8787i == aVar.f8787i && this.f8788j == aVar.f8788j && this.f8789k == aVar.f8789k && this.f8791m == aVar.f8791m && this.f8792n == aVar.f8792n && this.C == aVar.C && this.D == aVar.D && this.f8781c.equals(aVar.f8781c) && this.f8782d == aVar.f8782d && this.f8795q.equals(aVar.f8795q) && this.f8796r.equals(aVar.f8796r) && this.f8797x.equals(aVar.f8797x) && fo.l.e(this.f8790l, aVar.f8790l) && fo.l.e(this.A, aVar.A);
    }

    public final boolean J() {
        return this.f8787i;
    }

    public final boolean K() {
        return M(8);
    }

    boolean L() {
        return this.E;
    }

    public final boolean O() {
        return this.f8792n;
    }

    public final boolean P() {
        return this.f8791m;
    }

    public final boolean Q() {
        return M(2048);
    }

    public final boolean R() {
        return fo.l.v(this.f8789k, this.f8788j);
    }

    @NonNull
    public T S() {
        this.f8798y = true;
        return (T) g0();
    }

    @NonNull
    public T T() {
        return (T) X(com.bumptech.glide.load.resource.bitmap.l.f14349e, new com.bumptech.glide.load.resource.bitmap.j());
    }

    @NonNull
    public T U() {
        return (T) W(com.bumptech.glide.load.resource.bitmap.l.f14348d, new com.bumptech.glide.load.resource.bitmap.k());
    }

    @NonNull
    public T V() {
        return (T) W(com.bumptech.glide.load.resource.bitmap.l.f14347c, new t());
    }

    @NonNull
    final T X(@NonNull com.bumptech.glide.load.resource.bitmap.l lVar, @NonNull jn.k<Bitmap> kVar) {
        if (this.B) {
            return (T) clone().X(lVar, kVar);
        }
        i(lVar);
        return (T) t0(kVar, false);
    }

    @NonNull
    public T Y(int i11, int i12) {
        if (this.B) {
            return (T) clone().Y(i11, i12);
        }
        this.f8789k = i11;
        this.f8788j = i12;
        this.f8779a |= 512;
        return (T) h0();
    }

    @NonNull
    public T Z(int i11) {
        if (this.B) {
            return (T) clone().Z(i11);
        }
        this.f8786h = i11;
        int i12 = this.f8779a | 128;
        this.f8785g = null;
        this.f8779a = i12 & (-65);
        return (T) h0();
    }

    @NonNull
    public T a(@NonNull a<?> aVar) {
        if (this.B) {
            return (T) clone().a(aVar);
        }
        if (N(aVar.f8779a, 2)) {
            this.f8780b = aVar.f8780b;
        }
        if (N(aVar.f8779a, 262144)) {
            this.C = aVar.C;
        }
        if (N(aVar.f8779a, 1048576)) {
            this.F = aVar.F;
        }
        if (N(aVar.f8779a, 4)) {
            this.f8781c = aVar.f8781c;
        }
        if (N(aVar.f8779a, 8)) {
            this.f8782d = aVar.f8782d;
        }
        if (N(aVar.f8779a, 16)) {
            this.f8783e = aVar.f8783e;
            this.f8784f = 0;
            this.f8779a &= -33;
        }
        if (N(aVar.f8779a, 32)) {
            this.f8784f = aVar.f8784f;
            this.f8783e = null;
            this.f8779a &= -17;
        }
        if (N(aVar.f8779a, 64)) {
            this.f8785g = aVar.f8785g;
            this.f8786h = 0;
            this.f8779a &= -129;
        }
        if (N(aVar.f8779a, 128)) {
            this.f8786h = aVar.f8786h;
            this.f8785g = null;
            this.f8779a &= -65;
        }
        if (N(aVar.f8779a, 256)) {
            this.f8787i = aVar.f8787i;
        }
        if (N(aVar.f8779a, 512)) {
            this.f8789k = aVar.f8789k;
            this.f8788j = aVar.f8788j;
        }
        if (N(aVar.f8779a, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT)) {
            this.f8790l = aVar.f8790l;
        }
        if (N(aVar.f8779a, 4096)) {
            this.f8797x = aVar.f8797x;
        }
        if (N(aVar.f8779a, 8192)) {
            this.f8793o = aVar.f8793o;
            this.f8794p = 0;
            this.f8779a &= -16385;
        }
        if (N(aVar.f8779a, 16384)) {
            this.f8794p = aVar.f8794p;
            this.f8793o = null;
            this.f8779a &= -8193;
        }
        if (N(aVar.f8779a, 32768)) {
            this.A = aVar.A;
        }
        if (N(aVar.f8779a, WXMediaMessage.THUMB_LENGTH_LIMIT)) {
            this.f8792n = aVar.f8792n;
        }
        if (N(aVar.f8779a, WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT)) {
            this.f8791m = aVar.f8791m;
        }
        if (N(aVar.f8779a, 2048)) {
            this.f8796r.putAll(aVar.f8796r);
            this.E = aVar.E;
        }
        if (N(aVar.f8779a, 524288)) {
            this.D = aVar.D;
        }
        if (!this.f8792n) {
            this.f8796r.clear();
            int i11 = this.f8779a;
            this.f8791m = false;
            this.f8779a = i11 & (-133121);
            this.E = true;
        }
        this.f8779a |= aVar.f8779a;
        this.f8795q.d(aVar.f8795q);
        return (T) h0();
    }

    @NonNull
    public T b() {
        if (this.f8798y && !this.B) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.B = true;
        return (T) S();
    }

    @Override // 
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t11 = (T) super.clone();
            jn.g gVar = new jn.g();
            t11.f8795q = gVar;
            gVar.d(this.f8795q);
            fo.b bVar = new fo.b();
            t11.f8796r = bVar;
            bVar.putAll(this.f8796r);
            t11.f8798y = false;
            t11.B = false;
            return t11;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    @NonNull
    public T c0(@NonNull com.bumptech.glide.g gVar) {
        if (this.B) {
            return (T) clone().c0(gVar);
        }
        this.f8782d = (com.bumptech.glide.g) fo.k.e(gVar);
        this.f8779a |= 8;
        return (T) h0();
    }

    @NonNull
    public T d(@NonNull Class<?> cls) {
        if (this.B) {
            return (T) clone().d(cls);
        }
        this.f8797x = (Class) fo.k.e(cls);
        this.f8779a |= 4096;
        return (T) h0();
    }

    @NonNull
    public T e(@NonNull ln.a aVar) {
        if (this.B) {
            return (T) clone().e(aVar);
        }
        this.f8781c = (ln.a) fo.k.e(aVar);
        this.f8779a |= 4;
        return (T) h0();
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return H((a) obj);
        }
        return false;
    }

    @NonNull
    protected final T h0() {
        if (this.f8798y) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) g0();
    }

    public int hashCode() {
        return fo.l.q(this.A, fo.l.q(this.f8790l, fo.l.q(this.f8797x, fo.l.q(this.f8796r, fo.l.q(this.f8795q, fo.l.q(this.f8782d, fo.l.q(this.f8781c, fo.l.r(this.D, fo.l.r(this.C, fo.l.r(this.f8792n, fo.l.r(this.f8791m, fo.l.p(this.f8789k, fo.l.p(this.f8788j, fo.l.r(this.f8787i, fo.l.q(this.f8793o, fo.l.p(this.f8794p, fo.l.q(this.f8785g, fo.l.p(this.f8786h, fo.l.q(this.f8783e, fo.l.p(this.f8784f, fo.l.m(this.f8780b)))))))))))))))))))));
    }

    @NonNull
    public T i(@NonNull com.bumptech.glide.load.resource.bitmap.l lVar) {
        return (T) i0(com.bumptech.glide.load.resource.bitmap.l.f14352h, (com.bumptech.glide.load.resource.bitmap.l) fo.k.e(lVar));
    }

    @NonNull
    public <Y> T i0(@NonNull jn.f<Y> fVar, @NonNull Y y11) {
        if (this.B) {
            return (T) clone().i0(fVar, y11);
        }
        fo.k.e(fVar);
        fo.k.e(y11);
        this.f8795q.e(fVar, y11);
        return (T) h0();
    }

    @NonNull
    public T j(int i11) {
        if (this.B) {
            return (T) clone().j(i11);
        }
        this.f8784f = i11;
        int i12 = this.f8779a | 32;
        this.f8783e = null;
        this.f8779a = i12 & (-17);
        return (T) h0();
    }

    @NonNull
    public T j0(@NonNull jn.e eVar) {
        if (this.B) {
            return (T) clone().j0(eVar);
        }
        this.f8790l = (jn.e) fo.k.e(eVar);
        this.f8779a |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        return (T) h0();
    }

    @NonNull
    public T k(int i11) {
        if (this.B) {
            return (T) clone().k(i11);
        }
        this.f8794p = i11;
        int i12 = this.f8779a | 16384;
        this.f8793o = null;
        this.f8779a = i12 & (-8193);
        return (T) h0();
    }

    @NonNull
    public T k0(float f11) {
        if (this.B) {
            return (T) clone().k0(f11);
        }
        if (f11 < 0.0f || f11 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f8780b = f11;
        this.f8779a |= 2;
        return (T) h0();
    }

    @NonNull
    public T l() {
        return (T) e0(com.bumptech.glide.load.resource.bitmap.l.f14347c, new t());
    }

    @NonNull
    public T l0(boolean z11) {
        if (this.B) {
            return (T) clone().l0(true);
        }
        this.f8787i = !z11;
        this.f8779a |= 256;
        return (T) h0();
    }

    @NonNull
    public final ln.a m() {
        return this.f8781c;
    }

    @NonNull
    public T m0(int i11) {
        return (T) i0(qn.a.f63482b, Integer.valueOf(i11));
    }

    public final int n() {
        return this.f8784f;
    }

    @NonNull
    final T n0(@NonNull com.bumptech.glide.load.resource.bitmap.l lVar, @NonNull jn.k<Bitmap> kVar) {
        if (this.B) {
            return (T) clone().n0(lVar, kVar);
        }
        i(lVar);
        return (T) s0(kVar);
    }

    public final Drawable o() {
        return this.f8783e;
    }

    public final Drawable p() {
        return this.f8793o;
    }

    public final int q() {
        return this.f8794p;
    }

    @NonNull
    <Y> T q0(@NonNull Class<Y> cls, @NonNull jn.k<Y> kVar, boolean z11) {
        if (this.B) {
            return (T) clone().q0(cls, kVar, z11);
        }
        fo.k.e(cls);
        fo.k.e(kVar);
        this.f8796r.put(cls, kVar);
        int i11 = this.f8779a;
        this.f8792n = true;
        this.f8779a = 67584 | i11;
        this.E = false;
        if (z11) {
            this.f8779a = i11 | 198656;
            this.f8791m = true;
        }
        return (T) h0();
    }

    public final boolean r() {
        return this.D;
    }

    @NonNull
    public final jn.g s() {
        return this.f8795q;
    }

    @NonNull
    public T s0(@NonNull jn.k<Bitmap> kVar) {
        return (T) t0(kVar, true);
    }

    public final int t() {
        return this.f8788j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    T t0(@NonNull jn.k<Bitmap> kVar, boolean z11) {
        if (this.B) {
            return (T) clone().t0(kVar, z11);
        }
        r rVar = new r(kVar, z11);
        q0(Bitmap.class, kVar, z11);
        q0(Drawable.class, rVar, z11);
        q0(BitmapDrawable.class, rVar.c(), z11);
        q0(vn.c.class, new vn.f(kVar), z11);
        return (T) h0();
    }

    public final int u() {
        return this.f8789k;
    }

    @NonNull
    public T u0(boolean z11) {
        if (this.B) {
            return (T) clone().u0(z11);
        }
        this.F = z11;
        this.f8779a |= 1048576;
        return (T) h0();
    }

    public final Drawable v() {
        return this.f8785g;
    }

    public final int w() {
        return this.f8786h;
    }

    @NonNull
    public final com.bumptech.glide.g x() {
        return this.f8782d;
    }

    @NonNull
    public final Class<?> y() {
        return this.f8797x;
    }

    @NonNull
    public final jn.e z() {
        return this.f8790l;
    }

    private T g0() {
        return this;
    }
}
