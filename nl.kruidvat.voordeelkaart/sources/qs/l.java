package qs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ShapeAppearanceModel.java */
/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f63658m = new j(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f63659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f63660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f63661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    e f63662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f63663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d f63664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    d f63665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    d f63666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f63667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    g f63668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    g f63669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f63670l;

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public interface c {
        @NonNull
        d a(@NonNull d dVar);
    }

    @NonNull
    public static b a() {
        return new b();
    }

    @NonNull
    public static b b(Context context, int i11, int i12) {
        return c(context, i11, i12, 0);
    }

    @NonNull
    private static b c(Context context, int i11, int i12, int i13) {
        return d(context, i11, i12, new qs.a(i13));
    }

    @NonNull
    private static b d(Context context, int i11, int i12, @NonNull d dVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i11);
        if (i12 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i12, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(xr.l.U5);
        try {
            int i13 = typedArrayObtainStyledAttributes.getInt(xr.l.V5, 0);
            int i14 = typedArrayObtainStyledAttributes.getInt(xr.l.Y5, i13);
            int i15 = typedArrayObtainStyledAttributes.getInt(xr.l.Z5, i13);
            int i16 = typedArrayObtainStyledAttributes.getInt(xr.l.X5, i13);
            int i17 = typedArrayObtainStyledAttributes.getInt(xr.l.W5, i13);
            d dVarM = m(typedArrayObtainStyledAttributes, xr.l.f88060a6, dVar);
            d dVarM2 = m(typedArrayObtainStyledAttributes, xr.l.f88090d6, dVarM);
            d dVarM3 = m(typedArrayObtainStyledAttributes, xr.l.f88100e6, dVarM);
            d dVarM4 = m(typedArrayObtainStyledAttributes, xr.l.f88080c6, dVarM);
            return new b().B(i14, dVarM2).F(i15, dVarM3).w(i16, dVarM4).s(i17, m(typedArrayObtainStyledAttributes, xr.l.f88070b6, dVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static b e(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        return f(context, attributeSet, i11, i12, 0);
    }

    @NonNull
    public static b f(@NonNull Context context, AttributeSet attributeSet, int i11, int i12, int i13) {
        return g(context, attributeSet, i11, i12, new qs.a(i13));
    }

    @NonNull
    public static b g(@NonNull Context context, AttributeSet attributeSet, int i11, int i12, @NonNull d dVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xr.l.H4, i11, i12);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(xr.l.I4, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(xr.l.J4, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, dVar);
    }

    @NonNull
    public static d m(@NonNull TypedArray typedArray, int i11, @NonNull d dVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i11);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                return new qs.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i12 == 6) {
                return new j(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return dVar;
    }

    @NonNull
    public g h() {
        return this.f63669k;
    }

    @NonNull
    public e i() {
        return this.f63662d;
    }

    @NonNull
    public d j() {
        return this.f63666h;
    }

    @NonNull
    public e k() {
        return this.f63661c;
    }

    @NonNull
    public d l() {
        return this.f63665g;
    }

    @NonNull
    public g n() {
        return this.f63670l;
    }

    @NonNull
    public g o() {
        return this.f63668j;
    }

    @NonNull
    public g p() {
        return this.f63667i;
    }

    @NonNull
    public e q() {
        return this.f63659a;
    }

    @NonNull
    public d r() {
        return this.f63663e;
    }

    @NonNull
    public e s() {
        return this.f63660b;
    }

    @NonNull
    public d t() {
        return this.f63664f;
    }

    @NonNull
    public String toString() {
        return "[" + r() + ", " + t() + ", " + l() + ", " + j() + "]";
    }

    public boolean u() {
        return (this.f63660b instanceof k) && (this.f63659a instanceof k) && (this.f63661c instanceof k) && (this.f63662d instanceof k);
    }

    public boolean v(@NonNull RectF rectF) {
        boolean z11 = this.f63670l.getClass().equals(g.class) && this.f63668j.getClass().equals(g.class) && this.f63667i.getClass().equals(g.class) && this.f63669k.getClass().equals(g.class);
        float fA = this.f63663e.a(rectF);
        return z11 && ((this.f63664f.a(rectF) > fA ? 1 : (this.f63664f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f63666h.a(rectF) > fA ? 1 : (this.f63666h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f63665g.a(rectF) > fA ? 1 : (this.f63665g.a(rectF) == fA ? 0 : -1)) == 0) && u();
    }

    @NonNull
    public b w() {
        return new b(this);
    }

    @NonNull
    public l x(float f11) {
        return w().o(f11).m();
    }

    @NonNull
    public l y(@NonNull d dVar) {
        return w().p(dVar).m();
    }

    @NonNull
    public l z(@NonNull c cVar) {
        return w().E(cVar.a(r())).I(cVar.a(t())).v(cVar.a(j())).z(cVar.a(l())).m();
    }

    private l(@NonNull b bVar) {
        this.f63659a = bVar.f63671a;
        this.f63660b = bVar.f63672b;
        this.f63661c = bVar.f63673c;
        this.f63662d = bVar.f63674d;
        this.f63663e = bVar.f63675e;
        this.f63664f = bVar.f63676f;
        this.f63665g = bVar.f63677g;
        this.f63666h = bVar.f63678h;
        this.f63667i = bVar.f63679i;
        this.f63668j = bVar.f63680j;
        this.f63669k = bVar.f63681k;
        this.f63670l = bVar.f63682l;
    }

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private e f63671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private e f63672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        private e f63673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        private e f63674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        private d f63675e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NonNull
        private d f63676f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NonNull
        private d f63677g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NonNull
        private d f63678h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NonNull
        private g f63679i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NonNull
        private g f63680j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NonNull
        private g f63681k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NonNull
        private g f63682l;

        public b() {
            this.f63671a = i.b();
            this.f63672b = i.b();
            this.f63673c = i.b();
            this.f63674d = i.b();
            this.f63675e = new qs.a(0.0f);
            this.f63676f = new qs.a(0.0f);
            this.f63677g = new qs.a(0.0f);
            this.f63678h = new qs.a(0.0f);
            this.f63679i = i.c();
            this.f63680j = i.c();
            this.f63681k = i.c();
            this.f63682l = i.c();
        }

        private static float n(e eVar) {
            if (eVar instanceof k) {
                return ((k) eVar).f63657a;
            }
            if (eVar instanceof f) {
                return ((f) eVar).f63608a;
            }
            return -1.0f;
        }

        @NonNull
        public b A(@NonNull g gVar) {
            this.f63679i = gVar;
            return this;
        }

        @NonNull
        public b B(int i11, @NonNull d dVar) {
            return C(i.a(i11)).E(dVar);
        }

        @NonNull
        public b C(@NonNull e eVar) {
            this.f63671a = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                D(fN);
            }
            return this;
        }

        @NonNull
        public b D(float f11) {
            this.f63675e = new qs.a(f11);
            return this;
        }

        @NonNull
        public b E(@NonNull d dVar) {
            this.f63675e = dVar;
            return this;
        }

        @NonNull
        public b F(int i11, @NonNull d dVar) {
            return G(i.a(i11)).I(dVar);
        }

        @NonNull
        public b G(@NonNull e eVar) {
            this.f63672b = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                H(fN);
            }
            return this;
        }

        @NonNull
        public b H(float f11) {
            this.f63676f = new qs.a(f11);
            return this;
        }

        @NonNull
        public b I(@NonNull d dVar) {
            this.f63676f = dVar;
            return this;
        }

        @NonNull
        public l m() {
            return new l(this);
        }

        @NonNull
        public b o(float f11) {
            return D(f11).H(f11).y(f11).u(f11);
        }

        @NonNull
        public b p(@NonNull d dVar) {
            return E(dVar).I(dVar).z(dVar).v(dVar);
        }

        @NonNull
        public b q(int i11, float f11) {
            return r(i.a(i11)).o(f11);
        }

        @NonNull
        public b r(@NonNull e eVar) {
            return C(eVar).G(eVar).x(eVar).t(eVar);
        }

        @NonNull
        public b s(int i11, @NonNull d dVar) {
            return t(i.a(i11)).v(dVar);
        }

        @NonNull
        public b t(@NonNull e eVar) {
            this.f63674d = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                u(fN);
            }
            return this;
        }

        @NonNull
        public b u(float f11) {
            this.f63678h = new qs.a(f11);
            return this;
        }

        @NonNull
        public b v(@NonNull d dVar) {
            this.f63678h = dVar;
            return this;
        }

        @NonNull
        public b w(int i11, @NonNull d dVar) {
            return x(i.a(i11)).z(dVar);
        }

        @NonNull
        public b x(@NonNull e eVar) {
            this.f63673c = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                y(fN);
            }
            return this;
        }

        @NonNull
        public b y(float f11) {
            this.f63677g = new qs.a(f11);
            return this;
        }

        @NonNull
        public b z(@NonNull d dVar) {
            this.f63677g = dVar;
            return this;
        }

        public b(@NonNull l lVar) {
            this.f63671a = i.b();
            this.f63672b = i.b();
            this.f63673c = i.b();
            this.f63674d = i.b();
            this.f63675e = new qs.a(0.0f);
            this.f63676f = new qs.a(0.0f);
            this.f63677g = new qs.a(0.0f);
            this.f63678h = new qs.a(0.0f);
            this.f63679i = i.c();
            this.f63680j = i.c();
            this.f63681k = i.c();
            this.f63682l = i.c();
            this.f63671a = lVar.f63659a;
            this.f63672b = lVar.f63660b;
            this.f63673c = lVar.f63661c;
            this.f63674d = lVar.f63662d;
            this.f63675e = lVar.f63663e;
            this.f63676f = lVar.f63664f;
            this.f63677g = lVar.f63665g;
            this.f63678h = lVar.f63666h;
            this.f63679i = lVar.f63667i;
            this.f63680j = lVar.f63668j;
            this.f63681k = lVar.f63669k;
            this.f63682l = lVar.f63670l;
        }
    }

    public l() {
        this.f63659a = i.b();
        this.f63660b = i.b();
        this.f63661c = i.b();
        this.f63662d = i.b();
        this.f63663e = new qs.a(0.0f);
        this.f63664f = new qs.a(0.0f);
        this.f63665g = new qs.a(0.0f);
        this.f63666h = new qs.a(0.0f);
        this.f63667i = i.c();
        this.f63668j = i.c();
        this.f63669k = i.c();
        this.f63670l = i.c();
    }
}
