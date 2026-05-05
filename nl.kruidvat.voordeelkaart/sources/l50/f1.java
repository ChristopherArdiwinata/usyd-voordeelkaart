package l50;

import java.util.Map;
import l50.n1;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i f46206a = new i(l.NULLABLE, null, false, false, 8, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i f46207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i f46208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, g1> f46209d;

    static {
        l lVar = l.NOT_NULL;
        f46207b = new i(lVar, null, false, false, 8, null);
        f46208c = new i(lVar, null, true, false, 8, null);
        m50.f0 f0Var = m50.f0.f49353a;
        String strH = f0Var.h("Object");
        String strG = f0Var.g("Predicate");
        String strG2 = f0Var.g("Function");
        String strG3 = f0Var.g("Consumer");
        String strG4 = f0Var.g("BiFunction");
        String strG5 = f0Var.g("BiConsumer");
        String strG6 = f0Var.g("UnaryOperator");
        String strI = f0Var.i("stream/Stream");
        String strI2 = f0Var.i("Optional");
        n1 n1Var = new n1();
        n1.a.b(new n1.a(n1Var, f0Var.i("Iterator")), "forEachRemaining", null, new n(strG3), 2, null);
        n1.a.b(new n1.a(n1Var, f0Var.h("Iterable")), "spliterator", null, new y(f0Var), 2, null);
        n1.a aVar = new n1.a(n1Var, f0Var.i("Collection"));
        n1.a.b(aVar, "removeIf", null, new j0(strG), 2, null);
        n1.a.b(aVar, "stream", null, new u0(strI), 2, null);
        n1.a.b(aVar, "parallelStream", null, new z0(strI), 2, null);
        n1.a aVar2 = new n1.a(n1Var, f0Var.i(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d));
        n1.a.b(aVar2, "replaceAll", null, new a1(strG6), 2, null);
        aVar2.a("addFirst", "2.1", new b1(strH));
        aVar2.a("addLast", "2.1", new c1(strH));
        aVar2.a("removeFirst", "2.1", new d1(strH));
        aVar2.a("removeLast", "2.1", new e1(strH));
        n1.a aVar3 = new n1.a(n1Var, f0Var.i("LinkedList"));
        aVar3.a("addFirst", "2.1", new o(strH));
        aVar3.a("addLast", "2.1", new p(strH));
        aVar3.a("removeFirst", "2.1", new q(strH));
        aVar3.a("removeLast", "2.1", new r(strH));
        n1.a aVar4 = new n1.a(n1Var, f0Var.i("LinkedHashSet"));
        aVar4.a("addFirst", "2.2", new s(strH));
        aVar4.a("addLast", "2.2", new t(strH));
        aVar4.a("removeFirst", "2.2", new u(strH));
        aVar4.a("removeLast", "2.2", new v(strH));
        aVar4.a("getFirst", "2.2", new w(strH));
        aVar4.a("getLast", "2.2", new x(strH));
        n1.a aVar5 = new n1.a(n1Var, f0Var.i("Map"));
        n1.a.b(aVar5, "forEach", null, new z(strG5), 2, null);
        n1.a.b(aVar5, "putIfAbsent", null, new a0(strH), 2, null);
        n1.a.b(aVar5, "replace", null, new b0(strH), 2, null);
        n1.a.b(aVar5, "replace", null, new c0(strH), 2, null);
        n1.a.b(aVar5, "replaceAll", null, new d0(strG4), 2, null);
        n1.a.b(aVar5, "compute", null, new e0(strH, strG4), 2, null);
        n1.a.b(aVar5, "computeIfAbsent", null, new f0(strH, strG2), 2, null);
        n1.a.b(aVar5, "computeIfPresent", null, new g0(strH, strG4), 2, null);
        n1.a.b(aVar5, "merge", null, new h0(strH, strG4), 2, null);
        n1.a aVar6 = new n1.a(n1Var, f0Var.i("LinkedHashMap"));
        aVar6.a("putFirst", "2.2", new i0(strH));
        aVar6.a("putLast", "2.2", new k0(strH));
        n1.a aVar7 = new n1.a(n1Var, strI2);
        n1.a.b(aVar7, "empty", null, new l0(strI2), 2, null);
        n1.a.b(aVar7, "of", null, new m0(strH, strI2), 2, null);
        n1.a.b(aVar7, "ofNullable", null, new n0(strH, strI2), 2, null);
        n1.a.b(aVar7, "get", null, new o0(strH), 2, null);
        n1.a.b(aVar7, "ifPresent", null, new p0(strG3), 2, null);
        n1.a.b(new n1.a(n1Var, f0Var.h("ref/Reference")), "get", null, new q0(strH), 2, null);
        n1.a.b(new n1.a(n1Var, strG), "test", null, new r0(strH), 2, null);
        n1.a.b(new n1.a(n1Var, f0Var.g("BiPredicate")), "test", null, new s0(strH), 2, null);
        n1.a.b(new n1.a(n1Var, strG3), "accept", null, new t0(strH), 2, null);
        n1.a.b(new n1.a(n1Var, strG5), "accept", null, new v0(strH), 2, null);
        n1.a.b(new n1.a(n1Var, strG2), "apply", null, new w0(strH), 2, null);
        n1.a.b(new n1.a(n1Var, strG4), "apply", null, new x0(strH), 2, null);
        n1.a.b(new n1.a(n1Var, f0Var.g("Supplier")), "get", null, new y0(strH), 2, null);
        f46209d = n1Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar, iVar, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str, iVar);
        function.d(str, f46206a);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str, iVar);
        function.d(str, f46206a);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str, iVar);
        function.b(str, iVar);
        function.c(b60.e.BOOLEAN);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar, iVar, iVar, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(String str, String str2, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        i iVar2 = f46206a;
        function.b(str2, iVar, iVar, iVar2, iVar2);
        function.d(str, iVar2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(String str, String str2, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str2, iVar, iVar, iVar);
        function.d(str, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(String str, String str2, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        i iVar2 = f46208c;
        i iVar3 = f46206a;
        function.b(str2, iVar, iVar, iVar2, iVar3);
        function.d(str, iVar3);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(String str, String str2, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        i iVar2 = f46208c;
        function.b(str, iVar2);
        i iVar3 = f46206a;
        function.b(str2, iVar, iVar2, iVar2, iVar3);
        function.d(str, iVar3);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str, iVar);
        function.d(str, f46206a);
        return l30.j0.f45804a;
    }

    public static final Map<String, g1> K0() {
        return f46209d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str, iVar);
        function.d(str, f46206a);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b, f46208c);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(String str, String str2, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46208c;
        function.b(str, iVar);
        function.d(str2, f46207b, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(String str, String str2, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46206a);
        function.d(str2, f46207b, f46208c);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46208c);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b, f46208c);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46206a);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b(m50.f0 f0Var, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        String strI = f0Var.i("Spliterator");
        i iVar = f46207b;
        function.d(strI, iVar, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b);
        function.c(b60.e.BOOLEAN);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str, iVar);
        function.c(b60.e.BOOLEAN);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.d(str, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar);
        function.b(str, iVar);
        function.d(str, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar, iVar);
        function.c(b60.e.BOOLEAN);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.d(str, iVar, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.d(str, iVar, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        i iVar = f46207b;
        function.b(str, iVar, iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.b(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(String str, n1.a.C0660a function) {
        kotlin.jvm.internal.s.i(function, "$this$function");
        function.d(str, f46207b);
        return l30.j0.f45804a;
    }
}
