package k20;

import g20.i;
import g20.l;
import g20.n;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import o20.q;
import o20.s;

/* JADX INFO: compiled from: PDResources.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f43026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f43027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<i, SoftReference<q>> f43028c;

    public f() {
        this.f43028c = new HashMap();
        this.f43026a = new g20.d();
        this.f43027b = null;
    }

    private g20.b a(i iVar, i iVar2) {
        g20.d dVarC1 = this.f43026a.c1(iVar);
        if (dVarC1 == null) {
            return null;
        }
        return dVarC1.U1(iVar2);
    }

    private l e(i iVar, i iVar2) {
        g20.d dVarC1 = this.f43026a.c1(iVar);
        if (dVarC1 == null) {
            return null;
        }
        g20.b bVarF2 = dVarC1.f2(iVar2);
        if (bVarF2 instanceof l) {
            return (l) bVarF2;
        }
        return null;
    }

    private boolean i(q20.d dVar) {
        if (!(dVar instanceof u20.a)) {
            return true;
        }
        g20.b bVarU1 = dVar.d0().U1(i.f31081s3);
        if (!(bVarU1 instanceof i)) {
            return true;
        }
        i iVar = (i) bVarU1;
        if (iVar.equals(i.Z3) && h(i.P3)) {
            return false;
        }
        if (iVar.equals(i.f30905c4) && h(i.S3)) {
            return false;
        }
        return ((iVar.equals(i.f30885a4) && h(i.R3)) || h(iVar)) ? false : true;
    }

    @Override // l20.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f43026a;
    }

    public w20.a c(i iVar) {
        w20.a aVarC;
        i iVar2 = i.X4;
        l lVarE = e(iVar2, iVar);
        h hVar = this.f43027b;
        if (hVar != null && lVarE != null && (aVarC = hVar.c(lVarE)) != null) {
            return aVarC;
        }
        g20.b bVarA = a(iVar2, iVar);
        w20.a aVar = bVarA instanceof g20.d ? new w20.a((g20.d) bVarA) : null;
        h hVar2 = this.f43027b;
        if (hVar2 != null && lVarE != null) {
            hVar2.e(lVarE, aVar);
        }
        return aVar;
    }

    public q d(i iVar) throws IOException {
        SoftReference<q> softReference;
        q qVar;
        i iVar2 = i.f31072r5;
        l lVarE = e(iVar2, iVar);
        h hVar = this.f43027b;
        if (hVar != null && lVarE != null) {
            q qVarD = hVar.d(lVarE);
            if (qVarD != null) {
                return qVarD;
            }
        } else if (lVarE == null && (softReference = this.f43028c.get(iVar)) != null && (qVar = softReference.get()) != null) {
            return qVar;
        }
        g20.b bVarA = a(iVar2, iVar);
        q qVarC = bVarA instanceof g20.d ? s.c((g20.d) bVarA, this.f43027b) : null;
        h hVar2 = this.f43027b;
        if (hVar2 != null && lVarE != null) {
            hVar2.f(lVarE, qVarC);
            return qVarC;
        }
        if (lVarE == null) {
            this.f43028c.put(iVar, new SoftReference<>(qVarC));
        }
        return qVarC;
    }

    public h f() {
        return this.f43027b;
    }

    public q20.d g(i iVar) throws IOException {
        q20.d dVarA;
        i iVar2 = i.f31141xb;
        l lVarE = e(iVar2, iVar);
        h hVar = this.f43027b;
        if (hVar != null && lVarE != null && (dVarA = hVar.a(lVarE)) != null) {
            return dVarA;
        }
        g20.b bVarA = a(iVar2, iVar);
        q20.d dVarE = bVarA == null ? null : bVarA instanceof l ? q20.d.e(((l) bVarA).W0(), this) : q20.d.e(bVarA, this);
        if (this.f43027b != null && lVarE != null && i(dVarE)) {
            this.f43027b.b(lVarE, dVarE);
        }
        return dVarE;
    }

    public boolean h(i iVar) {
        return a(i.f31081s3, iVar) != null;
    }

    public boolean j(i iVar) {
        g20.b bVarA = a(i.f31141xb, iVar);
        if (bVarA == null) {
            return false;
        }
        if (bVarA instanceof l) {
            bVarA = ((l) bVarA).W0();
        }
        if (bVarA instanceof n) {
            return i.f30952g6.equals(((n) bVarA).d1(i.f30978ia));
        }
        return false;
    }

    public f(g20.d dVar) {
        this.f43028c = new HashMap();
        if (dVar != null) {
            this.f43026a = dVar;
            this.f43027b = null;
            return;
        }
        throw new IllegalArgumentException("resourceDictionary is null");
    }

    public f(g20.d dVar, h hVar) {
        this.f43028c = new HashMap();
        if (dVar != null) {
            this.f43026a = dVar;
            this.f43027b = hVar;
            return;
        }
        throw new IllegalArgumentException("resourceDictionary is null");
    }
}
