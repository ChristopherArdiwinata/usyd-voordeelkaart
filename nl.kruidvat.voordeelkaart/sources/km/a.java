package km;

import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<K> f44890c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected wm.c<A> f44892e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<b> f44888a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f44889b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f44891d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A f44893f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f44894g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f44895h = -1.0f;

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class c<T> implements d<T> {
        private c() {
        }

        @Override // km.a.d
        public boolean a(float f11) {
            throw new IllegalStateException("not implemented");
        }

        @Override // km.a.d
        public wm.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // km.a.d
        public boolean c(float f11) {
            return false;
        }

        @Override // km.a.d
        public float d() {
            return 0.0f;
        }

        @Override // km.a.d
        public float e() {
            return 1.0f;
        }

        @Override // km.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private interface d<T> {
        boolean a(float f11);

        wm.a<T> b();

        boolean c(float f11);

        float d();

        float e();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends wm.a<T>> f44896a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private wm.a<T> f44898c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f44899d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private wm.a<T> f44897b = f(0.0f);

        e(List<? extends wm.a<T>> list) {
            this.f44896a = list;
        }

        private wm.a<T> f(float f11) {
            List<? extends wm.a<T>> list = this.f44896a;
            wm.a<T> aVar = list.get(list.size() - 1);
            if (f11 >= aVar.f()) {
                return aVar;
            }
            for (int size = this.f44896a.size() - 2; size >= 1; size--) {
                wm.a<T> aVar2 = this.f44896a.get(size);
                if (this.f44897b != aVar2 && aVar2.a(f11)) {
                    return aVar2;
                }
            }
            return this.f44896a.get(0);
        }

        @Override // km.a.d
        public boolean a(float f11) {
            wm.a<T> aVar = this.f44898c;
            wm.a<T> aVar2 = this.f44897b;
            if (aVar == aVar2 && this.f44899d == f11) {
                return true;
            }
            this.f44898c = aVar2;
            this.f44899d = f11;
            return false;
        }

        @Override // km.a.d
        @NonNull
        public wm.a<T> b() {
            return this.f44897b;
        }

        @Override // km.a.d
        public boolean c(float f11) {
            if (this.f44897b.a(f11)) {
                return !this.f44897b.i();
            }
            this.f44897b = f(f11);
            return true;
        }

        @Override // km.a.d
        public float d() {
            return this.f44896a.get(0).f();
        }

        @Override // km.a.d
        public float e() {
            return this.f44896a.get(r0.size() - 1).c();
        }

        @Override // km.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final wm.a<T> f44900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f44901b = -1.0f;

        f(List<? extends wm.a<T>> list) {
            this.f44900a = list.get(0);
        }

        @Override // km.a.d
        public boolean a(float f11) {
            if (this.f44901b == f11) {
                return true;
            }
            this.f44901b = f11;
            return false;
        }

        @Override // km.a.d
        public wm.a<T> b() {
            return this.f44900a;
        }

        @Override // km.a.d
        public boolean c(float f11) {
            return !this.f44900a.i();
        }

        @Override // km.a.d
        public float d() {
            return this.f44900a.f();
        }

        @Override // km.a.d
        public float e() {
            return this.f44900a.c();
        }

        @Override // km.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends wm.a<K>> list) {
        this.f44890c = q(list);
    }

    private float g() {
        if (this.f44894g == -1.0f) {
            this.f44894g = this.f44890c.d();
        }
        return this.f44894g;
    }

    private static <T> d<T> q(List<? extends wm.a<T>> list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.f44888a.add(bVar);
    }

    protected wm.a<K> b() {
        if (hm.e.h()) {
            hm.e.b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        wm.a<K> aVarB = this.f44890c.b();
        if (hm.e.h()) {
            hm.e.c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return aVarB;
    }

    float c() {
        if (this.f44895h == -1.0f) {
            this.f44895h = this.f44890c.e();
        }
        return this.f44895h;
    }

    protected float d() {
        Interpolator interpolator;
        wm.a<K> aVarB = b();
        if (aVarB == null || aVarB.i() || (interpolator = aVarB.f84321d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(e());
    }

    float e() {
        if (this.f44889b) {
            return 0.0f;
        }
        wm.a<K> aVarB = b();
        if (aVarB.i()) {
            return 0.0f;
        }
        return (this.f44891d - aVarB.f()) / (aVarB.c() - aVarB.f());
    }

    public float f() {
        return this.f44891d;
    }

    public A h() {
        float fE = e();
        if (this.f44892e == null && this.f44890c.a(fE) && !p()) {
            return this.f44893f;
        }
        wm.a<K> aVarB = b();
        Interpolator interpolator = aVarB.f84322e;
        A aI = (interpolator == null || aVarB.f84323f == null) ? i(aVarB, d()) : j(aVarB, fE, interpolator.getInterpolation(fE), aVarB.f84323f.getInterpolation(fE));
        this.f44893f = aI;
        return aI;
    }

    abstract A i(wm.a<K> aVar, float f11);

    protected A j(wm.a<K> aVar, float f11, float f12, float f13) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public boolean k() {
        return this.f44892e != null;
    }

    public void l() {
        if (hm.e.h()) {
            hm.e.b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i11 = 0; i11 < this.f44888a.size(); i11++) {
            this.f44888a.get(i11).a();
        }
        if (hm.e.h()) {
            hm.e.c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    public void m() {
        this.f44889b = true;
    }

    public void n(float f11) {
        if (hm.e.h()) {
            hm.e.b("BaseKeyframeAnimation#setProgress");
        }
        if (this.f44890c.isEmpty()) {
            if (hm.e.h()) {
                hm.e.c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f11 < g()) {
            f11 = g();
        } else if (f11 > c()) {
            f11 = c();
        }
        if (f11 == this.f44891d) {
            if (hm.e.h()) {
                hm.e.c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.f44891d = f11;
            if (this.f44890c.c(f11)) {
                l();
            }
            if (hm.e.h()) {
                hm.e.c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    public void o(wm.c<A> cVar) {
        wm.c<A> cVar2 = this.f44892e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f44892e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    protected boolean p() {
        return false;
    }
}
