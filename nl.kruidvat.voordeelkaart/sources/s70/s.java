package s70;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.o0;
import l30.y;
import w70.a1;
import w70.a2;
import w70.c1;
import w70.n0;
import w70.n2;
import w70.p0;
import w70.z1;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001f\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\b\u001a-\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u0010\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0018\u00010\u000e*\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0012*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\b\b\u0000\u0010\u0012*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0015\u001aI\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00132\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00132\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aI\u0010\u001f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00132\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001c\u001a3\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010\u0012*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lg40/p;", "type", "Ls70/b;", "", "k", "(Lg40/p;)Ls70/b;", "Lz70/c;", "g", "(Lz70/c;Lg40/p;)Ls70/b;", "l", "", "failOnMissingTypeArgSerializer", "h", "(Lz70/c;Lg40/p;Z)Ls70/b;", "", "typeArguments", "m", "(Lz70/c;Ljava/util/List;Z)Ljava/util/List;", "T", "Lg40/d;", "f", "(Lg40/d;)Ls70/b;", "j", "serializers", "Lkotlin/Function0;", "Lg40/e;", "elementClassifierIfArray", "e", "(Lg40/d;Ljava/util/List;Lz30/a;)Ls70/b;", "c", "(Lg40/d;Ljava/util/List;)Ls70/b;", "b", "shouldBeNullable", "d", "(Ls70/b;Z)Ls70/b;", "kotlinx-serialization-core"}, k = 5, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/serialization/SerializersKt")
final /* synthetic */ class s {
    private static final b<? extends Object> b(g40.d<Object> dVar, List<? extends b<Object>> list, z30.a<? extends g40.e> aVar) {
        if (kotlin.jvm.internal.s.e(dVar, o0.c(Collection.class)) || kotlin.jvm.internal.s.e(dVar, o0.c(List.class)) || kotlin.jvm.internal.s.e(dVar, o0.c(List.class)) || kotlin.jvm.internal.s.e(dVar, o0.c(ArrayList.class))) {
            return new w70.f(list.get(0));
        }
        if (kotlin.jvm.internal.s.e(dVar, o0.c(HashSet.class))) {
            return new p0(list.get(0));
        }
        if (kotlin.jvm.internal.s.e(dVar, o0.c(Set.class)) || kotlin.jvm.internal.s.e(dVar, o0.c(Set.class)) || kotlin.jvm.internal.s.e(dVar, o0.c(LinkedHashSet.class))) {
            return new c1(list.get(0));
        }
        if (kotlin.jvm.internal.s.e(dVar, o0.c(HashMap.class))) {
            return new n0(list.get(0), list.get(1));
        }
        if (kotlin.jvm.internal.s.e(dVar, o0.c(Map.class)) || kotlin.jvm.internal.s.e(dVar, o0.c(Map.class)) || kotlin.jvm.internal.s.e(dVar, o0.c(LinkedHashMap.class))) {
            return new a1(list.get(0), list.get(1));
        }
        if (kotlin.jvm.internal.s.e(dVar, o0.c(Map.Entry.class))) {
            return t70.a.j(list.get(0), list.get(1));
        }
        if (kotlin.jvm.internal.s.e(dVar, o0.c(l30.s.class))) {
            return t70.a.m(list.get(0), list.get(1));
        }
        if (kotlin.jvm.internal.s.e(dVar, o0.c(y.class))) {
            return t70.a.o(list.get(0), list.get(1), list.get(2));
        }
        if (!z1.o(dVar)) {
            return null;
        }
        g40.e eVarInvoke = aVar.invoke();
        kotlin.jvm.internal.s.g(eVarInvoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return t70.a.a((g40.d) eVarInvoke, list.get(0));
    }

    private static final b<? extends Object> c(g40.d<Object> dVar, List<? extends b<Object>> list) {
        b[] bVarArr = (b[]) list.toArray(new b[0]);
        return z1.c(dVar, (b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    private static final <T> b<T> d(b<T> bVar, boolean z11) {
        if (z11) {
            return t70.a.t(bVar);
        }
        kotlin.jvm.internal.s.g(bVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return bVar;
    }

    public static final b<? extends Object> e(g40.d<Object> dVar, List<? extends b<Object>> serializers, z30.a<? extends g40.e> elementClassifierIfArray) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        kotlin.jvm.internal.s.i(serializers, "serializers");
        kotlin.jvm.internal.s.i(elementClassifierIfArray, "elementClassifierIfArray");
        b<? extends Object> bVarB = b(dVar, serializers, elementClassifierIfArray);
        return bVarB == null ? c(dVar, serializers) : bVarB;
    }

    public static final <T> b<T> f(g40.d<T> dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        b<T> bVarD = q.d(dVar);
        if (bVarD != null) {
            return bVarD;
        }
        a2.f(dVar);
        throw new KotlinNothingValueException();
    }

    public static final b<Object> g(z70.c cVar, g40.p type) {
        kotlin.jvm.internal.s.i(cVar, "<this>");
        kotlin.jvm.internal.s.i(type, "type");
        b<Object> bVarH = h(cVar, type, true);
        if (bVarH != null) {
            return bVarH;
        }
        z1.p(a2.c(type));
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final s70.b<java.lang.Object> h(z70.c r6, g40.p r7, boolean r8) {
        /*
            g40.d r0 = w70.a2.c(r7)
            boolean r1 = r7.e()
            java.util.List r7 = r7.c()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.u.y(r7, r3)
            r2.<init>(r3)
            java.util.Iterator r7 = r7.iterator()
        L1b:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r7.next()
            g40.r r3 = (g40.r) r3
            g40.p r3 = w70.a2.g(r3)
            r2.add(r3)
            goto L1b
        L2f:
            boolean r7 = r2.isEmpty()
            r3 = 2
            r4 = 0
            if (r7 == 0) goto L4a
            boolean r7 = w70.z1.l(r0)
            if (r7 == 0) goto L45
            s70.b r7 = z70.c.b(r6, r0, r4, r3, r4)
            if (r7 == 0) goto L45
        L43:
            r7 = r4
            goto L5e
        L45:
            s70.b r7 = s70.p.m(r0, r1)
            goto L5e
        L4a:
            boolean r7 = r6.getHasInterfaceContextualSerializers()
            if (r7 == 0) goto L51
            goto L43
        L51:
            java.lang.Object r7 = s70.p.n(r0, r2, r1)
            boolean r5 = l30.u.g(r7)
            if (r5 == 0) goto L5c
            r7 = r4
        L5c:
            s70.b r7 = (s70.b) r7
        L5e:
            if (r7 == 0) goto L61
            return r7
        L61:
            boolean r7 = r2.isEmpty()
            if (r7 == 0) goto L82
            s70.b r7 = s70.q.d(r0)
            if (r7 != 0) goto La7
            s70.b r7 = z70.c.b(r6, r0, r4, r3, r4)
            if (r7 != 0) goto La7
            boolean r6 = w70.z1.l(r0)
            if (r6 == 0) goto L80
            s70.f r6 = new s70.f
            r6.<init>(r0)
        L7e:
            r7 = r6
            goto La7
        L80:
            r7 = r4
            goto La7
        L82:
            java.util.List r7 = s70.q.g(r6, r2, r8)
            if (r7 != 0) goto L89
            return r4
        L89:
            s70.r r8 = new s70.r
            r8.<init>()
            s70.b r8 = s70.q.a(r0, r7, r8)
            if (r8 != 0) goto La6
            s70.b r7 = r6.a(r0, r7)
            if (r7 != 0) goto La7
            boolean r6 = w70.z1.l(r0)
            if (r6 == 0) goto L80
            s70.f r6 = new s70.f
            r6.<init>(r0)
            goto L7e
        La6:
            r7 = r8
        La7:
            if (r7 == 0) goto Lae
            s70.b r6 = d(r7, r1)
            return r6
        Lae:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s70.s.h(z70.c, g40.p, boolean):s70.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g40.e i(List list) {
        return ((g40.p) list.get(0)).d();
    }

    public static final <T> b<T> j(g40.d<T> dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        b<T> bVarB = z1.b(dVar);
        return bVarB == null ? n2.b(dVar) : bVarB;
    }

    public static final b<Object> k(g40.p type) {
        kotlin.jvm.internal.s.i(type, "type");
        return q.f(z70.d.a(), type);
    }

    public static final b<Object> l(z70.c cVar, g40.p type) {
        kotlin.jvm.internal.s.i(cVar, "<this>");
        kotlin.jvm.internal.s.i(type, "type");
        return h(cVar, type, false);
    }

    public static final List<b<Object>> m(z70.c cVar, List<? extends g40.p> typeArguments, boolean z11) {
        kotlin.jvm.internal.s.i(cVar, "<this>");
        kotlin.jvm.internal.s.i(typeArguments, "typeArguments");
        if (z11) {
            ArrayList arrayList = new ArrayList(u.y(typeArguments, 10));
            Iterator<T> it = typeArguments.iterator();
            while (it.hasNext()) {
                arrayList.add(q.c(cVar, (g40.p) it.next()));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(u.y(typeArguments, 10));
        Iterator<T> it2 = typeArguments.iterator();
        while (it2.hasNext()) {
            b<Object> bVarF = q.f(cVar, (g40.p) it2.next());
            if (bVarF == null) {
                return null;
            }
            arrayList2.add(bVarF);
        }
        return arrayList2;
    }
}
