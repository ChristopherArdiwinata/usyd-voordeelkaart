package l60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import k60.d2;
import k60.e1;
import k60.k0;
import k60.l2;
import k60.n2;
import k60.o2;
import k60.p2;
import k60.s0;
import k60.t0;
import k60.w0;
import k60.x1;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: KotlinTypePreparator.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f extends k60.r {

    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f46345a = new a();

        private a() {
        }
    }

    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<o60.i, o2> {
        b(Object obj) {
            super(1, obj, f.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final o2 invoke(o60.i p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return ((f) this.receiver).a(p02);
        }
    }

    private final e1 c(e1 e1Var) {
        t0 type;
        x1 x1VarM0 = e1Var.M0();
        s0 s0VarT = null;
        o2VarP0 = null;
        o2 o2VarP0 = null;
        if (x1VarM0 instanceof x50.c) {
            x50.c cVar = (x50.c) x1VarM0;
            d2 d2VarS = cVar.s();
            if (d2VarS.b() != p2.IN_VARIANCE) {
                d2VarS = null;
            }
            if (d2VarS != null && (type = d2VarS.getType()) != null) {
                o2VarP0 = type.P0();
            }
            o2 o2Var = o2VarP0;
            if (cVar.c() == null) {
                d2 d2VarS2 = cVar.s();
                Collection<t0> collectionM = cVar.m();
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collectionM, 10));
                Iterator<T> it = collectionM.iterator();
                while (it.hasNext()) {
                    arrayList.add(((t0) it.next()).P0());
                }
                cVar.e(new n(d2VarS2, arrayList, null, 4, null));
            }
            o60.b bVar = o60.b.FOR_SUBTYPING;
            n nVarC = cVar.c();
            kotlin.jvm.internal.s.f(nVarC);
            return new i(bVar, nVarC, o2Var, e1Var.L0(), e1Var.N0(), false, 32, null);
        }
        boolean z11 = false;
        if (x1VarM0 instanceof y50.s) {
            Collection<t0> collectionM2 = ((y50.s) x1VarM0).m();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(collectionM2, 10));
            Iterator<T> it2 = collectionM2.iterator();
            while (it2.hasNext()) {
                t0 t0VarP = l2.p((t0) it2.next(), e1Var.N0());
                kotlin.jvm.internal.s.h(t0VarP, "makeNullableAsSpecified(...)");
                arrayList2.add(t0VarP);
            }
            return w0.m(e1Var.L0(), new s0(arrayList2), kotlin.collections.u.n(), false, e1Var.m());
        }
        if (!(x1VarM0 instanceof s0) || !e1Var.N0()) {
            return e1Var;
        }
        s0 s0Var = (s0) x1VarM0;
        Collection<t0> collectionM3 = s0Var.m();
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(collectionM3, 10));
        Iterator<T> it3 = collectionM3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(p60.d.B((t0) it3.next()));
            z11 = true;
        }
        if (z11) {
            t0 t0VarL = s0Var.l();
            s0VarT = new s0(arrayList3).t(t0VarL != null ? p60.d.B(t0VarL) : null);
        }
        if (s0VarT != null) {
            s0Var = s0VarT;
        }
        return s0Var.j();
    }

    @Override // k60.r
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o2 a(o60.i type) {
        o2 o2VarE;
        kotlin.jvm.internal.s.i(type, "type");
        if (!(type instanceof t0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        o2 o2VarP0 = ((t0) type).P0();
        if (o2VarP0 instanceof e1) {
            o2VarE = c((e1) o2VarP0);
        } else {
            if (!(o2VarP0 instanceof k0)) {
                throw new NoWhenBranchMatchedException();
            }
            k0 k0Var = (k0) o2VarP0;
            e1 e1VarC = c(k0Var.U0());
            e1 e1VarC2 = c(k0Var.V0());
            o2VarE = (e1VarC == k0Var.U0() && e1VarC2 == k0Var.V0()) ? o2VarP0 : w0.e(e1VarC, e1VarC2);
        }
        return n2.c(o2VarE, o2VarP0, new b(this));
    }
}
