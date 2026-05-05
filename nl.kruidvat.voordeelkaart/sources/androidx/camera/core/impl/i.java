package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.k;
import i1.p2;
import i1.s1;
import i1.u1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: CaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k.a<Integer> f3964i = k.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k.a<Integer> f3965j = k.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final k.a<Range<Integer>> f3966k = k.a.a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<DeferrableSurface> f3967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final k f3968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f3969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f3970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<i1.l> f3971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p2 f3973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i1.v f3974h;

    /* JADX INFO: compiled from: CaptureConfig.java */
    public interface b {
        void a(d0<?> d0Var, a aVar);
    }

    i(List<DeferrableSurface> list, k kVar, int i11, boolean z11, List<i1.l> list2, boolean z12, p2 p2Var, i1.v vVar) {
        this.f3967a = list;
        this.f3968b = kVar;
        this.f3969c = i11;
        this.f3971e = Collections.unmodifiableList(list2);
        this.f3972f = z12;
        this.f3973g = p2Var;
        this.f3974h = vVar;
        this.f3970d = z11;
    }

    public static i b() {
        return new a().h();
    }

    public List<i1.l> c() {
        return this.f3971e;
    }

    public i1.v d() {
        return this.f3974h;
    }

    public Range<Integer> e() {
        Range<Integer> range = (Range) this.f3968b.g(f3966k, x.f4032a);
        Objects.requireNonNull(range);
        return range;
    }

    public int f() {
        Object objD = this.f3973g.d("CAPTURE_CONFIG_ID_KEY");
        if (objD == null) {
            return -1;
        }
        return ((Integer) objD).intValue();
    }

    public k g() {
        return this.f3968b;
    }

    public int h() {
        Integer num = (Integer) this.f3968b.g(d0.H, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public List<DeferrableSurface> i() {
        return Collections.unmodifiableList(this.f3967a);
    }

    public p2 j() {
        return this.f3973g;
    }

    public int k() {
        return this.f3969c;
    }

    public int l() {
        Integer num = (Integer) this.f3968b.g(d0.I, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean m() {
        return this.f3970d;
    }

    public boolean n() {
        return this.f3972f;
    }

    /* JADX INFO: compiled from: CaptureConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DeferrableSurface> f3975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private r f3976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3978d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<i1.l> f3979e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3980f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private u1 f3981g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private i1.v f3982h;

        public a() {
            this.f3975a = new HashSet();
            this.f3976b = s.k0();
            this.f3977c = -1;
            this.f3978d = false;
            this.f3979e = new ArrayList();
            this.f3980f = false;
            this.f3981g = u1.g();
        }

        public static a j(d0<?> d0Var) {
            b bVarS = d0Var.s(null);
            if (bVarS != null) {
                a aVar = new a();
                bVarS.a(d0Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + d0Var.w(d0Var.toString()));
        }

        public static a k(i iVar) {
            return new a(iVar);
        }

        public void a(Collection<i1.l> collection) {
            Iterator<i1.l> it = collection.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }

        public void b(p2 p2Var) {
            this.f3981g.f(p2Var);
        }

        public void c(i1.l lVar) {
            if (this.f3979e.contains(lVar)) {
                return;
            }
            this.f3979e.add(lVar);
        }

        public <T> void d(k.a<T> aVar, T t11) {
            this.f3976b.t(aVar, t11);
        }

        public void e(k kVar) {
            for (k.a<?> aVar : kVar.e()) {
                Object objG = this.f3976b.g(aVar, null);
                Object objA = kVar.a(aVar);
                if (objG instanceof s1) {
                    ((s1) objG).a(((s1) objA).c());
                } else {
                    if (objA instanceof s1) {
                        objA = ((s1) objA).clone();
                    }
                    this.f3976b.q(aVar, kVar.h(aVar), objA);
                }
            }
        }

        public void f(DeferrableSurface deferrableSurface) {
            this.f3975a.add(deferrableSurface);
        }

        public void g(String str, Object obj) {
            this.f3981g.i(str, obj);
        }

        public i h() {
            return new i(new ArrayList(this.f3975a), t.j0(this.f3976b), this.f3977c, this.f3978d, new ArrayList(this.f3979e), this.f3980f, p2.c(this.f3981g), this.f3982h);
        }

        public void i() {
            this.f3975a.clear();
        }

        public Range<Integer> l() {
            return (Range) this.f3976b.g(i.f3966k, x.f4032a);
        }

        public Set<DeferrableSurface> m() {
            return this.f3975a;
        }

        public int n() {
            return this.f3977c;
        }

        public void o(i1.v vVar) {
            this.f3982h = vVar;
        }

        public void p(Range<Integer> range) {
            d(i.f3966k, range);
        }

        public void q(int i11) {
            this.f3981g.i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i11));
        }

        public void r(k kVar) {
            this.f3976b = s.l0(kVar);
        }

        public void s(boolean z11) {
            this.f3978d = z11;
        }

        public void t(int i11) {
            if (i11 != 0) {
                d(d0.H, Integer.valueOf(i11));
            }
        }

        public void u(int i11) {
            this.f3977c = i11;
        }

        public void v(boolean z11) {
            this.f3980f = z11;
        }

        public void w(int i11) {
            if (i11 != 0) {
                d(d0.I, Integer.valueOf(i11));
            }
        }

        private a(i iVar) {
            HashSet hashSet = new HashSet();
            this.f3975a = hashSet;
            this.f3976b = s.k0();
            this.f3977c = -1;
            this.f3978d = false;
            this.f3979e = new ArrayList();
            this.f3980f = false;
            this.f3981g = u1.g();
            hashSet.addAll(iVar.f3967a);
            this.f3976b = s.l0(iVar.f3968b);
            this.f3977c = iVar.f3969c;
            this.f3979e.addAll(iVar.c());
            this.f3980f = iVar.n();
            this.f3981g = u1.h(iVar.j());
            this.f3978d = iVar.f3970d;
        }
    }
}
