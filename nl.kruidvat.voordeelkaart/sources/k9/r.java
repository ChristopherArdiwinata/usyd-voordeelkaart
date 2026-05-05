package k9;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC1895y1;
import kotlin.C1803a0;
import kotlin.C1874s;
import kotlin.C1878t;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.o0;
import l30.j0;
import u70.m;

/* JADX INFO: compiled from: RouteSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aE\u0010\b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0010\u001a\u00020\u0006\"\b\b\u0000\u0010\u0000*\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00040\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0015\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0004*\u00020\u00172\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aa\u0010\u001f\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00022&\u0010\u001e\u001a\"\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0004\u0012\u0004\u0012\u00020\u00130\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001ac\u0010!\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00040\u00022&\u0010\u001e\u001a\"\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0004\u0012\u0004\u0012\u00020\u00130\u001dH\u0003¢\u0006\u0004\b!\u0010 \u001a/\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010(\u001a\u00020'*\u00020\u0017H\u0000¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"T", "Ls70/b;", "", "Lg40/p;", "Le9/y1;", "typeMap", "", "path", "n", "(Ls70/b;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "", "Le9/s;", "k", "(Ls70/b;Ljava/util/Map;)Ljava/util/List;", "", "route", "r", "(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/String;", "Lkotlin/Function0;", "Ll30/j0;", "handler", "f", "(Ls70/b;Lz30/a;)V", "Lu70/f;", "g", "(Lu70/f;Ljava/util/Map;)Le9/y1;", "", "j", "(Ls70/b;)I", "Lkotlin/Function3;", "operation", "h", "(Ls70/b;Ljava/util/Map;Lz30/q;)V", "i", "fieldName", "fieldType", "className", "u", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "t", "(Lu70/f;)Z", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    private static final <T> void f(s70.b<T> bVar, z30.a<j0> aVar) {
        if (bVar instanceof s70.f) {
            aVar.invoke();
        }
    }

    private static final AbstractC1895y1<Object> g(u70.f fVar, Map<g40.p, ? extends AbstractC1895y1<?>> map) {
        Object next;
        Iterator<T> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (g.b(fVar, (g40.p) next)) {
                break;
            }
        }
        g40.p pVar = (g40.p) next;
        AbstractC1895y1<?> abstractC1895y1A = pVar != null ? map.get(pVar) : null;
        if (abstractC1895y1A == null) {
            abstractC1895y1A = null;
        }
        if (abstractC1895y1A == null) {
            abstractC1895y1A = g.a(fVar);
        }
        if (kotlin.jvm.internal.s.e(abstractC1895y1A, t.f43482t)) {
            return null;
        }
        kotlin.jvm.internal.s.g(abstractC1895y1A, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
        return abstractC1895y1A;
    }

    private static final <T> void h(s70.b<T> bVar, Map<g40.p, ? extends AbstractC1895y1<?>> map, z30.q<? super Integer, ? super String, ? super AbstractC1895y1<Object>, j0> qVar) {
        int elementsCount = bVar.getDescriptor().getElementsCount();
        for (int i11 = 0; i11 < elementsCount; i11++) {
            String strE = bVar.getDescriptor().e(i11);
            AbstractC1895y1<Object> abstractC1895y1G = g(bVar.getDescriptor().g(i11), map);
            if (abstractC1895y1G == null) {
                throw new IllegalArgumentException(u(strE, bVar.getDescriptor().g(i11).getSerialName(), bVar.getDescriptor().getSerialName(), map.toString()));
            }
            qVar.invoke(Integer.valueOf(i11), strE, abstractC1895y1G);
        }
    }

    private static final <T> void i(s70.b<T> bVar, Map<String, ? extends AbstractC1895y1<Object>> map, z30.q<? super Integer, ? super String, ? super AbstractC1895y1<Object>, j0> qVar) {
        int elementsCount = bVar.getDescriptor().getElementsCount();
        for (int i11 = 0; i11 < elementsCount; i11++) {
            String strE = bVar.getDescriptor().e(i11);
            AbstractC1895y1<Object> abstractC1895y1 = map.get(strE);
            if (abstractC1895y1 == null) {
                throw new IllegalStateException(("Cannot locate NavType for argument [" + strE + ']').toString());
            }
            qVar.invoke(Integer.valueOf(i11), strE, abstractC1895y1);
        }
    }

    public static final <T> int j(s70.b<T> bVar) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        int iHashCode = bVar.getDescriptor().getSerialName().hashCode();
        int elementsCount = bVar.getDescriptor().getElementsCount();
        for (int i11 = 0; i11 < elementsCount; i11++) {
            iHashCode = (iHashCode * 31) + bVar.getDescriptor().e(i11).hashCode();
        }
        return iHashCode;
    }

    public static final <T> List<C1874s> k(final s70.b<T> bVar, final Map<g40.p, ? extends AbstractC1895y1<?>> typeMap) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        kotlin.jvm.internal.s.i(typeMap, "typeMap");
        f(bVar, new z30.a() { // from class: k9.o
            @Override // z30.a
            public final Object invoke() {
                return r.l(bVar);
            }
        });
        int elementsCount = bVar.getDescriptor().getElementsCount();
        ArrayList arrayList = new ArrayList(elementsCount);
        for (final int i11 = 0; i11 < elementsCount; i11++) {
            final String strE = bVar.getDescriptor().e(i11);
            arrayList.add(C1878t.a(strE, new z30.l() { // from class: k9.p
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return r.m(bVar, i11, typeMap, strE, (C1803a0) obj);
                }
            }));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(s70.b bVar) {
        throw new IllegalArgumentException("Cannot generate NavArguments for polymorphic serializer " + bVar + ". Arguments can only be generated from concrete classes or objects.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(s70.b bVar, int i11, Map map, String str, C1803a0 navArgument) {
        kotlin.jvm.internal.s.i(navArgument, "$this$navArgument");
        u70.f fVarG = bVar.getDescriptor().g(i11);
        boolean zB = fVarG.b();
        AbstractC1895y1<?> abstractC1895y1G = g(fVarG, map);
        if (abstractC1895y1G == null) {
            throw new IllegalArgumentException(u(str, fVarG.getSerialName(), bVar.getDescriptor().getSerialName(), map.toString()));
        }
        navArgument.d(abstractC1895y1G);
        navArgument.c(zB);
        if (bVar.getDescriptor().j(i11)) {
            navArgument.e(true);
        }
        return j0.f45804a;
    }

    public static final <T> String n(final s70.b<T> bVar, Map<g40.p, ? extends AbstractC1895y1<?>> typeMap, String str) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        kotlin.jvm.internal.s.i(typeMap, "typeMap");
        f(bVar, new z30.a() { // from class: k9.m
            @Override // z30.a
            public final Object invoke() {
                return r.p(bVar);
            }
        });
        final i iVar = str != null ? new i(str, bVar) : new i(bVar);
        h(bVar, typeMap, new z30.q() { // from class: k9.n
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return r.q(iVar, ((Integer) obj).intValue(), (String) obj2, (AbstractC1895y1) obj3);
            }
        });
        return iVar.e();
    }

    public static /* synthetic */ String o(s70.b bVar, Map map, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = r0.i();
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return n(bVar, map, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(s70.b bVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot generate route pattern from polymorphic class ");
        g40.d<?> dVarA = u70.b.a(bVar.getDescriptor());
        sb2.append(dVarA != null ? dVarA.u() : null);
        sb2.append(". Routes can only be generated from concrete classes or objects.");
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(i iVar, int i11, String argName, AbstractC1895y1 navType) {
        kotlin.jvm.internal.s.i(argName, "argName");
        kotlin.jvm.internal.s.i(navType, "navType");
        iVar.d(i11, argName, navType);
        return j0.f45804a;
    }

    public static final <T> String r(T route, Map<String, ? extends AbstractC1895y1<Object>> typeMap) {
        kotlin.jvm.internal.s.i(route, "route");
        kotlin.jvm.internal.s.i(typeMap, "typeMap");
        s70.b bVarB = s70.q.b(o0.c(route.getClass()));
        final Map<String, List<String>> mapJ = new l(bVarB, typeMap).J(route);
        final i iVar = new i(bVarB);
        i(bVarB, typeMap, new z30.q() { // from class: k9.q
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return r.s(mapJ, iVar, ((Integer) obj).intValue(), (String) obj2, (AbstractC1895y1) obj3);
            }
        });
        return iVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(Map map, i iVar, int i11, String argName, AbstractC1895y1 navType) {
        kotlin.jvm.internal.s.i(argName, "argName");
        kotlin.jvm.internal.s.i(navType, "navType");
        Object obj = map.get(argName);
        kotlin.jvm.internal.s.f(obj);
        iVar.c(i11, argName, navType, (List) obj);
        return j0.f45804a;
    }

    public static final boolean t(u70.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        return kotlin.jvm.internal.s.e(fVar.getKind(), m.a.f75372a) && fVar.getIsInline() && fVar.getElementsCount() == 1;
    }

    private static final String u(String str, String str2, String str3, String str4) {
        return "Route " + str3 + " could not find any NavType for argument " + str + " of type " + str2 + " - typeMap received was " + str4;
    }
}
