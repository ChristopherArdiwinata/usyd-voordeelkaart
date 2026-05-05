package d60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k60.t0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: TypeIntersectionScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends d60.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23298d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f23300c;

    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String message, Collection<? extends t0> types) {
            kotlin.jvm.internal.s.i(message, "message");
            kotlin.jvm.internal.s.i(types, "types");
            Collection<? extends t0> collection = types;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((t0) it.next()).m());
            }
            u60.j<k> jVarB = t60.a.b(arrayList);
            k kVarB = b.f23233d.b(message, jVarB);
            return jVarB.size() <= 1 ? kVarB : new x(message, kVarB, null);
        }

        private a() {
        }
    }

    public /* synthetic */ x(String str, k kVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kVar);
    }

    public static final k m(String str, Collection<? extends t0> collection) {
        return f23298d.a(str, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.a n(p40.a selectMostSpecificInEachOverridableGroup) {
        kotlin.jvm.internal.s.i(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.a o(f1 selectMostSpecificInEachOverridableGroup) {
        kotlin.jvm.internal.s.i(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.a p(y0 selectMostSpecificInEachOverridableGroup) {
        kotlin.jvm.internal.s.i(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    @Override // d60.a, d60.k
    public Collection<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return w50.r.b(super.b(name, location), u.f23295a);
    }

    @Override // d60.a, d60.k
    public Collection<y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return w50.r.b(super.c(name, location), v.f23296a);
    }

    @Override // d60.a, d60.n
    public Collection<p40.m> e(d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        Collection<p40.m> collectionE = super.e(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionE) {
            if (((p40.m) obj) instanceof p40.a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        l30.s sVar = new l30.s(arrayList, arrayList2);
        List list = (List) sVar.a();
        List list2 = (List) sVar.b();
        kotlin.jvm.internal.s.g(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return kotlin.collections.u.P0(w50.r.b(list, w.f23297a), list2);
    }

    @Override // d60.a
    protected k i() {
        return this.f23300c;
    }

    private x(String str, k kVar) {
        this.f23299b = str;
        this.f23300c = kVar;
    }
}
