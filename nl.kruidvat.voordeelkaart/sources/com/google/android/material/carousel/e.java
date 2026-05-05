package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: KeylineState.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<c> f17429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f17432f;

    /* JADX INFO: compiled from: KeylineState.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f17433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17434b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f17436d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f17437e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<c> f17435c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f17438f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f17439g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f17440h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f17441i = -1;

        public b(float f11, int i11) {
            this.f17433a = f11;
            this.f17434b = i11;
        }

        private static float j(float f11, float f12, int i11, int i12) {
            return (f11 - (i11 * f12)) + (i12 * f12);
        }

        @NonNull
        public b a(float f11, float f12, float f13) {
            return d(f11, f12, f13, false, true);
        }

        @NonNull
        public b b(float f11, float f12, float f13) {
            return c(f11, f12, f13, false);
        }

        @NonNull
        public b c(float f11, float f12, float f13, boolean z11) {
            return d(f11, f12, f13, z11, false);
        }

        @NonNull
        public b d(float f11, float f12, float f13, boolean z11, boolean z12) {
            float fAbs;
            float f14 = f13 / 2.0f;
            float f15 = f11 - f14;
            float f16 = f14 + f11;
            int i11 = this.f17434b;
            if (f16 > i11) {
                fAbs = Math.abs(f16 - Math.max(f16 - f13, i11));
            } else {
                fAbs = 0.0f;
                if (f15 < 0.0f) {
                    fAbs = Math.abs(f15 - Math.min(f15 + f13, 0.0f));
                }
            }
            return e(f11, f12, f13, z11, z12, fAbs);
        }

        @NonNull
        public b e(float f11, float f12, float f13, boolean z11, boolean z12, float f14) {
            return f(f11, f12, f13, z11, z12, f14, 0.0f, 0.0f);
        }

        @NonNull
        public b f(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15, float f16) {
            if (f13 <= 0.0f) {
                return this;
            }
            if (z12) {
                if (z11) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i11 = this.f17441i;
                if (i11 != -1 && i11 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f17441i = this.f17435c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f11, f12, f13, z12, f14, f15, f16);
            if (z11) {
                if (this.f17436d == null) {
                    this.f17436d = cVar;
                    this.f17438f = this.f17435c.size();
                }
                if (this.f17439g != -1 && this.f17435c.size() - this.f17439g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f13 != this.f17436d.f17445d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f17437e = cVar;
                this.f17439g = this.f17435c.size();
            } else {
                if (this.f17436d == null && cVar.f17445d < this.f17440h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f17437e != null && cVar.f17445d > this.f17440h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f17440h = cVar.f17445d;
            this.f17435c.add(cVar);
            return this;
        }

        @NonNull
        public b g(float f11, float f12, float f13, int i11) {
            return h(f11, f12, f13, i11, false);
        }

        @NonNull
        public b h(float f11, float f12, float f13, int i11, boolean z11) {
            if (i11 > 0 && f13 > 0.0f) {
                for (int i12 = 0; i12 < i11; i12++) {
                    c((i12 * f13) + f11, f12, f13, z11);
                }
            }
            return this;
        }

        @NonNull
        public e i() {
            if (this.f17436d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f17435c.size(); i11++) {
                c cVar = this.f17435c.get(i11);
                arrayList.add(new c(j(this.f17436d.f17443b, this.f17433a, this.f17438f, i11), cVar.f17443b, cVar.f17444c, cVar.f17445d, cVar.f17446e, cVar.f17447f, cVar.f17448g, cVar.f17449h));
            }
            return new e(this.f17433a, arrayList, this.f17438f, this.f17439g, this.f17434b);
        }
    }

    /* JADX INFO: compiled from: KeylineState.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f17442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f17443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f17444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f17445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f17446e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final float f17447f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final float f17448g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f17449h;

        c(float f11, float f12, float f13, float f14) {
            this(f11, f12, f13, f14, false, 0.0f, 0.0f, 0.0f);
        }

        static c a(c cVar, c cVar2, float f11) {
            return new c(yr.b.a(cVar.f17442a, cVar2.f17442a, f11), yr.b.a(cVar.f17443b, cVar2.f17443b, f11), yr.b.a(cVar.f17444c, cVar2.f17444c, f11), yr.b.a(cVar.f17445d, cVar2.f17445d, f11));
        }

        c(float f11, float f12, float f13, float f14, boolean z11, float f15, float f16, float f17) {
            this.f17442a = f11;
            this.f17443b = f12;
            this.f17444c = f13;
            this.f17445d = f14;
            this.f17446e = z11;
            this.f17447f = f15;
            this.f17448g = f16;
            this.f17449h = f17;
        }
    }

    static e o(e eVar, e eVar2, float f11) {
        if (eVar.g() != eVar2.g()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<c> listH = eVar.h();
        List<c> listH2 = eVar2.h();
        if (listH.size() != listH2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < eVar.h().size(); i11++) {
            arrayList.add(c.a(listH.get(i11), listH2.get(i11), f11));
        }
        return new e(eVar.g(), arrayList, yr.b.c(eVar.c(), eVar2.c(), f11), yr.b.c(eVar.j(), eVar2.j(), f11), eVar.f17432f);
    }

    static e p(e eVar, int i11) {
        b bVar = new b(eVar.g(), i11);
        float f11 = (i11 - eVar.k().f17443b) - (eVar.k().f17445d / 2.0f);
        int size = eVar.h().size() - 1;
        while (size >= 0) {
            c cVar = eVar.h().get(size);
            bVar.d((cVar.f17445d / 2.0f) + f11, cVar.f17444c, cVar.f17445d, size >= eVar.c() && size <= eVar.j(), cVar.f17446e);
            f11 += cVar.f17445d;
            size--;
        }
        return bVar.i();
    }

    int a() {
        return this.f17432f;
    }

    c b() {
        return this.f17429c.get(this.f17430d);
    }

    int c() {
        return this.f17430d;
    }

    c d() {
        return this.f17429c.get(0);
    }

    c e() {
        for (int i11 = 0; i11 < this.f17429c.size(); i11++) {
            c cVar = this.f17429c.get(i11);
            if (!cVar.f17446e) {
                return cVar;
            }
        }
        return null;
    }

    List<c> f() {
        return this.f17429c.subList(this.f17430d, this.f17431e + 1);
    }

    float g() {
        return this.f17427a;
    }

    List<c> h() {
        return this.f17429c;
    }

    c i() {
        return this.f17429c.get(this.f17431e);
    }

    int j() {
        return this.f17431e;
    }

    c k() {
        return this.f17429c.get(r0.size() - 1);
    }

    c l() {
        for (int size = this.f17429c.size() - 1; size >= 0; size--) {
            c cVar = this.f17429c.get(size);
            if (!cVar.f17446e) {
                return cVar;
            }
        }
        return null;
    }

    int m() {
        Iterator<c> it = this.f17429c.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().f17446e) {
                i11++;
            }
        }
        return this.f17429c.size() - i11;
    }

    int n() {
        return this.f17428b;
    }

    private e(float f11, List<c> list, int i11, int i12, int i13) {
        this.f17427a = f11;
        this.f17429c = Collections.unmodifiableList(list);
        this.f17430d = i11;
        this.f17431e = i12;
        while (i11 <= i12) {
            if (list.get(i11).f17447f == 0.0f) {
                this.f17428b++;
            }
            i11++;
        }
        this.f17432f = i13;
    }
}
