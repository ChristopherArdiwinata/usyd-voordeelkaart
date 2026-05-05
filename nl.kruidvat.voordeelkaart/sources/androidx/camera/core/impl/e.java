package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.x;
import b1.f0;

/* JADX INFO: compiled from: AutoValue_StreamSpec.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f3932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f3933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0 f3934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Range<Integer> f3936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k f3937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f3938h;

    /* JADX INFO: compiled from: AutoValue_StreamSpec.java */
    static final class b extends x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f3939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Size f3940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f0 f3941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f3942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Range<Integer> f3943e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private k f3944f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Boolean f3945g;

        @Override // androidx.camera.core.impl.x.a
        public x a() {
            String str = "";
            if (this.f3939a == null) {
                str = " resolution";
            }
            if (this.f3940b == null) {
                str = str + " originalConfiguredResolution";
            }
            if (this.f3941c == null) {
                str = str + " dynamicRange";
            }
            if (this.f3942d == null) {
                str = str + " sessionType";
            }
            if (this.f3943e == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f3945g == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new e(this.f3939a, this.f3940b, this.f3941c, this.f3942d.intValue(), this.f3943e, this.f3944f, this.f3945g.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a b(f0 f0Var) {
            if (f0Var == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f3941c = f0Var;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f3943e = range;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a d(k kVar) {
            this.f3944f = kVar;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a e(Size size) {
            if (size == null) {
                throw new NullPointerException("Null originalConfiguredResolution");
            }
            this.f3940b = size;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a f(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f3939a = size;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a g(int i11) {
            this.f3942d = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a h(boolean z11) {
            this.f3945g = Boolean.valueOf(z11);
            return this;
        }

        b() {
        }

        private b(x xVar) {
            this.f3939a = xVar.f();
            this.f3940b = xVar.e();
            this.f3941c = xVar.b();
            this.f3942d = Integer.valueOf(xVar.g());
            this.f3943e = xVar.c();
            this.f3944f = xVar.d();
            this.f3945g = Boolean.valueOf(xVar.h());
        }
    }

    @Override // androidx.camera.core.impl.x
    public f0 b() {
        return this.f3934d;
    }

    @Override // androidx.camera.core.impl.x
    public Range<Integer> c() {
        return this.f3936f;
    }

    @Override // androidx.camera.core.impl.x
    public k d() {
        return this.f3937g;
    }

    @Override // androidx.camera.core.impl.x
    public Size e() {
        return this.f3933c;
    }

    public boolean equals(Object obj) {
        k kVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f3932b.equals(xVar.f()) && this.f3933c.equals(xVar.e()) && this.f3934d.equals(xVar.b()) && this.f3935e == xVar.g() && this.f3936f.equals(xVar.c()) && ((kVar = this.f3937g) != null ? kVar.equals(xVar.d()) : xVar.d() == null) && this.f3938h == xVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.x
    public Size f() {
        return this.f3932b;
    }

    @Override // androidx.camera.core.impl.x
    public int g() {
        return this.f3935e;
    }

    @Override // androidx.camera.core.impl.x
    public boolean h() {
        return this.f3938h;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f3932b.hashCode() ^ 1000003) * 1000003) ^ this.f3933c.hashCode()) * 1000003) ^ this.f3934d.hashCode()) * 1000003) ^ this.f3935e) * 1000003) ^ this.f3936f.hashCode()) * 1000003;
        k kVar = this.f3937g;
        return ((iHashCode ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003) ^ (this.f3938h ? 1231 : 1237);
    }

    @Override // androidx.camera.core.impl.x
    public x.a i() {
        return new b(this);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f3932b + ", originalConfiguredResolution=" + this.f3933c + ", dynamicRange=" + this.f3934d + ", sessionType=" + this.f3935e + ", expectedFrameRateRange=" + this.f3936f + ", implementationOptions=" + this.f3937g + ", zslDisabled=" + this.f3938h + "}";
    }

    private e(Size size, Size size2, f0 f0Var, int i11, Range<Integer> range, k kVar, boolean z11) {
        this.f3932b = size;
        this.f3933c = size2;
        this.f3934d = f0Var;
        this.f3935e = i11;
        this.f3936f = range;
        this.f3937g = kVar;
        this.f3938h = z11;
    }
}
