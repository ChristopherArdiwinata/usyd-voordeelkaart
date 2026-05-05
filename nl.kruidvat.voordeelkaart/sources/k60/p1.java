package k60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeAliasExpansion.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f43239e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1 f43240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.k1 f43241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d2> f43242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<p40.l1, d2> f43243d;

    /* JADX INFO: compiled from: TypeAliasExpansion.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p1 a(p1 p1Var, p40.k1 typeAliasDescriptor, List<? extends d2> arguments) {
            kotlin.jvm.internal.s.i(typeAliasDescriptor, "typeAliasDescriptor");
            kotlin.jvm.internal.s.i(arguments, "arguments");
            List<p40.l1> parameters = typeAliasDescriptor.j().getParameters();
            kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(parameters, 10));
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                arrayList.add(((p40.l1) it.next()).J0());
            }
            return new p1(p1Var, typeAliasDescriptor, arguments, kotlin.collections.r0.s(kotlin.collections.u.u1(arrayList, arguments)), null);
        }

        private a() {
        }
    }

    public /* synthetic */ p1(p1 p1Var, p40.k1 k1Var, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(p1Var, k1Var, list, map);
    }

    public final List<d2> a() {
        return this.f43242c;
    }

    public final p40.k1 b() {
        return this.f43241b;
    }

    public final d2 c(x1 constructor) {
        kotlin.jvm.internal.s.i(constructor, "constructor");
        p40.h hVarH = constructor.h();
        if (hVarH instanceof p40.l1) {
            return this.f43243d.get(hVarH);
        }
        return null;
    }

    public final boolean d(p40.k1 descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (kotlin.jvm.internal.s.e(this.f43241b, descriptor)) {
            return true;
        }
        p1 p1Var = this.f43240a;
        return p1Var != null ? p1Var.d(descriptor) : false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private p1(p1 p1Var, p40.k1 k1Var, List<? extends d2> list, Map<p40.l1, ? extends d2> map) {
        this.f43240a = p1Var;
        this.f43241b = k1Var;
        this.f43242c = list;
        this.f43243d = map;
    }
}
