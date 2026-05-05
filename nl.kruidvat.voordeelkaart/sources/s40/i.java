package s40;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import k60.i2;
import p40.b;
import p40.b1;
import p40.g1;
import p40.l1;
import p40.s1;

/* JADX INFO: compiled from: ClassConstructorDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class i extends s implements p40.d {
    protected final boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected i(p40.e eVar, p40.l lVar, q40.h hVar, boolean z11, b.a aVar, g1 g1Var) {
        super(eVar, lVar, hVar, t50.h.f71118j, aVar, g1Var);
        if (eVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (aVar == null) {
            e0(2);
        }
        if (g1Var == null) {
            e0(3);
        }
        this.Q = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void e0(int r8) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s40.i.e0(int):void");
    }

    private List<b1> j1() {
        p40.e eVarB = b();
        if (eVarB.W().isEmpty()) {
            List<b1> list = Collections.EMPTY_LIST;
            if (list == null) {
                e0(16);
            }
            return list;
        }
        List<b1> listW = eVarB.W();
        if (listW == null) {
            e0(15);
        }
        return listW;
    }

    public static i m1(p40.e eVar, q40.h hVar, boolean z11, g1 g1Var) {
        if (eVar == null) {
            e0(4);
        }
        if (hVar == null) {
            e0(5);
        }
        if (g1Var == null) {
            e0(6);
        }
        return new i(eVar, null, hVar, z11, b.a.DECLARATION, g1Var);
    }

    @Override // s40.s, p40.b
    public void C0(Collection<? extends p40.b> collection) {
        if (collection == null) {
            e0(22);
        }
    }

    @Override // p40.l
    public boolean Z() {
        return this.Q;
    }

    @Override // p40.l
    public p40.e a0() {
        p40.e eVarB = b();
        if (eVarB == null) {
            e0(18);
        }
        return eVarB;
    }

    @Override // s40.s, p40.z, p40.b, p40.a
    public Collection<? extends p40.z> d() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            e0(21);
        }
        return set;
    }

    public b1 k1() {
        p40.e eVarB = b();
        if (!eVarB.w()) {
            return null;
        }
        p40.m mVarB = eVarB.b();
        if (mVarB instanceof p40.e) {
            return ((p40.e) mVarB).I0();
        }
        return null;
    }

    @Override // s40.s, p40.b
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public p40.d Q(p40.m mVar, p40.e0 e0Var, p40.u uVar, b.a aVar, boolean z11) {
        p40.d dVar = (p40.d) super.Q(mVar, e0Var, uVar, aVar, z11);
        if (dVar == null) {
            e0(27);
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s40.s
    public i n1(p40.m mVar, p40.z zVar, b.a aVar, t50.f fVar, q40.h hVar, g1 g1Var) {
        if (mVar == null) {
            e0(23);
        }
        if (aVar == null) {
            e0(24);
        }
        if (hVar == null) {
            e0(25);
        }
        if (g1Var == null) {
            e0(26);
        }
        b.a aVar2 = b.a.DECLARATION;
        if (aVar == aVar2 || aVar == b.a.SYNTHESIZED) {
            return new i((p40.e) mVar, this, hVar, this.Q, aVar2, g1Var);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + mVar + "\nkind: " + aVar);
    }

    @Override // s40.n, p40.m
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public p40.e b() {
        p40.e eVar = (p40.e) super.b();
        if (eVar == null) {
            e0(17);
        }
        return eVar;
    }

    public i p1(List<s1> list, p40.u uVar) {
        if (list == null) {
            e0(13);
        }
        if (uVar == null) {
            e0(14);
        }
        q1(list, uVar, b().p());
        return this;
    }

    public i q1(List<s1> list, p40.u uVar, List<l1> list2) {
        if (list == null) {
            e0(10);
        }
        if (uVar == null) {
            e0(11);
        }
        if (list2 == null) {
            e0(12);
        }
        super.Q0(null, k1(), j1(), list2, list, null, p40.e0.FINAL, uVar);
        return this;
    }

    @Override // s40.s, p40.m
    public <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return oVar.k(this, d11);
    }

    @Override // s40.s, p40.z, p40.i1
    public p40.d c(i2 i2Var) {
        if (i2Var == null) {
            e0(20);
        }
        return (p40.d) super.c(i2Var);
    }

    @Override // s40.s, s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: a */
    public p40.d J0() {
        p40.d dVar = (p40.d) super.J0();
        if (dVar == null) {
            e0(19);
        }
        return dVar;
    }
}
