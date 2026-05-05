package k60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y1 extends g2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f43300c = new a(null);

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a {

        /* JADX INFO: renamed from: k60.y1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TypeSubstitution.kt */
        public static final class C0618a extends y1 {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map<x1, d2> f43301d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f43302e;

            /* JADX WARN: Multi-variable type inference failed */
            C0618a(Map<x1, ? extends d2> map, boolean z11) {
                this.f43301d = map;
                this.f43302e = z11;
            }

            @Override // k60.g2
            public boolean a() {
                return this.f43302e;
            }

            @Override // k60.g2
            public boolean f() {
                return this.f43301d.isEmpty();
            }

            @Override // k60.y1
            public d2 k(x1 key) {
                kotlin.jvm.internal.s.i(key, "key");
                return this.f43301d.get(key);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ y1 e(a aVar, Map map, boolean z11, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            return aVar.d(map, z11);
        }

        public final g2 a(t0 kotlinType) {
            kotlin.jvm.internal.s.i(kotlinType, "kotlinType");
            return b(kotlinType.M0(), kotlinType.K0());
        }

        public final g2 b(x1 typeConstructor, List<? extends d2> arguments) {
            kotlin.jvm.internal.s.i(typeConstructor, "typeConstructor");
            kotlin.jvm.internal.s.i(arguments, "arguments");
            List<p40.l1> parameters = typeConstructor.getParameters();
            kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
            p40.l1 l1Var = (p40.l1) kotlin.collections.u.G0(parameters);
            if (l1Var == null || !l1Var.O()) {
                return new o0(parameters, arguments);
            }
            List<p40.l1> parameters2 = typeConstructor.getParameters();
            kotlin.jvm.internal.s.h(parameters2, "getParameters(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(parameters2, 10));
            Iterator<T> it = parameters2.iterator();
            while (it.hasNext()) {
                arrayList.add(((p40.l1) it.next()).j());
            }
            return e(this, kotlin.collections.r0.s(kotlin.collections.u.u1(arrayList, arguments)), false, 2, null);
        }

        public final y1 c(Map<x1, ? extends d2> map) {
            kotlin.jvm.internal.s.i(map, "map");
            return e(this, map, false, 2, null);
        }

        public final y1 d(Map<x1, ? extends d2> map, boolean z11) {
            kotlin.jvm.internal.s.i(map, "map");
            return new C0618a(map, z11);
        }

        private a() {
        }
    }

    public static final g2 i(x1 x1Var, List<? extends d2> list) {
        return f43300c.b(x1Var, list);
    }

    public static final y1 j(Map<x1, ? extends d2> map) {
        return f43300c.c(map);
    }

    @Override // k60.g2
    public d2 e(t0 key) {
        kotlin.jvm.internal.s.i(key, "key");
        return k(key.M0());
    }

    public abstract d2 k(x1 x1Var);
}
