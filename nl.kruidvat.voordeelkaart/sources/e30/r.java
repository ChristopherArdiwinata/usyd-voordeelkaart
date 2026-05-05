package e30;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: OutboundFlowController.java */
/* JADX INFO: loaded from: classes5.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f24864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f30.c f24865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24866c = 65535;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f24867d = new c(0, 65535, null);

    /* JADX INFO: compiled from: OutboundFlowController.java */
    public interface b {
        void b(int i11);
    }

    /* JADX INFO: compiled from: OutboundFlowController.java */
    public final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f24869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f24870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24871d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f24872e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final b f24873f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final jf0.e f24868a = new jf0.e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f24874g = false;

        c(int i11, int i12, b bVar) {
            this.f24870c = i11;
            this.f24871d = i12;
            this.f24873f = bVar;
        }

        void a(int i11) {
            this.f24872e += i11;
        }

        int b() {
            return this.f24872e;
        }

        void c() {
            this.f24872e = 0;
        }

        void d(jf0.e eVar, int i11, boolean z11) {
            this.f24868a.c0(eVar, i11);
            this.f24874g |= z11;
        }

        boolean e() {
            return this.f24868a.getSize() > 0;
        }

        int f(int i11) {
            if (i11 <= 0 || Integer.MAX_VALUE - i11 >= this.f24871d) {
                int i12 = this.f24871d + i11;
                this.f24871d = i12;
                return i12;
            }
            throw new IllegalArgumentException("Window size overflow for stream: " + this.f24870c);
        }

        int g() {
            return Math.max(0, Math.min(this.f24871d, (int) this.f24868a.getSize()));
        }

        int h() {
            return g() - this.f24872e;
        }

        int i() {
            return this.f24871d;
        }

        int j() {
            return Math.min(this.f24871d, r.this.f24867d.i());
        }

        void k(jf0.e eVar, int i11, boolean z11) {
            do {
                int iMin = Math.min(i11, r.this.f24865b.J0());
                int i12 = -iMin;
                r.this.f24867d.f(i12);
                f(i12);
                try {
                    r.this.f24865b.Z(eVar.getSize() == ((long) iMin) && z11, this.f24870c, eVar, iMin);
                    this.f24873f.b(iMin);
                    i11 -= iMin;
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            } while (i11 > 0);
        }

        int l(int i11, e eVar) {
            Runnable runnable;
            int iMin = Math.min(i11, j());
            int size = 0;
            while (e() && iMin > 0) {
                if (iMin >= this.f24868a.getSize()) {
                    size += (int) this.f24868a.getSize();
                    jf0.e eVar2 = this.f24868a;
                    k(eVar2, (int) eVar2.getSize(), this.f24874g);
                } else {
                    size += iMin;
                    k(this.f24868a, iMin, false);
                }
                eVar.b();
                iMin = Math.min(i11 - size, j());
            }
            if (!e() && (runnable = this.f24869b) != null) {
                runnable.run();
                this.f24869b = null;
            }
            return size;
        }
    }

    /* JADX INFO: compiled from: OutboundFlowController.java */
    public interface d {
        c[] a();
    }

    /* JADX INFO: compiled from: OutboundFlowController.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24876a;

        private e() {
        }

        boolean a() {
            return this.f24876a > 0;
        }

        void b() {
            this.f24876a++;
        }
    }

    public r(d dVar, f30.c cVar) {
        this.f24864a = (d) ct.o.o(dVar, "transport");
        this.f24865b = (f30.c) ct.o.o(cVar, "frameWriter");
    }

    public c c(b bVar, int i11) {
        return new c(i11, this.f24866c, (b) ct.o.o(bVar, "stream"));
    }

    public void d(boolean z11, c cVar, jf0.e eVar, boolean z12) {
        ct.o.o(eVar, "source");
        int iJ = cVar.j();
        boolean zE = cVar.e();
        int size = (int) eVar.getSize();
        if (zE || iJ < size) {
            if (!zE && iJ > 0) {
                cVar.k(eVar, iJ, false);
            }
            cVar.d(eVar, (int) eVar.getSize(), z11);
        } else {
            cVar.k(eVar, size, z11);
        }
        if (z12) {
            e();
        }
    }

    public void e() {
        try {
            this.f24865b.flush();
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public boolean f(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Invalid initial window size: " + i11);
        }
        int i12 = i11 - this.f24866c;
        this.f24866c = i11;
        for (c cVar : this.f24864a.a()) {
            cVar.f(i12);
        }
        return i12 > 0;
    }

    public int g(c cVar, int i11) {
        if (cVar == null) {
            int iF = this.f24867d.f(i11);
            h();
            return iF;
        }
        int iF2 = cVar.f(i11);
        e eVar = new e();
        cVar.l(cVar.j(), eVar);
        if (eVar.a()) {
            e();
        }
        return iF2;
    }

    public void h() {
        int i11;
        c[] cVarArrA = this.f24864a.a();
        Collections.shuffle(Arrays.asList(cVarArrA));
        int i12 = this.f24867d.i();
        int length = cVarArrA.length;
        while (true) {
            i11 = 0;
            if (length <= 0 || i12 <= 0) {
                break;
            }
            int iCeil = (int) Math.ceil(i12 / length);
            for (int i13 = 0; i13 < length && i12 > 0; i13++) {
                c cVar = cVarArrA[i13];
                int iMin = Math.min(i12, Math.min(cVar.h(), iCeil));
                if (iMin > 0) {
                    cVar.a(iMin);
                    i12 -= iMin;
                }
                if (cVar.h() > 0) {
                    cVarArrA[i11] = cVar;
                    i11++;
                }
            }
            length = i11;
        }
        e eVar = new e();
        c[] cVarArrA2 = this.f24864a.a();
        int length2 = cVarArrA2.length;
        while (i11 < length2) {
            c cVar2 = cVarArrA2[i11];
            cVar2.l(cVar2.b(), eVar);
            cVar2.c();
            i11++;
        }
        if (eVar.a()) {
            e();
        }
    }
}
