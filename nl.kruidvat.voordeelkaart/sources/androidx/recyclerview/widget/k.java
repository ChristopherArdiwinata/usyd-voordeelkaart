package androidx.recyclerview.widget;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: GapWorker.java */
/* JADX INFO: loaded from: classes3.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ThreadLocal<k> f8376e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static Comparator<c> f8377f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f8379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f8380c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<RecyclerView> f8378a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<c> f8381d = new ArrayList<>();

    /* JADX INFO: compiled from: GapWorker.java */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f8389d;
            if ((recyclerView == null) != (cVar2.f8389d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z11 = cVar.f8386a;
            if (z11 != cVar2.f8386a) {
                return z11 ? -1 : 1;
            }
            int i11 = cVar2.f8387b - cVar.f8387b;
            if (i11 != 0) {
                return i11;
            }
            int i12 = cVar.f8388c - cVar2.f8388c;
            if (i12 != 0) {
                return i12;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    static class b implements RecyclerView.q.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f8384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8385d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q.c
        public void a(int i11, int i12) {
            if (i11 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i12 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i13 = this.f8385d;
            int i14 = i13 * 2;
            int[] iArr = this.f8384c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f8384c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i14 >= iArr.length) {
                int[] iArr3 = new int[i13 * 4];
                this.f8384c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f8384c;
            iArr4[i14] = i11;
            iArr4[i14 + 1] = i12;
            this.f8385d++;
        }

        void b() {
            int[] iArr = this.f8384c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f8385d = 0;
        }

        void c(RecyclerView recyclerView, boolean z11) {
            this.f8385d = 0;
            int[] iArr = this.f8384c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.q qVar = recyclerView.f8030n;
            if (recyclerView.f8028m == null || qVar == null || !qVar.E0()) {
                return;
            }
            if (z11) {
                if (!recyclerView.f8012e.p()) {
                    qVar.E(recyclerView.f8028m.e(), this);
                }
            } else if (!recyclerView.u0()) {
                qVar.D(this.f8382a, this.f8383b, recyclerView.f8042t2, this);
            }
            int i11 = this.f8385d;
            if (i11 > qVar.f8145m) {
                qVar.f8145m = i11;
                qVar.f8146n = z11;
                recyclerView.f8007c.P();
            }
        }

        boolean d(int i11) {
            if (this.f8384c != null) {
                int i12 = this.f8385d * 2;
                for (int i13 = 0; i13 < i12; i13 += 2) {
                    if (this.f8384c[i13] == i11) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i11, int i12) {
            this.f8382a = i11;
            this.f8383b = i12;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f8389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8390e;

        c() {
        }

        public void a() {
            this.f8386a = false;
            this.f8387b = 0;
            this.f8388c = 0;
            this.f8389d = null;
            this.f8390e = 0;
        }
    }

    k() {
    }

    private void b() {
        c cVar;
        int size = this.f8378a.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView recyclerView = this.f8378a.get(i12);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f8041s2.c(recyclerView, false);
                i11 += recyclerView.f8041s2.f8385d;
            }
        }
        this.f8381d.ensureCapacity(i11);
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            RecyclerView recyclerView2 = this.f8378a.get(i14);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f8041s2;
                int iAbs = Math.abs(bVar.f8382a) + Math.abs(bVar.f8383b);
                for (int i15 = 0; i15 < bVar.f8385d * 2; i15 += 2) {
                    if (i13 >= this.f8381d.size()) {
                        cVar = new c();
                        this.f8381d.add(cVar);
                    } else {
                        cVar = this.f8381d.get(i13);
                    }
                    int[] iArr = bVar.f8384c;
                    int i16 = iArr[i15 + 1];
                    cVar.f8386a = i16 <= iAbs;
                    cVar.f8387b = iAbs;
                    cVar.f8388c = i16;
                    cVar.f8389d = recyclerView2;
                    cVar.f8390e = iArr[i15];
                    i13++;
                }
            }
        }
        Collections.sort(this.f8381d, f8377f);
    }

    private void c(c cVar, long j11) {
        RecyclerView.g0 g0VarI = i(cVar.f8389d, cVar.f8390e, cVar.f8386a ? Long.MAX_VALUE : j11);
        if (g0VarI == null || g0VarI.f8101b == null || !g0VarI.u() || g0VarI.v()) {
            return;
        }
        h(g0VarI.f8101b.get(), j11);
    }

    private void d(long j11) {
        for (int i11 = 0; i11 < this.f8381d.size(); i11++) {
            c cVar = this.f8381d.get(i11);
            if (cVar.f8389d == null) {
                return;
            }
            c(cVar, j11);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i11) {
        int iJ = recyclerView.f8014f.j();
        for (int i12 = 0; i12 < iJ; i12++) {
            RecyclerView.g0 g0VarM0 = RecyclerView.m0(recyclerView.f8014f.i(i12));
            if (g0VarM0.f8102c == i11 && !g0VarM0.v()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j11) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f8010d1 && recyclerView.f8014f.j() != 0) {
            recyclerView.f1();
        }
        b bVar = recyclerView.f8041s2;
        bVar.c(recyclerView, true);
        if (bVar.f8385d != 0) {
            try {
                Trace.beginSection(j11 == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                recyclerView.f8042t2.f(recyclerView.f8028m);
                for (int i11 = 0; i11 < bVar.f8385d * 2; i11 += 2) {
                    i(recyclerView, bVar.f8384c[i11], j11);
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    private RecyclerView.g0 i(RecyclerView recyclerView, int i11, long j11) {
        if (e(recyclerView, i11)) {
            return null;
        }
        RecyclerView.x xVar = recyclerView.f8007c;
        if (j11 == Long.MAX_VALUE) {
            try {
                if (j7.j.c()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } catch (Throwable th2) {
                recyclerView.R0(false);
                Trace.endSection();
                throw th2;
            }
        }
        recyclerView.P0();
        RecyclerView.g0 g0VarN = xVar.N(i11, false, j11);
        if (g0VarN != null) {
            if (!g0VarN.u() || g0VarN.v()) {
                xVar.a(g0VarN, false);
            } else {
                xVar.G(g0VarN.f8100a);
            }
        }
        recyclerView.R0(false);
        Trace.endSection();
        return g0VarN;
    }

    public void a(RecyclerView recyclerView) {
        if (RecyclerView.P2 && this.f8378a.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.f8378a.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i11, int i12) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.P2 && !this.f8378a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f8379b == 0) {
                this.f8379b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.f8041s2.e(i11, i12);
    }

    void g(long j11) {
        b();
        d(j11);
    }

    public void j(RecyclerView recyclerView) {
        boolean zRemove = this.f8378a.remove(recyclerView);
        if (RecyclerView.P2 && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Trace.beginSection("RV Prefetch");
            if (!this.f8378a.isEmpty()) {
                int size = this.f8378a.size();
                long jMax = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    RecyclerView recyclerView = this.f8378a.get(i11);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f8380c);
                }
            }
        } finally {
            this.f8379b = 0L;
            Trace.endSection();
        }
    }
}
