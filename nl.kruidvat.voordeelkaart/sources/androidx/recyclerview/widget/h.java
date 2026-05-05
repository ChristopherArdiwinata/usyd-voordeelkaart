package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DiffUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<d> f8316a = new a();

    /* JADX INFO: compiled from: DiffUtil.java */
    class a implements Comparator<d> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f8319a - dVar2.f8319a;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class b {
        public abstract boolean a(int i11, int i12);

        public abstract boolean b(int i11, int i12);

        public abstract Object c(int i11, int i12);

        public abstract int d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f8317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8318b;

        c(int i11) {
            int[] iArr = new int[i11];
            this.f8317a = iArr;
            this.f8318b = iArr.length / 2;
        }

        int[] a() {
            return this.f8317a;
        }

        int b(int i11) {
            return this.f8317a[i11 + this.f8318b];
        }

        void c(int i11, int i12) {
            this.f8317a[i11 + this.f8318b] = i12;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f8321c;

        d(int i11, int i12, int i13) {
            this.f8319a = i11;
            this.f8320b = i12;
            this.f8321c = i13;
        }

        int a() {
            return this.f8319a + this.f8321c;
        }

        int b() {
            return this.f8320b + this.f8321c;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f8322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f8323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f8324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f8325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f8326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f8327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f8328g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z11) {
            this.f8322a = list;
            this.f8323b = iArr;
            this.f8324c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f8325d = bVar;
            this.f8326e = bVar.e();
            this.f8327f = bVar.d();
            this.f8328g = z11;
            a();
            d();
        }

        private void a() {
            d dVar = this.f8322a.isEmpty() ? null : this.f8322a.get(0);
            if (dVar == null || dVar.f8319a != 0 || dVar.f8320b != 0) {
                this.f8322a.add(0, new d(0, 0, 0));
            }
            this.f8322a.add(new d(this.f8326e, this.f8327f, 0));
        }

        private void c(int i11) {
            int size = this.f8322a.size();
            int iB = 0;
            for (int i12 = 0; i12 < size; i12++) {
                d dVar = this.f8322a.get(i12);
                while (iB < dVar.f8320b) {
                    if (this.f8324c[iB] == 0 && this.f8325d.b(i11, iB)) {
                        int i13 = this.f8325d.a(i11, iB) ? 8 : 4;
                        this.f8323b[i11] = (iB << 4) | i13;
                        this.f8324c[iB] = (i11 << 4) | i13;
                        return;
                    }
                    iB++;
                }
                iB = dVar.b();
            }
        }

        private void d() {
            for (d dVar : this.f8322a) {
                for (int i11 = 0; i11 < dVar.f8321c; i11++) {
                    int i12 = dVar.f8319a + i11;
                    int i13 = dVar.f8320b + i11;
                    int i14 = this.f8325d.a(i12, i13) ? 1 : 2;
                    this.f8323b[i12] = (i13 << 4) | i14;
                    this.f8324c[i13] = (i12 << 4) | i14;
                }
            }
            if (this.f8328g) {
                e();
            }
        }

        private void e() {
            int iA = 0;
            for (d dVar : this.f8322a) {
                while (iA < dVar.f8319a) {
                    if (this.f8323b[iA] == 0) {
                        c(iA);
                    }
                    iA++;
                }
                iA = dVar.a();
            }
        }

        private static g f(Collection<g> collection, int i11, boolean z11) {
            g next;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.f8329a == i11 && next.f8331c == z11) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next2 = it.next();
                if (z11) {
                    next2.f8330b--;
                } else {
                    next2.f8330b++;
                }
            }
            return next;
        }

        public void b(@NonNull o oVar) {
            int i11;
            androidx.recyclerview.widget.e eVar = oVar instanceof androidx.recyclerview.widget.e ? (androidx.recyclerview.widget.e) oVar : new androidx.recyclerview.widget.e(oVar);
            int i12 = this.f8326e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i13 = this.f8326e;
            int i14 = this.f8327f;
            for (int size = this.f8322a.size() - 1; size >= 0; size--) {
                d dVar = this.f8322a.get(size);
                int iA = dVar.a();
                int iB = dVar.b();
                while (true) {
                    if (i13 <= iA) {
                        break;
                    }
                    i13--;
                    int i15 = this.f8323b[i13];
                    if ((i15 & 12) != 0) {
                        int i16 = i15 >> 4;
                        g gVarF = f(arrayDeque, i16, false);
                        if (gVarF != null) {
                            int i17 = (i12 - gVarF.f8330b) - 1;
                            eVar.d(i13, i17);
                            if ((i15 & 4) != 0) {
                                eVar.c(i17, 1, this.f8325d.c(i13, i16));
                            }
                        } else {
                            arrayDeque.add(new g(i13, (i12 - i13) - 1, true));
                        }
                    } else {
                        eVar.b(i13, 1);
                        i12--;
                    }
                }
                while (i14 > iB) {
                    i14--;
                    int i18 = this.f8324c[i14];
                    if ((i18 & 12) != 0) {
                        int i19 = i18 >> 4;
                        g gVarF2 = f(arrayDeque, i19, true);
                        if (gVarF2 == null) {
                            arrayDeque.add(new g(i14, i12 - i13, false));
                        } else {
                            eVar.d((i12 - gVarF2.f8330b) - 1, i13);
                            if ((i18 & 4) != 0) {
                                eVar.c(i13, 1, this.f8325d.c(i19, i14));
                            }
                        }
                    } else {
                        eVar.a(i13, 1);
                        i12++;
                    }
                }
                int i21 = dVar.f8319a;
                int i22 = dVar.f8320b;
                for (i11 = 0; i11 < dVar.f8321c; i11++) {
                    if ((this.f8323b[i21] & 15) == 2) {
                        eVar.c(i21, 1, this.f8325d.c(i21, i22));
                    }
                    i21++;
                    i22++;
                }
                i13 = dVar.f8319a;
                i14 = dVar.f8320b;
            }
            eVar.e();
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class f<T> {
        public abstract boolean a(@NonNull T t11, @NonNull T t12);

        public abstract boolean b(@NonNull T t11, @NonNull T t12);

        public Object c(@NonNull T t11, @NonNull T t12) {
            return null;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8331c;

        g(int i11, int i12, boolean z11) {
            this.f8329a = i11;
            this.f8330b = i12;
            this.f8331c = z11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiffUtil.java */
    static class C0112h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8334c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8335d;

        public C0112h() {
        }

        int a() {
            return this.f8335d - this.f8334c;
        }

        int b() {
            return this.f8333b - this.f8332a;
        }

        public C0112h(int i11, int i12, int i13, int i14) {
            this.f8332a = i11;
            this.f8333b = i12;
            this.f8334c = i13;
            this.f8335d = i14;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8339d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f8340e;

        i() {
        }

        int a() {
            return Math.min(this.f8338c - this.f8336a, this.f8339d - this.f8337b);
        }

        boolean b() {
            return this.f8339d - this.f8337b != this.f8338c - this.f8336a;
        }

        boolean c() {
            return this.f8339d - this.f8337b > this.f8338c - this.f8336a;
        }

        @NonNull
        d d() {
            if (b()) {
                return this.f8340e ? new d(this.f8336a, this.f8337b, a()) : c() ? new d(this.f8336a, this.f8337b + 1, a()) : new d(this.f8336a + 1, this.f8337b, a());
            }
            int i11 = this.f8336a;
            return new d(i11, this.f8337b, this.f8338c - i11);
        }
    }

    private static i a(C0112h c0112h, b bVar, c cVar, c cVar2, int i11) {
        int iB;
        int i12;
        int i13;
        boolean z11 = (c0112h.b() - c0112h.a()) % 2 == 0;
        int iB2 = c0112h.b() - c0112h.a();
        int i14 = -i11;
        for (int i15 = i14; i15 <= i11; i15 += 2) {
            if (i15 == i14 || (i15 != i11 && cVar2.b(i15 + 1) < cVar2.b(i15 - 1))) {
                iB = cVar2.b(i15 + 1);
                i12 = iB;
            } else {
                iB = cVar2.b(i15 - 1);
                i12 = iB - 1;
            }
            int i16 = c0112h.f8335d - ((c0112h.f8333b - i12) - i15);
            int i17 = (i11 == 0 || i12 != iB) ? i16 : i16 + 1;
            while (i12 > c0112h.f8332a && i16 > c0112h.f8334c && bVar.b(i12 - 1, i16 - 1)) {
                i12--;
                i16--;
            }
            cVar2.c(i15, i12);
            if (z11 && (i13 = iB2 - i15) >= i14 && i13 <= i11 && cVar.b(i13) >= i12) {
                i iVar = new i();
                iVar.f8336a = i12;
                iVar.f8337b = i16;
                iVar.f8338c = iB;
                iVar.f8339d = i17;
                iVar.f8340e = true;
                return iVar;
            }
        }
        return null;
    }

    @NonNull
    public static e b(@NonNull b bVar) {
        return c(bVar, true);
    }

    @NonNull
    public static e c(@NonNull b bVar, boolean z11) {
        int iE = bVar.e();
        int iD = bVar.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0112h(0, iE, 0, iD));
        int i11 = ((((iE + iD) + 1) / 2) * 2) + 1;
        c cVar = new c(i11);
        c cVar2 = new c(i11);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0112h c0112h = (C0112h) arrayList2.remove(arrayList2.size() - 1);
            i iVarE = e(c0112h, bVar, cVar, cVar2);
            if (iVarE != null) {
                if (iVarE.a() > 0) {
                    arrayList.add(iVarE.d());
                }
                C0112h c0112h2 = arrayList3.isEmpty() ? new C0112h() : (C0112h) arrayList3.remove(arrayList3.size() - 1);
                c0112h2.f8332a = c0112h.f8332a;
                c0112h2.f8334c = c0112h.f8334c;
                c0112h2.f8333b = iVarE.f8336a;
                c0112h2.f8335d = iVarE.f8337b;
                arrayList2.add(c0112h2);
                c0112h.f8333b = c0112h.f8333b;
                c0112h.f8335d = c0112h.f8335d;
                c0112h.f8332a = iVarE.f8338c;
                c0112h.f8334c = iVarE.f8339d;
                arrayList2.add(c0112h);
            } else {
                arrayList3.add(c0112h);
            }
        }
        Collections.sort(arrayList, f8316a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z11);
    }

    private static i d(C0112h c0112h, b bVar, c cVar, c cVar2, int i11) {
        int iB;
        int i12;
        int i13;
        boolean z11 = Math.abs(c0112h.b() - c0112h.a()) % 2 == 1;
        int iB2 = c0112h.b() - c0112h.a();
        int i14 = -i11;
        for (int i15 = i14; i15 <= i11; i15 += 2) {
            if (i15 == i14 || (i15 != i11 && cVar.b(i15 + 1) > cVar.b(i15 - 1))) {
                iB = cVar.b(i15 + 1);
                i12 = iB;
            } else {
                iB = cVar.b(i15 - 1);
                i12 = iB + 1;
            }
            int i16 = (c0112h.f8334c + (i12 - c0112h.f8332a)) - i15;
            int i17 = (i11 == 0 || i12 != iB) ? i16 : i16 - 1;
            while (i12 < c0112h.f8333b && i16 < c0112h.f8335d && bVar.b(i12, i16)) {
                i12++;
                i16++;
            }
            cVar.c(i15, i12);
            if (z11 && (i13 = iB2 - i15) >= i14 + 1 && i13 <= i11 - 1 && cVar2.b(i13) <= i12) {
                i iVar = new i();
                iVar.f8336a = iB;
                iVar.f8337b = i17;
                iVar.f8338c = i12;
                iVar.f8339d = i16;
                iVar.f8340e = false;
                return iVar;
            }
        }
        return null;
    }

    private static i e(C0112h c0112h, b bVar, c cVar, c cVar2) {
        if (c0112h.b() >= 1 && c0112h.a() >= 1) {
            int iB = ((c0112h.b() + c0112h.a()) + 1) / 2;
            cVar.c(1, c0112h.f8332a);
            cVar2.c(1, c0112h.f8333b);
            for (int i11 = 0; i11 < iB; i11++) {
                i iVarD = d(c0112h, bVar, cVar, cVar2, i11);
                if (iVarD != null) {
                    return iVarD;
                }
                i iVarA = a(c0112h, bVar, cVar, cVar2, i11);
                if (iVarA != null) {
                    return iVarA;
                }
            }
        }
        return null;
    }
}
