package l60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k60.e1;
import k60.i1;
import k60.n0;
import k60.n1;
import k60.o2;
import k60.s0;
import k60.t0;
import k60.t1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f46342a = new b0();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: IntersectionType.kt */
    private static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a START = new c("START", 0);
        public static final a ACCEPT_NULL = new C0662a("ACCEPT_NULL", 1);
        public static final a UNKNOWN = new d("UNKNOWN", 2);
        public static final a NOT_NULL = new b("NOT_NULL", 3);

        /* JADX INFO: renamed from: l60.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class C0662a extends a {
            C0662a(String str, int i11) {
                super(str, i11, null);
            }

            @Override // l60.b0.a
            public a b(o2 nextType) {
                kotlin.jvm.internal.s.i(nextType, "nextType");
                return c(nextType);
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class b extends a {
            b(String str, int i11) {
                super(str, i11, null);
            }

            @Override // l60.b0.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public b b(o2 nextType) {
                kotlin.jvm.internal.s.i(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class c extends a {
            c(String str, int i11) {
                super(str, i11, null);
            }

            @Override // l60.b0.a
            public a b(o2 nextType) {
                kotlin.jvm.internal.s.i(nextType, "nextType");
                return c(nextType);
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class d extends a {
            d(String str, int i11) {
                super(str, i11, null);
            }

            @Override // l60.b0.a
            public a b(o2 nextType) {
                kotlin.jvm.internal.s.i(nextType, "nextType");
                a aVarC = c(nextType);
                return aVarC == a.ACCEPT_NULL ? this : aVarC;
            }
        }

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        public /* synthetic */ a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i11);
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{START, ACCEPT_NULL, UNKNOWN, NOT_NULL};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public abstract a b(o2 o2Var);

        protected final a c(o2 o2Var) {
            kotlin.jvm.internal.s.i(o2Var, "<this>");
            return o2Var.N0() ? ACCEPT_NULL : ((o2Var instanceof k60.z) && (((k60.z) o2Var).Y0() instanceof n1)) ? NOT_NULL : o2Var instanceof n1 ? UNKNOWN : s.f46370a.a(o2Var) ? NOT_NULL : UNKNOWN;
        }

        private a(String str, int i11) {
        }
    }

    /* JADX INFO: compiled from: IntersectionType.kt */
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.p<t0, t0, Boolean> {
        b(Object obj) {
            super(2, obj, b0.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t0 p02, t0 p12) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p12, "p1");
            return Boolean.valueOf(((b0) this.receiver).g(p02, p12));
        }
    }

    /* JADX INFO: compiled from: IntersectionType.kt */
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.p<t0, t0, Boolean> {
        c(Object obj) {
            super(2, obj, q.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t0 p02, t0 p12) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p12, "p1");
            return Boolean.valueOf(((q) this.receiver).b(p02, p12));
        }
    }

    private b0() {
    }

    private final Collection<e1> c(Collection<? extends e1> collection, z30.p<? super e1, ? super e1, Boolean> pVar) {
        ArrayList arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.s.h(it, "iterator(...)");
        while (it.hasNext()) {
            e1 e1Var = (e1) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    e1 e1Var2 = (e1) it2.next();
                    if (e1Var2 != e1Var) {
                        kotlin.jvm.internal.s.f(e1Var2);
                        kotlin.jvm.internal.s.f(e1Var);
                        if (pVar.invoke(e1Var2, e1Var).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final e1 e(Set<? extends e1> set) {
        if (set.size() == 1) {
            return (e1) kotlin.collections.u.S0(set);
        }
        new a0(set);
        Set<? extends e1> set2 = set;
        Collection<e1> collectionC = c(set2, new b(this));
        collectionC.isEmpty();
        e1 e1VarB = y50.q.f90030f.b(collectionC);
        if (e1VarB != null) {
            return e1VarB;
        }
        Collection<e1> collectionC2 = c(collectionC, new c(p.f46364b.a()));
        collectionC2.isEmpty();
        return collectionC2.size() < 2 ? (e1) kotlin.collections.u.S0(collectionC2) : new s0(set2).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(Set set) {
        return "This collections cannot be empty! input types: " + kotlin.collections.u.C0(set, null, null, null, 0, null, null, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(t0 t0Var, t0 t0Var2) {
        q qVarA = p.f46364b.a();
        return qVarA.c(t0Var, t0Var2) && !qVarA.c(t0Var2, t0Var);
    }

    public final e1 d(List<? extends e1> types) {
        kotlin.jvm.internal.s.i(types, "types");
        types.size();
        ArrayList<e1> arrayList = new ArrayList();
        for (e1 e1Var : types) {
            if (e1Var.M0() instanceof s0) {
                Collection<t0> collectionM = e1Var.M0().m();
                kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
                Collection<t0> collection = collectionM;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(collection, 10));
                for (t0 t0Var : collection) {
                    kotlin.jvm.internal.s.f(t0Var);
                    e1 e1VarD = n0.d(t0Var);
                    if (e1Var.N0()) {
                        e1VarD = e1VarD.Q0(true);
                    }
                    arrayList2.add(e1VarD);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(e1Var);
            }
        }
        a aVarB = a.START;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            aVarB = aVarB.b((o2) it.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (e1 e1VarI : arrayList) {
            if (aVarB == a.NOT_NULL) {
                if (e1VarI instanceof i) {
                    e1VarI = i1.k((i) e1VarI);
                }
                e1VarI = i1.i(e1VarI, false, 1, null);
            }
            linkedHashSet.add(e1VarI);
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(types, 10));
        Iterator<T> it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((e1) it2.next()).L0());
        }
        Iterator it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it3.next();
        while (it3.hasNext()) {
            next = ((t1) next).m((t1) it3.next());
        }
        return e(linkedHashSet).S0((t1) next);
    }
}
