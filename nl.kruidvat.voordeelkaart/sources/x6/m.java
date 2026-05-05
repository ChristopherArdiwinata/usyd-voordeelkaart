package x6;

import java.util.ArrayList;

/* JADX INFO: compiled from: RunGroup.java */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f86076h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f86079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f86080d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f86082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f86083g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86077a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f86078b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<p> f86081e = new ArrayList<>();

    m(p pVar, int i11) {
        this.f86079c = null;
        this.f86080d = null;
        int i12 = f86076h;
        this.f86082f = i12;
        f86076h = i12 + 1;
        this.f86079c = pVar;
        this.f86080d = pVar;
        this.f86083g = i11;
    }

    private long c(f fVar, long j11) {
        p pVar = fVar.f86061d;
        if (pVar instanceof k) {
            return j11;
        }
        int size = fVar.f86068k.size();
        long jMin = j11;
        for (int i11 = 0; i11 < size; i11++) {
            d dVar = fVar.f86068k.get(i11);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f86061d != pVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f86063f) + j11));
                }
            }
        }
        if (fVar != pVar.f86109i) {
            return jMin;
        }
        long j12 = j11 - pVar.j();
        return Math.min(Math.min(jMin, c(pVar.f86108h, j12)), j12 - ((long) pVar.f86108h.f86063f));
    }

    private long d(f fVar, long j11) {
        p pVar = fVar.f86061d;
        if (pVar instanceof k) {
            return j11;
        }
        int size = fVar.f86068k.size();
        long jMax = j11;
        for (int i11 = 0; i11 < size; i11++) {
            d dVar = fVar.f86068k.get(i11);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f86061d != pVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f86063f) + j11));
                }
            }
        }
        if (fVar != pVar.f86108h) {
            return jMax;
        }
        long j12 = j11 + pVar.j();
        return Math.max(Math.max(jMax, d(pVar.f86109i, j12)), j12 - ((long) pVar.f86109i.f86063f));
    }

    public void a(p pVar) {
        this.f86081e.add(pVar);
        this.f86080d = pVar;
    }

    public long b(w6.f fVar, int i11) {
        long j11;
        int i12;
        p pVar = this.f86079c;
        if (pVar instanceof c) {
            if (((c) pVar).f86106f != i11) {
                return 0L;
            }
        } else if (i11 == 0) {
            if (!(pVar instanceof l)) {
                return 0L;
            }
        } else if (!(pVar instanceof n)) {
            return 0L;
        }
        f fVar2 = (i11 == 0 ? fVar.f83083e : fVar.f83085f).f86108h;
        f fVar3 = (i11 == 0 ? fVar.f83083e : fVar.f83085f).f86109i;
        boolean zContains = pVar.f86108h.f86069l.contains(fVar2);
        boolean zContains2 = this.f86079c.f86109i.f86069l.contains(fVar3);
        long j12 = this.f86079c.j();
        if (zContains && zContains2) {
            long jD = d(this.f86079c.f86108h, 0L);
            long jC = c(this.f86079c.f86109i, 0L);
            long j13 = jD - j12;
            p pVar2 = this.f86079c;
            int i13 = pVar2.f86109i.f86063f;
            if (j13 >= (-i13)) {
                j13 += (long) i13;
            }
            int i14 = pVar2.f86108h.f86063f;
            long j14 = ((-jC) - j12) - ((long) i14);
            if (j14 >= i14) {
                j14 -= (long) i14;
            }
            float fS = pVar2.f86102b.s(i11);
            float f11 = fS > 0.0f ? (long) ((j14 / fS) + (j13 / (1.0f - fS))) : 0L;
            long j15 = ((long) ((f11 * fS) + 0.5f)) + j12 + ((long) ((f11 * (1.0f - fS)) + 0.5f));
            p pVar3 = this.f86079c;
            j11 = ((long) pVar3.f86108h.f86063f) + j15;
            i12 = pVar3.f86109i.f86063f;
        } else {
            if (zContains) {
                return Math.max(d(this.f86079c.f86108h, r12.f86063f), ((long) this.f86079c.f86108h.f86063f) + j12);
            }
            if (zContains2) {
                return Math.max(-c(this.f86079c.f86109i, r12.f86063f), ((long) (-this.f86079c.f86109i.f86063f)) + j12);
            }
            p pVar4 = this.f86079c;
            j11 = ((long) pVar4.f86108h.f86063f) + pVar4.j();
            i12 = this.f86079c.f86109i.f86063f;
        }
        return j11 - ((long) i12);
    }
}
