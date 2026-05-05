package com.google.firebase.firestore.local;

import com.google.firebase.firestore.local.l;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import pv.p;
import vv.e;

/* JADX INFO: compiled from: IndexBackfiller.java */
/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f19215f = TimeUnit.SECONDS.toMillis(15);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f19216g = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y0 f19218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ct.u<m> f19219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ct.u<o> f19220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19221e;

    /* JADX INFO: compiled from: IndexBackfiller.java */
    public class a implements s3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e.b f19222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final vv.e f19223b;

        public a(vv.e eVar) {
            this.f19223b = eVar;
        }

        public static /* synthetic */ void a(a aVar) {
            vv.r.a("IndexBackfiller", "Documents written: %s", Integer.valueOf(l.this.d()));
            aVar.b(l.f19216g);
        }

        private void b(long j11) {
            this.f19222a = this.f19223b.h(e.d.INDEX_BACKFILL, j11, new Runnable() { // from class: com.google.firebase.firestore.local.k
                @Override // java.lang.Runnable
                public final void run() {
                    l.a.a(this.f19206a);
                }
            });
        }

        @Override // com.google.firebase.firestore.local.s3
        public void start() {
            b(l.f19215f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(y0 y0Var, vv.e eVar, final a0 a0Var) {
        this(y0Var, eVar, new ct.u() { // from class: com.google.firebase.firestore.local.h
            @Override // ct.u
            public final Object get() {
                return a0Var.o();
            }
        }, new ct.u() { // from class: com.google.firebase.firestore.local.i
            @Override // ct.u
            public final Object get() {
                return a0Var.s();
            }
        });
        Objects.requireNonNull(a0Var);
    }

    private p.a e(p.a aVar, n nVar) {
        Iterator<Map.Entry<pv.k, pv.h>> it = nVar.c().iterator();
        p.a aVar2 = aVar;
        while (it.hasNext()) {
            p.a aVarD = p.a.d(it.next().getValue());
            if (aVarD.compareTo(aVar2) > 0) {
                aVar2 = aVarD;
            }
        }
        return p.a.c(aVar2.j(), aVar2.h(), Math.max(nVar.b(), aVar.i()));
    }

    private int g(String str, int i11) {
        m mVar = this.f19219c.get();
        o oVar = this.f19220d.get();
        p.a aVarB = mVar.b(str);
        n nVarE = oVar.e(str, aVarB, i11);
        mVar.c(nVarE.c());
        p.a aVarE = e(aVarB, nVarE);
        vv.r.a("IndexBackfiller", "Updating offset: %s", aVarE);
        mVar.e(str, aVarE);
        return nVarE.c().size();
    }

    private int h() {
        m mVar = this.f19219c.get();
        HashSet hashSet = new HashSet();
        int iG = this.f19221e;
        while (iG > 0) {
            String strA = mVar.a();
            if (strA == null || hashSet.contains(strA)) {
                break;
            }
            vv.r.a("IndexBackfiller", "Processing collection: %s", strA);
            iG -= g(strA, iG);
            hashSet.add(strA);
        }
        return this.f19221e - iG;
    }

    public int d() {
        return ((Integer) this.f19218b.k("Backfill Indexes", new vv.t() { // from class: com.google.firebase.firestore.local.j
            @Override // vv.t
            public final Object get() {
                return Integer.valueOf(this.f19198a.h());
            }
        })).intValue();
    }

    public a f() {
        return this.f19217a;
    }

    public l(y0 y0Var, vv.e eVar, ct.u<m> uVar, ct.u<o> uVar2) {
        this.f19221e = 50;
        this.f19218b = y0Var;
        this.f19217a = new a(eVar);
        this.f19219c = uVar;
        this.f19220d = uVar2;
    }
}
