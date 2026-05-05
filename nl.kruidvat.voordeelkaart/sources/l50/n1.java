package l50;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.IndexedValue;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, g1> f46249a = new LinkedHashMap();

    /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n1 f46251b;

        /* JADX INFO: renamed from: l50.n1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
        public final class C0660a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f46252a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f46253b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final List<l30.s<String, r1>> f46254c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private l30.s<String, r1> f46255d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ a f46256e;

            public C0660a(a aVar, String functionName, String str) {
                kotlin.jvm.internal.s.i(functionName, "functionName");
                this.f46256e = aVar;
                this.f46252a = functionName;
                this.f46253b = str;
                this.f46254c = new ArrayList();
                this.f46255d = l30.z.a("V", null);
            }

            public final l30.s<String, g1> a() {
                m50.f0 f0Var = m50.f0.f49353a;
                String strC = this.f46256e.c();
                String str = this.f46252a;
                List<l30.s<String, r1>> list = this.f46254c;
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((l30.s) it.next()).c());
                }
                String strM = f0Var.m(strC, f0Var.k(str, arrayList, this.f46255d.c()));
                r1 r1VarD = this.f46255d.d();
                List<l30.s<String, r1>> list2 = this.f46254c;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((r1) ((l30.s) it2.next()).d());
                }
                return l30.z.a(strM, new g1(r1VarD, arrayList2, this.f46253b));
            }

            public final void b(String type, i... qualifiers) {
                r1 r1Var;
                kotlin.jvm.internal.s.i(type, "type");
                kotlin.jvm.internal.s.i(qualifiers, "qualifiers");
                List<l30.s<String, r1>> list = this.f46254c;
                if (qualifiers.length == 0) {
                    r1Var = null;
                } else {
                    Iterable<IndexedValue> iterableV1 = kotlin.collections.n.v1(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(iterableV1, 10)), 16));
                    for (IndexedValue indexedValue : iterableV1) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.c()), (i) indexedValue.d());
                    }
                    r1Var = new r1(linkedHashMap);
                }
                list.add(l30.z.a(type, r1Var));
            }

            public final void c(b60.e type) {
                kotlin.jvm.internal.s.i(type, "type");
                String strD = type.d();
                kotlin.jvm.internal.s.h(strD, "getDesc(...)");
                this.f46255d = l30.z.a(strD, null);
            }

            public final void d(String type, i... qualifiers) {
                kotlin.jvm.internal.s.i(type, "type");
                kotlin.jvm.internal.s.i(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableV1 = kotlin.collections.n.v1(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(iterableV1, 10)), 16));
                for (IndexedValue indexedValue : iterableV1) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.c()), (i) indexedValue.d());
                }
                this.f46255d = l30.z.a(type, new r1(linkedHashMap));
            }
        }

        public a(n1 n1Var, String className) {
            kotlin.jvm.internal.s.i(className, "className");
            this.f46251b = n1Var;
            this.f46250a = className;
        }

        public static /* synthetic */ void b(a aVar, String str, String str2, z30.l lVar, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            aVar.a(str, str2, lVar);
        }

        public final void a(String name, String str, z30.l<? super C0660a, l30.j0> block) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(block, "block");
            Map map = this.f46251b.f46249a;
            C0660a c0660a = new C0660a(this, name, str);
            block.invoke(c0660a);
            l30.s<String, g1> sVarA = c0660a.a();
            map.put(sVarA.c(), sVarA.d());
        }

        public final String c() {
            return this.f46250a;
        }
    }

    public final Map<String, g1> b() {
        return this.f46249a;
    }
}
