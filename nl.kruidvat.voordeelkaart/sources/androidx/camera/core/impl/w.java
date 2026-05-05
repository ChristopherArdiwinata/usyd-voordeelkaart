package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.d;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;
import b1.f0;
import b1.y0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SessionConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List<Integer> f4006j = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f> f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f4008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f4009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f4010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<i1.l> f4011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f4012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f4013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InputConfiguration f4015i;

    /* JADX INFO: compiled from: SessionConfig.java */
    static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f4021f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        InputConfiguration f4022g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        f f4024i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<f> f4016a = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i.a f4017b = new i.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<CameraDevice.StateCallback> f4018c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f4019d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<i1.l> f4020e = new ArrayList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f4023h = 0;

        a() {
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static class b extends a {
        public static b q(d0<?> d0Var, Size size) {
            e eVarF0 = d0Var.f0(null);
            if (eVarF0 != null) {
                b bVar = new b();
                eVarF0.a(size, d0Var, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + d0Var.w(d0Var.toString()));
        }

        public b a(Collection<i1.l> collection) {
            for (i1.l lVar : collection) {
                this.f4017b.c(lVar);
                if (!this.f4020e.contains(lVar)) {
                    this.f4020e.add(lVar);
                }
            }
            return this;
        }

        public b b(Collection<CameraDevice.StateCallback> collection) {
            Iterator<CameraDevice.StateCallback> it = collection.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
            return this;
        }

        public b c(Collection<i1.l> collection) {
            this.f4017b.a(collection);
            return this;
        }

        public b d(List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                k(it.next());
            }
            return this;
        }

        public b e(i1.l lVar) {
            this.f4017b.c(lVar);
            if (!this.f4020e.contains(lVar)) {
                this.f4020e.add(lVar);
            }
            return this;
        }

        public b f(CameraDevice.StateCallback stateCallback) {
            if (this.f4018c.contains(stateCallback)) {
                return this;
            }
            this.f4018c.add(stateCallback);
            return this;
        }

        public b g(k kVar) {
            this.f4017b.e(kVar);
            return this;
        }

        public b h(DeferrableSurface deferrableSurface) {
            return i(deferrableSurface, f0.f9409d);
        }

        public b i(DeferrableSurface deferrableSurface, f0 f0Var) {
            this.f4016a.add(f.a(deferrableSurface).b(f0Var).a());
            return this;
        }

        public b j(i1.l lVar) {
            this.f4017b.c(lVar);
            return this;
        }

        public b k(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f4019d.contains(stateCallback)) {
                return this;
            }
            this.f4019d.add(stateCallback);
            return this;
        }

        public b l(DeferrableSurface deferrableSurface) {
            return m(deferrableSurface, f0.f9409d);
        }

        public b m(DeferrableSurface deferrableSurface, f0 f0Var) {
            return n(deferrableSurface, f0Var, null, -1);
        }

        public b n(DeferrableSurface deferrableSurface, f0 f0Var, String str, int i11) {
            this.f4016a.add(f.a(deferrableSurface).d(str).b(f0Var).c(i11).a());
            this.f4017b.f(deferrableSurface);
            return this;
        }

        public b o(String str, Object obj) {
            this.f4017b.g(str, obj);
            return this;
        }

        public w p() {
            return new w(new ArrayList(this.f4016a), new ArrayList(this.f4018c), new ArrayList(this.f4019d), new ArrayList(this.f4020e), this.f4017b.h(), this.f4021f, this.f4022g, this.f4023h, this.f4024i);
        }

        public b r(d dVar) {
            this.f4021f = dVar;
            return this;
        }

        public b s(Range<Integer> range) {
            this.f4017b.p(range);
            return this;
        }

        public b t(k kVar) {
            this.f4017b.r(kVar);
            return this;
        }

        public b u(InputConfiguration inputConfiguration) {
            this.f4022g = inputConfiguration;
            return this;
        }

        public b v(DeferrableSurface deferrableSurface) {
            this.f4024i = f.a(deferrableSurface).a();
            return this;
        }

        public b w(int i11) {
            if (i11 != 0) {
                this.f4017b.t(i11);
            }
            return this;
        }

        public b x(int i11) {
            this.f4023h = i11;
            return this;
        }

        public b y(int i11) {
            this.f4017b.u(i11);
            return this;
        }

        public b z(int i11) {
            if (i11 != 0) {
                this.f4017b.w(i11);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f4025a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f4026b;

        public c(d dVar) {
            this.f4026b = dVar;
        }

        @Override // androidx.camera.core.impl.w.d
        public void a(w wVar, g gVar) {
            if (this.f4025a.get()) {
                return;
            }
            this.f4026b.a(wVar, gVar);
        }

        public void b() {
            this.f4025a.set(true);
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface d {
        void a(w wVar, g gVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface e {
        void a(Size size, d0<?> d0Var, b bVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static abstract class f {

        /* JADX INFO: compiled from: SessionConfig.java */
        public static abstract class a {
            public abstract f a();

            public abstract a b(f0 f0Var);

            public abstract a c(int i11);

            public abstract a d(String str);

            public abstract a e(List<DeferrableSurface> list);

            public abstract a f(int i11);
        }

        public static a a(DeferrableSurface deferrableSurface) {
            return new d.b().g(deferrableSurface).e(Collections.EMPTY_LIST).d(null).c(-1).f(-1).b(f0.f9409d);
        }

        public abstract f0 b();

        public abstract int c();

        public abstract String d();

        public abstract List<DeferrableSurface> e();

        public abstract DeferrableSurface f();

        public abstract int g();
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public enum g {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class h extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final p1.g f4027j = new p1.g();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f4028k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private StringBuilder f4029l = new StringBuilder();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f4030m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private List<d> f4031n = new ArrayList();

        public static /* synthetic */ void a(h hVar, w wVar, g gVar) {
            Iterator<d> it = hVar.f4031n.iterator();
            while (it.hasNext()) {
                it.next().a(wVar, gVar);
            }
        }

        private List<DeferrableSurface> f() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f4016a) {
                arrayList.add(fVar.f());
                Iterator<DeferrableSurface> it = fVar.e().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            return arrayList;
        }

        private void h(Range<Integer> range) {
            Range<Integer> range2 = x.f4032a;
            if (range.equals(range2)) {
                return;
            }
            if (this.f4017b.l().equals(range2)) {
                this.f4017b.p(range);
                return;
            }
            if (this.f4017b.l().equals(range)) {
                return;
            }
            this.f4028k = false;
            String str = "Different ExpectedFrameRateRange values; current = " + this.f4017b.l() + ", new = " + range;
            y0.c("ValidatingBuilder", str);
            this.f4029l.append(str);
        }

        private void i(int i11) {
            if (i11 != 0) {
                this.f4017b.t(i11);
            }
        }

        private void j(int i11) {
            if (i11 != 0) {
                this.f4017b.w(i11);
            }
        }

        public void b(w wVar) {
            i iVarL = wVar.l();
            if (iVarL.k() != -1) {
                this.f4030m = true;
                this.f4017b.u(w.f(iVarL.k(), this.f4017b.n()));
            }
            h(iVarL.e());
            i(iVarL.h());
            j(iVarL.l());
            this.f4017b.b(wVar.l().j());
            this.f4018c.addAll(wVar.c());
            this.f4019d.addAll(wVar.m());
            this.f4017b.a(wVar.k());
            this.f4020e.addAll(wVar.o());
            if (wVar.d() != null) {
                this.f4031n.add(wVar.d());
            }
            if (wVar.h() != null) {
                this.f4022g = wVar.h();
            }
            this.f4016a.addAll(wVar.i());
            this.f4017b.m().addAll(iVarL.i());
            if (!f().containsAll(this.f4017b.m())) {
                y0.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f4028k = false;
                this.f4029l.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
            }
            if (wVar.n() != this.f4023h && wVar.n() != 0 && this.f4023h != 0) {
                y0.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f4028k = false;
                this.f4029l.append("Invalid configuration due to that two non-default session types are set");
            } else if (wVar.n() != 0) {
                this.f4023h = wVar.n();
            }
            if (wVar.f4008b != null) {
                if (this.f4024i == wVar.f4008b || this.f4024i == null) {
                    this.f4024i = wVar.f4008b;
                } else {
                    y0.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f4028k = false;
                    this.f4029l.append("Invalid configuration due to that two different postview output configs are set");
                }
            }
            this.f4017b.e(iVarL.g());
        }

        public w c() {
            if (!this.f4028k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.f4016a);
            this.f4027j.c(arrayList);
            if (this.f4023h == 1) {
                new m1.e().e(arrayList, this.f4017b);
            }
            return new w(arrayList, new ArrayList(this.f4018c), new ArrayList(this.f4019d), new ArrayList(this.f4020e), this.f4017b.h(), !this.f4031n.isEmpty() ? new d() { // from class: i1.g2
                @Override // androidx.camera.core.impl.w.d
                public final void a(androidx.camera.core.impl.w wVar, w.g gVar) {
                    w.h.a(this.f35868a, wVar, gVar);
                }
            } : null, this.f4022g, this.f4023h, this.f4024i);
        }

        public void d() {
            this.f4016a.clear();
            this.f4017b.i();
        }

        public String e() {
            return !this.f4030m ? "Template is not set" : this.f4029l.toString();
        }

        public boolean g() {
            return this.f4030m && this.f4028k;
        }
    }

    w(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<i1.l> list4, i iVar, d dVar, InputConfiguration inputConfiguration, int i11, f fVar) {
        this.f4007a = list;
        this.f4009c = Collections.unmodifiableList(list2);
        this.f4010d = Collections.unmodifiableList(list3);
        this.f4011e = Collections.unmodifiableList(list4);
        this.f4012f = dVar;
        this.f4013g = iVar;
        this.f4015i = inputConfiguration;
        this.f4014h = i11;
        this.f4008b = fVar;
    }

    public static w b() {
        return new w(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new i.a().h(), null, null, 0, null);
    }

    public static int f(int i11, int i12) {
        List<Integer> list = f4006j;
        return list.indexOf(Integer.valueOf(i11)) >= list.indexOf(Integer.valueOf(i12)) ? i11 : i12;
    }

    public List<CameraDevice.StateCallback> c() {
        return this.f4009c;
    }

    public d d() {
        return this.f4012f;
    }

    public Range<Integer> e() {
        return this.f4013g.e();
    }

    public k g() {
        return this.f4013g.g();
    }

    public InputConfiguration h() {
        return this.f4015i;
    }

    public List<f> i() {
        return this.f4007a;
    }

    public f j() {
        return this.f4008b;
    }

    public List<i1.l> k() {
        return this.f4013g.c();
    }

    public i l() {
        return this.f4013g;
    }

    public List<CameraCaptureSession.StateCallback> m() {
        return this.f4010d;
    }

    public int n() {
        return this.f4014h;
    }

    public List<i1.l> o() {
        return this.f4011e;
    }

    public List<DeferrableSurface> p() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f4007a) {
            arrayList.add(fVar.f());
            Iterator<DeferrableSurface> it = fVar.e().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int q() {
        return this.f4013g.k();
    }
}
