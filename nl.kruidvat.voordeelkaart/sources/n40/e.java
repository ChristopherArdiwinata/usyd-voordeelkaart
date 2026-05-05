package n40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k60.e1;
import k60.i2;
import k60.p2;
import k60.t0;
import kotlin.collections.IndexedValue;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import m40.i;
import p40.b;
import p40.b1;
import p40.e0;
import p40.g1;
import p40.l1;
import p40.m;
import p40.s1;
import p40.t;
import p40.z;
import q40.h;
import s40.o0;
import s40.s;
import s40.u0;

/* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends o0 {
    public static final a Q = new a(null);

    /* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final s1 b(e eVar, int i11, l1 l1Var) {
            String lowerCase;
            String strB = l1Var.getName().b();
            s.h(strB, "asString(...)");
            if (s.e(strB, "T")) {
                lowerCase = "instance";
            } else if (s.e(strB, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strB.toLowerCase(Locale.ROOT);
                s.h(lowerCase, "toLowerCase(...)");
            }
            h hVarB = h.f62446x0.b();
            t50.f fVarI = t50.f.i(lowerCase);
            s.h(fVarI, "identifier(...)");
            e1 e1VarO = l1Var.o();
            s.h(e1VarO, "getDefaultType(...)");
            g1 NO_SOURCE = g1.f60915a;
            s.h(NO_SOURCE, "NO_SOURCE");
            return new u0(eVar, null, i11, hVarB, fVarI, e1VarO, false, false, false, null, NO_SOURCE);
        }

        public final e a(b functionClass, boolean z11) {
            s.i(functionClass, "functionClass");
            List<l1> listP = functionClass.p();
            e eVar = new e(functionClass, null, b.a.DECLARATION, z11, null);
            b1 b1VarI0 = functionClass.I0();
            List<b1> listN = u.n();
            List<? extends l1> listN2 = u.n();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listP) {
                if (((l1) obj).k() != p2.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<IndexedValue> iterableS1 = u.s1(arrayList);
            ArrayList arrayList2 = new ArrayList(u.y(iterableS1, 10));
            for (IndexedValue indexedValue : iterableS1) {
                arrayList2.add(e.Q.b(eVar, indexedValue.c(), (l1) indexedValue.d()));
            }
            eVar.Q0(null, b1VarI0, listN, listN2, arrayList2, ((l1) u.E0(listP)).o(), e0.ABSTRACT, t.f60943e);
            eVar.Y0(true);
            return eVar;
        }

        private a() {
        }
    }

    public /* synthetic */ e(m mVar, e eVar, b.a aVar, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, eVar, aVar, z11);
    }

    private final z o1(List<t50.f> list) {
        t50.f fVar;
        int size = i().size() - list.size();
        boolean z11 = true;
        if (size == 0) {
            List<s1> listI = i();
            s.h(listI, "getValueParameters(...)");
            List<l30.s> listU1 = u.u1(list, listI);
            if (listU1 != null && listU1.isEmpty()) {
                return this;
            }
            for (l30.s sVar : listU1) {
                if (!s.e((t50.f) sVar.a(), ((s1) sVar.b()).getName())) {
                }
            }
            return this;
        }
        List<s1> listI2 = i();
        s.h(listI2, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(u.y(listI2, 10));
        for (s1 s1Var : listI2) {
            t50.f name = s1Var.getName();
            s.h(name, "getName(...)");
            int index = s1Var.getIndex();
            int i11 = index - size;
            if (i11 >= 0 && (fVar = list.get(i11)) != null) {
                name = fVar;
            }
            arrayList.add(s1Var.L(this, name, index));
        }
        s.c cVarR0 = R0(i2.f43202b);
        if (list.isEmpty()) {
            z11 = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((t50.f) it.next()) == null) {
                    break;
                }
            }
            z11 = false;
        }
        s.c cVarJ = cVarR0.G(z11).b(arrayList).j(J0());
        kotlin.jvm.internal.s.h(cVarJ, "setOriginal(...)");
        z zVarL0 = super.L0(cVarJ);
        kotlin.jvm.internal.s.f(zVarL0);
        return zVarL0;
    }

    @Override // s40.o0, s40.s
    /* JADX INFO: renamed from: K0 */
    protected s40.s n1(m newOwner, z zVar, b.a kind, t50.f fVar, h annotations, g1 source) {
        kotlin.jvm.internal.s.i(newOwner, "newOwner");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(source, "source");
        return new e(newOwner, (e) zVar, kind, isSuspend());
    }

    @Override // s40.s
    protected z L0(s.c configuration) {
        kotlin.jvm.internal.s.i(configuration, "configuration");
        e eVar = (e) super.L0(configuration);
        if (eVar == null) {
            return null;
        }
        List<s1> listI = eVar.i();
        kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
        if (listI != null && listI.isEmpty()) {
            return eVar;
        }
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            t0 type = ((s1) it.next()).getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            if (i.d(type) != null) {
                List<s1> listI2 = eVar.i();
                kotlin.jvm.internal.s.h(listI2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(u.y(listI2, 10));
                Iterator<T> it2 = listI2.iterator();
                while (it2.hasNext()) {
                    t0 type2 = ((s1) it2.next()).getType();
                    kotlin.jvm.internal.s.h(type2, "getType(...)");
                    arrayList.add(i.d(type2));
                }
                return eVar.o1(arrayList);
            }
        }
        return eVar;
    }

    @Override // s40.s, p40.d0
    public boolean X() {
        return false;
    }

    @Override // s40.s, p40.z
    public boolean h() {
        return false;
    }

    @Override // s40.s, p40.z
    public boolean y() {
        return false;
    }

    private e(m mVar, e eVar, b.a aVar, boolean z11) {
        super(mVar, eVar, h.f62446x0.b(), r60.t.f64783i, aVar, g1.f60915a);
        e1(true);
        g1(z11);
        X0(false);
    }
}
