package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import f2.a0;
import f2.l1;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: classes3.dex */
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final l1<RecyclerView.g0, a> f8435a = new l1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a0<RecyclerView.g0> f8436b = new a0<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static n7.d<a> f8437d = new n7.e(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.n.c f8439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.n.c f8440c;

        private a() {
        }

        static void a() {
            while (f8437d.b() != null) {
            }
        }

        static a b() {
            a aVarB = f8437d.b();
            return aVarB == null ? new a() : aVarB;
        }

        static void c(a aVar) {
            aVar.f8438a = 0;
            aVar.f8439b = null;
            aVar.f8440c = null;
            f8437d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: ViewInfoStore.java */
    interface b {
        void a(RecyclerView.g0 g0Var, RecyclerView.n.c cVar, RecyclerView.n.c cVar2);

        void b(RecyclerView.g0 g0Var);

        void c(RecyclerView.g0 g0Var, @NonNull RecyclerView.n.c cVar, RecyclerView.n.c cVar2);

        void d(RecyclerView.g0 g0Var, @NonNull RecyclerView.n.c cVar, @NonNull RecyclerView.n.c cVar2);
    }

    x() {
    }

    private RecyclerView.n.c l(RecyclerView.g0 g0Var, int i11) {
        a aVarL;
        RecyclerView.n.c cVar;
        int iE = this.f8435a.e(g0Var);
        if (iE >= 0 && (aVarL = this.f8435a.l(iE)) != null) {
            int i12 = aVarL.f8438a;
            if ((i12 & i11) != 0) {
                int i13 = (~i11) & i12;
                aVarL.f8438a = i13;
                if (i11 == 4) {
                    cVar = aVarL.f8439b;
                } else {
                    if (i11 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarL.f8440c;
                }
                if ((i13 & 12) == 0) {
                    this.f8435a.j(iE);
                    a.c(aVarL);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.g0 g0Var, RecyclerView.n.c cVar) {
        a aVarB = this.f8435a.get(g0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f8435a.put(g0Var, aVarB);
        }
        aVarB.f8438a |= 2;
        aVarB.f8439b = cVar;
    }

    void b(RecyclerView.g0 g0Var) {
        a aVarB = this.f8435a.get(g0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f8435a.put(g0Var, aVarB);
        }
        aVarB.f8438a |= 1;
    }

    void c(long j11, RecyclerView.g0 g0Var) {
        this.f8436b.k(j11, g0Var);
    }

    void d(RecyclerView.g0 g0Var, RecyclerView.n.c cVar) {
        a aVarB = this.f8435a.get(g0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f8435a.put(g0Var, aVarB);
        }
        aVarB.f8440c = cVar;
        aVarB.f8438a |= 8;
    }

    void e(RecyclerView.g0 g0Var, RecyclerView.n.c cVar) {
        a aVarB = this.f8435a.get(g0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f8435a.put(g0Var, aVarB);
        }
        aVarB.f8439b = cVar;
        aVarB.f8438a |= 4;
    }

    void f() {
        this.f8435a.clear();
        this.f8436b.a();
    }

    RecyclerView.g0 g(long j11) {
        return this.f8436b.d(j11);
    }

    boolean h(RecyclerView.g0 g0Var) {
        a aVar = this.f8435a.get(g0Var);
        return (aVar == null || (aVar.f8438a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.g0 g0Var) {
        a aVar = this.f8435a.get(g0Var);
        return (aVar == null || (aVar.f8438a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.g0 g0Var) {
        p(g0Var);
    }

    RecyclerView.n.c m(RecyclerView.g0 g0Var) {
        return l(g0Var, 8);
    }

    RecyclerView.n.c n(RecyclerView.g0 g0Var) {
        return l(g0Var, 4);
    }

    void o(b bVar) {
        for (int size = this.f8435a.getSize() - 1; size >= 0; size--) {
            RecyclerView.g0 g0VarG = this.f8435a.g(size);
            a aVarJ = this.f8435a.j(size);
            int i11 = aVarJ.f8438a;
            if ((i11 & 3) == 3) {
                bVar.b(g0VarG);
            } else if ((i11 & 1) != 0) {
                RecyclerView.n.c cVar = aVarJ.f8439b;
                if (cVar == null) {
                    bVar.b(g0VarG);
                } else {
                    bVar.c(g0VarG, cVar, aVarJ.f8440c);
                }
            } else if ((i11 & 14) == 14) {
                bVar.a(g0VarG, aVarJ.f8439b, aVarJ.f8440c);
            } else if ((i11 & 12) == 12) {
                bVar.d(g0VarG, aVarJ.f8439b, aVarJ.f8440c);
            } else if ((i11 & 4) != 0) {
                bVar.c(g0VarG, aVarJ.f8439b, null);
            } else if ((i11 & 8) != 0) {
                bVar.a(g0VarG, aVarJ.f8439b, aVarJ.f8440c);
            }
            a.c(aVarJ);
        }
    }

    void p(RecyclerView.g0 g0Var) {
        a aVar = this.f8435a.get(g0Var);
        if (aVar == null) {
            return;
        }
        aVar.f8438a &= -2;
    }

    void q(RecyclerView.g0 g0Var) {
        int iN = this.f8436b.n() - 1;
        while (true) {
            if (iN < 0) {
                break;
            }
            if (g0Var == this.f8436b.o(iN)) {
                this.f8436b.m(iN);
                break;
            }
            iN--;
        }
        a aVarRemove = this.f8435a.remove(g0Var);
        if (aVarRemove != null) {
            a.c(aVarRemove);
        }
    }
}
