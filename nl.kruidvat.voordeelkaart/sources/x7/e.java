package x7;

import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import x7.b;
import x7.e;

/* JADX INFO: compiled from: DynamicAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e<T extends e<T>> implements b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f86195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f86196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f86197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f86198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final x7.f f86199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f86200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f86201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f86202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f86203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f86204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList<q> f86205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList<r> f86206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private x7.b f86207m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final s f86182n = new g("translationX");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f86183o = new h("translationY");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final s f86184p = new i("translationZ");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f86185q = new j("scaleX");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final s f86186r = new k("scaleY");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final s f86187s = new l("rotation");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f86188t = new m("rotationX");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final s f86189u = new n("rotationY");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final s f86190v = new o("x");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f86191w = new a("y");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s f86192x = new b("z");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final s f86193y = new c("alpha");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final s f86194z = new d("scrollX");
    public static final s A = new C1275e("scrollY");

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class a extends s {
        a(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getY();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setY(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class b extends s {
        b(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return ViewCompat.K(view);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            ViewCompat.B0(view, f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class c extends s {
        c(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setAlpha(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class d extends s {
        d(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollX();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setScrollX((int) f11);
        }
    }

    /* JADX INFO: renamed from: x7.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DynamicAnimation.java */
    class C1275e extends s {
        C1275e(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollY();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setScrollY((int) f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class f extends x7.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x7.g f86208b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, x7.g gVar) {
            super(str);
            this.f86208b = gVar;
        }

        @Override // x7.f
        public float a(Object obj) {
            return this.f86208b.a();
        }

        @Override // x7.f
        public void b(Object obj, float f11) {
            this.f86208b.b(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class g extends s {
        g(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationX();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setTranslationX(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class h extends s {
        h(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationY();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setTranslationY(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class i extends s {
        i(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return ViewCompat.H(view);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            ViewCompat.z0(view, f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class j extends s {
        j(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setScaleX(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class k extends s {
        k(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setScaleY(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class l extends s {
        l(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotation();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setRotation(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class m extends s {
        m(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setRotationX(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class n extends s {
        n(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setRotationY(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class o extends s {
        o(String str) {
            super(str, null);
        }

        @Override // x7.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getX();
        }

        @Override // x7.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f11) {
            view.setX(f11);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f86210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f86211b;

        p() {
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public interface q {
        void a(e eVar, boolean z11, float f11, float f12);
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public interface r {
        void m(e eVar, float f11, float f12);
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public static abstract class s extends x7.f<View> {
        /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        private s(String str) {
            super(str);
        }
    }

    e(x7.g gVar) {
        this.f86195a = 0.0f;
        this.f86196b = Float.MAX_VALUE;
        this.f86197c = false;
        this.f86200f = false;
        this.f86201g = Float.MAX_VALUE;
        this.f86202h = -Float.MAX_VALUE;
        this.f86203i = 0L;
        this.f86205k = new ArrayList<>();
        this.f86206l = new ArrayList<>();
        this.f86198d = null;
        this.f86199e = new f("FloatValueHolder", gVar);
        this.f86204j = 1.0f;
    }

    private void d(boolean z11) {
        this.f86200f = false;
        e().k(this);
        this.f86203i = 0L;
        this.f86197c = false;
        for (int i11 = 0; i11 < this.f86205k.size(); i11++) {
            if (this.f86205k.get(i11) != null) {
                this.f86205k.get(i11).a(this, z11, this.f86196b, this.f86195a);
            }
        }
        i(this.f86205k);
    }

    private float f() {
        return this.f86199e.a(this.f86198d);
    }

    private static <T> void i(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void r() {
        if (this.f86200f) {
            return;
        }
        this.f86200f = true;
        if (!this.f86197c) {
            this.f86196b = f();
        }
        float f11 = this.f86196b;
        if (f11 > this.f86201g || f11 < this.f86202h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        e().d(this, 0L);
    }

    @Override // x7.b.c
    public boolean a(long j11) {
        long j12 = this.f86203i;
        if (j12 == 0) {
            this.f86203i = j11;
            m(this.f86196b);
            return false;
        }
        long j13 = j11 - j12;
        this.f86203i = j11;
        float fG = e().g();
        boolean zS = s(fG == 0.0f ? 2147483647L : (long) (j13 / fG));
        float fMin = Math.min(this.f86196b, this.f86201g);
        this.f86196b = fMin;
        float fMax = Math.max(fMin, this.f86202h);
        this.f86196b = fMax;
        m(fMax);
        if (zS) {
            d(false);
        }
        return zS;
    }

    public T b(q qVar) {
        if (!this.f86205k.contains(qVar)) {
            this.f86205k.add(qVar);
        }
        return this;
    }

    public T c(r rVar) {
        if (h()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f86206l.contains(rVar)) {
            this.f86206l.add(rVar);
        }
        return this;
    }

    public x7.b e() {
        x7.b bVar = this.f86207m;
        return bVar != null ? bVar : x7.b.h();
    }

    float g() {
        return this.f86204j * 0.75f;
    }

    public boolean h() {
        return this.f86200f;
    }

    public T j(float f11) {
        this.f86201g = f11;
        return this;
    }

    public T k(float f11) {
        this.f86202h = f11;
        return this;
    }

    public T l(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f86204j = f11;
        p(f11 * 0.75f);
        return this;
    }

    void m(float f11) {
        this.f86199e.b(this.f86198d, f11);
        for (int i11 = 0; i11 < this.f86206l.size(); i11++) {
            if (this.f86206l.get(i11) != null) {
                this.f86206l.get(i11).m(this, this.f86196b, this.f86195a);
            }
        }
        i(this.f86206l);
    }

    public T n(float f11) {
        this.f86196b = f11;
        this.f86197c = true;
        return this;
    }

    public T o(float f11) {
        this.f86195a = f11;
        return this;
    }

    abstract void p(float f11);

    public void q() {
        if (!e().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f86200f) {
            return;
        }
        r();
    }

    abstract boolean s(long j11);

    <K> e(K k11, x7.f<K> fVar) {
        this.f86195a = 0.0f;
        this.f86196b = Float.MAX_VALUE;
        this.f86197c = false;
        this.f86200f = false;
        this.f86201g = Float.MAX_VALUE;
        this.f86202h = -Float.MAX_VALUE;
        this.f86203i = 0L;
        this.f86205k = new ArrayList<>();
        this.f86206l = new ArrayList<>();
        this.f86198d = k11;
        this.f86199e = fVar;
        if (fVar != f86187s && fVar != f86188t && fVar != f86189u) {
            if (fVar == f86193y) {
                this.f86204j = 0.00390625f;
                return;
            } else if (fVar != f86185q && fVar != f86186r) {
                this.f86204j = 1.0f;
                return;
            } else {
                this.f86204j = 0.002f;
                return;
            }
        }
        this.f86204j = 0.1f;
    }
}
