package k60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends r60.e<r1<?>, r1<?>> implements Iterable<r1<?>>, a40.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f43260b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t1 f43261c = new t1((List<? extends r1<?>>) kotlin.collections.u.n());

    /* JADX INFO: compiled from: TypeAttributes.kt */
    public static final class a extends r60.z<r1<?>, r1<?>> {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // r60.z
        public int c(ConcurrentHashMap<String, Integer> concurrentHashMap, String key, z30.l<? super String, Integer> compute) {
            int iIntValue;
            kotlin.jvm.internal.s.i(concurrentHashMap, "<this>");
            kotlin.jvm.internal.s.i(key, "key");
            kotlin.jvm.internal.s.i(compute, "compute");
            Integer num = concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = concurrentHashMap.get(key);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Integer numInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(numInvoke.intValue()));
                        iIntValue = numInvoke.intValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iIntValue;
        }

        public final t1 j(List<? extends r1<?>> attributes) {
            kotlin.jvm.internal.s.i(attributes, "attributes");
            return attributes.isEmpty() ? k() : new t1(attributes, null);
        }

        public final t1 k() {
            return t1.f43261c;
        }

        private a() {
        }
    }

    public /* synthetic */ t1(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends r1<?>>) list);
    }

    @Override // r60.a
    protected r60.z<r1<?>, r1<?>> c() {
        return f43260b;
    }

    public final t1 j(t1 other) {
        kotlin.jvm.internal.s.i(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f43260b.h().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            r1<?> r1Var = b().get(iIntValue);
            r1<?> r1Var2 = other.b().get(iIntValue);
            u60.a.a(arrayList, r1Var == null ? r1Var2 != null ? r1Var2.a(r1Var) : null : r1Var.a(r1Var2));
        }
        return f43260b.j(arrayList);
    }

    public final boolean l(r1<?> attribute) {
        kotlin.jvm.internal.s.i(attribute, "attribute");
        return b().get(f43260b.e(attribute.b())) != null;
    }

    public final t1 m(t1 other) {
        kotlin.jvm.internal.s.i(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f43260b.h().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            r1<?> r1Var = b().get(iIntValue);
            r1<?> r1Var2 = other.b().get(iIntValue);
            u60.a.a(arrayList, r1Var == null ? r1Var2 != null ? r1Var2.c(r1Var) : null : r1Var.c(r1Var2));
        }
        return f43260b.j(arrayList);
    }

    public final t1 n(r1<?> attribute) {
        kotlin.jvm.internal.s.i(attribute, "attribute");
        if (l(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new t1(attribute);
        }
        return f43260b.j(kotlin.collections.u.Q0(kotlin.collections.u.k1(this), attribute));
    }

    public final t1 o(r1<?> attribute) {
        kotlin.jvm.internal.s.i(attribute, "attribute");
        if (!isEmpty()) {
            r60.c<r1<?>> cVarB = b();
            ArrayList arrayList = new ArrayList();
            for (r1<?> r1Var : cVarB) {
                if (!kotlin.jvm.internal.s.e(r1Var, attribute)) {
                    arrayList.add(r1Var);
                }
            }
            if (arrayList.size() != b().b()) {
                return f43260b.j(arrayList);
            }
        }
        return this;
    }

    private t1(List<? extends r1<?>> list) {
        for (r1<?> r1Var : list) {
            d(r1Var.b(), r1Var);
        }
    }

    private t1(r1<?> r1Var) {
        this((List<? extends r1<?>>) kotlin.collections.u.e(r1Var));
    }
}
