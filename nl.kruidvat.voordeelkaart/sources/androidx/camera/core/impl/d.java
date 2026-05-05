package androidx.camera.core.impl;

import androidx.camera.core.impl.w;
import b1.f0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends w.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeferrableSurface f3915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<DeferrableSurface> f3916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0 f3920f;

    /* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
    static final class b extends w.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeferrableSurface f3921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<DeferrableSurface> f3922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f3924d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f3925e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f0 f3926f;

        b() {
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f a() {
            String str = "";
            if (this.f3921a == null) {
                str = " surface";
            }
            if (this.f3922b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f3924d == null) {
                str = str + " mirrorMode";
            }
            if (this.f3925e == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f3926f == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new d(this.f3921a, this.f3922b, this.f3923c, this.f3924d.intValue(), this.f3925e.intValue(), this.f3926f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a b(f0 f0Var) {
            if (f0Var == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f3926f = f0Var;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a c(int i11) {
            this.f3924d = Integer.valueOf(i11);
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a d(String str) {
            this.f3923c = str;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a e(List<DeferrableSurface> list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.f3922b = list;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a f(int i11) {
            this.f3925e = Integer.valueOf(i11);
            return this;
        }

        public w.f.a g(DeferrableSurface deferrableSurface) {
            if (deferrableSurface == null) {
                throw new NullPointerException("Null surface");
            }
            this.f3921a = deferrableSurface;
            return this;
        }
    }

    @Override // androidx.camera.core.impl.w.f
    public f0 b() {
        return this.f3920f;
    }

    @Override // androidx.camera.core.impl.w.f
    public int c() {
        return this.f3918d;
    }

    @Override // androidx.camera.core.impl.w.f
    public String d() {
        return this.f3917c;
    }

    @Override // androidx.camera.core.impl.w.f
    public List<DeferrableSurface> e() {
        return this.f3916b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w.f) {
            w.f fVar = (w.f) obj;
            if (this.f3915a.equals(fVar.f()) && this.f3916b.equals(fVar.e()) && ((str = this.f3917c) != null ? str.equals(fVar.d()) : fVar.d() == null) && this.f3918d == fVar.c() && this.f3919e == fVar.g() && this.f3920f.equals(fVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.w.f
    public DeferrableSurface f() {
        return this.f3915a;
    }

    @Override // androidx.camera.core.impl.w.f
    public int g() {
        return this.f3919e;
    }

    public int hashCode() {
        int iHashCode = (((this.f3915a.hashCode() ^ 1000003) * 1000003) ^ this.f3916b.hashCode()) * 1000003;
        String str = this.f3917c;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f3918d) * 1000003) ^ this.f3919e) * 1000003) ^ this.f3920f.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f3915a + ", sharedSurfaces=" + this.f3916b + ", physicalCameraId=" + this.f3917c + ", mirrorMode=" + this.f3918d + ", surfaceGroupId=" + this.f3919e + ", dynamicRange=" + this.f3920f + "}";
    }

    private d(DeferrableSurface deferrableSurface, List<DeferrableSurface> list, String str, int i11, int i12, f0 f0Var) {
        this.f3915a = deferrableSurface;
        this.f3916b = list;
        this.f3917c = str;
        this.f3918d = i11;
        this.f3919e = i12;
        this.f3920f = f0Var;
    }
}
