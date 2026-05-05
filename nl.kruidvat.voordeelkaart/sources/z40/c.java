package z40;

import g40.j;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.z;
import o50.k;
import o50.l;
import q50.b;
import y40.e0;
import y40.f0;
import y40.g0;
import y40.i;
import y40.r;
import y40.t;
import y40.v;
import y40.y;

/* JADX INFO: compiled from: FlagDelegatesImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final z40.a<y40.f> a(z40.d flag) {
        s.i(flag, "flag");
        return new z40.a<>(new z() { // from class: z40.c.a
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.f) obj).i());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.f) obj).s(((Number) obj2).intValue());
            }
        }, flag);
    }

    public static final z40.a<i> b(z40.d flag) {
        s.i(flag, "flag");
        return new z40.a<>(new z() { // from class: z40.c.b
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((i) obj).c());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((i) obj).f(((Number) obj2).intValue());
            }
        }, flag);
    }

    public static final z40.a<r> c(z40.d flag) {
        s.i(flag, "flag");
        return new z40.a<>(new z() { // from class: z40.c.c
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((r) obj).e());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((r) obj).j(((Number) obj2).intValue());
            }
        }, flag);
    }

    public static final <Node> z40.b<Node, e0> d(j<Node, Integer> flags) {
        s.i(flags, "flags");
        b.d<k> MEMBER_KIND = q50.b.f62488q;
        s.h(MEMBER_KIND, "MEMBER_KIND");
        r30.a<e0> aVarB = e0.b();
        r30.a<e0> aVarB2 = e0.b();
        ArrayList arrayList = new ArrayList(u.y(aVarB2, 10));
        Iterator<e0> it = aVarB2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        return new z40.b<>(flags, MEMBER_KIND, aVarB, arrayList);
    }

    public static final <Node> z40.b<Node, f0> e(j<Node, Integer> flags) {
        s.i(flags, "flags");
        b.d<l> MODALITY = q50.b.f62476e;
        s.h(MODALITY, "MODALITY");
        r30.a<f0> aVarB = f0.b();
        r30.a<f0> aVarB2 = f0.b();
        ArrayList arrayList = new ArrayList(u.y(aVarB2, 10));
        Iterator<f0> it = aVarB2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        return new z40.b<>(flags, MODALITY, aVarB, arrayList);
    }

    public static final z40.a<t> f(z40.d flag) {
        s.i(flag, "flag");
        return new z40.a<>(new z() { // from class: z40.c.d
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((t) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((t) obj).c(((Number) obj2).intValue());
            }
        }, flag);
    }

    public static final z40.a<y40.s> g(z40.d flag) {
        s.i(flag, "flag");
        return new z40.a<>(new z() { // from class: z40.c.e
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.s) obj).g());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.s) obj).m(((Number) obj2).intValue());
            }
        }, flag);
    }

    public static final z40.a<v> h(z40.d flag) {
        s.i(flag, "flag");
        return new z40.a<>(new z() { // from class: z40.c.f
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((v) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((v) obj).f(((Number) obj2).intValue());
            }
        }, flag);
    }

    public static final z40.a<y40.u> i(z40.d flag) {
        s.i(flag, "flag");
        return new z40.a<>(new z() { // from class: z40.c.g
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y40.u) obj).d());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y40.u) obj).g(((Number) obj2).intValue());
            }
        }, flag);
    }

    public static final z40.a<y> j(z40.d flag) {
        s.i(flag, "flag");
        return new z40.a<>(new z() { // from class: z40.c.h
            @Override // kotlin.jvm.internal.z, g40.n
            public Object get(Object obj) {
                return Integer.valueOf(((y) obj).b());
            }

            @Override // kotlin.jvm.internal.z, g40.j
            public void i(Object obj, Object obj2) {
                ((y) obj).d(((Number) obj2).intValue());
            }
        }, flag);
    }

    public static final <Node> z40.b<Node, g0> k(j<Node, Integer> flags) {
        s.i(flags, "flags");
        b.d<o50.y> VISIBILITY = q50.b.f62475d;
        s.h(VISIBILITY, "VISIBILITY");
        r30.a<g0> aVarB = g0.b();
        r30.a<g0> aVarB2 = g0.b();
        ArrayList arrayList = new ArrayList(u.y(aVarB2, 10));
        Iterator<g0> it = aVarB2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        return new z40.b<>(flags, VISIBILITY, aVarB, arrayList);
    }
}
