package g60;

import g60.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.h;

/* JADX INFO: compiled from: AbstractAnnotationLoader.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a<A> implements h<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f60.a f31311a;

    /* JADX INFO: renamed from: g60.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractAnnotationLoader.kt */
    public static final /* synthetic */ class C0434a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31312a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f31312a = iArr;
        }
    }

    public a(f60.a protocol) {
        kotlin.jvm.internal.s.i(protocol, "protocol");
        this.f31311a = protocol;
    }

    @Override // g60.h
    public List<A> a(o0 container, o50.o proto) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        h.f<o50.o, List<o50.b>> fVarJ = this.f31311a.j();
        List listN = fVarJ != null ? (List) proto.o(fVarJ) : null;
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> b(o0 container, o50.o proto) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        h.f<o50.o, List<o50.b>> fVarK = this.f31311a.k();
        List listN = fVarK != null ? (List) proto.o(fVarK) : null;
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> d(o0.a container) {
        kotlin.jvm.internal.s.i(container, "container");
        List listN = (List) container.f().o(this.f31311a.a());
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> e(o50.r proto, q50.d nameResolver) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        List listN = (List) proto.o(this.f31311a.o());
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> f(o0 container, kotlin.reflect.jvm.internal.impl.protobuf.o proto, d kind) {
        List listN;
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(kind, "kind");
        if (proto instanceof o50.e) {
            listN = (List) ((o50.e) proto).o(this.f31311a.c());
        } else if (proto instanceof o50.j) {
            listN = (List) ((o50.j) proto).o(this.f31311a.f());
        } else {
            if (!(proto instanceof o50.o)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i11 = C0434a.f31312a[kind.ordinal()];
            if (i11 == 1) {
                listN = (List) ((o50.o) proto).o(this.f31311a.i());
            } else if (i11 == 2) {
                listN = (List) ((o50.o) proto).o(this.f31311a.m());
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                listN = (List) ((o50.o) proto).o(this.f31311a.n());
            }
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> g(o0 container, kotlin.reflect.jvm.internal.impl.protobuf.o proto, d kind) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(kind, "kind");
        List listN = null;
        if (proto instanceof o50.j) {
            h.f<o50.j, List<o50.b>> fVarG = this.f31311a.g();
            if (fVarG != null) {
                listN = (List) ((o50.j) proto).o(fVarG);
            }
        } else {
            if (!(proto instanceof o50.o)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i11 = C0434a.f31312a[kind.ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            h.f<o50.o, List<o50.b>> fVarL = this.f31311a.l();
            if (fVarL != null) {
                listN = (List) ((o50.o) proto).o(fVarL);
            }
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> i(o50.t proto, q50.d nameResolver) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        List listN = (List) proto.o(this.f31311a.p());
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> j(o0 container, kotlin.reflect.jvm.internal.impl.protobuf.o callableProto, d kind, int i11, o50.v proto) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(callableProto, "callableProto");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(proto, "proto");
        List listN = (List) proto.o(this.f31311a.h());
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), container.b()));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> k(o0 container, kotlin.reflect.jvm.internal.impl.protobuf.o callableProto, d kind, int i11, o50.v vVar) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(callableProto, "callableProto");
        kotlin.jvm.internal.s.i(kind, "kind");
        List<A> listJ = vVar != null ? j(container, callableProto, kind, i11, vVar) : null;
        return listJ == null ? kotlin.collections.u.n() : listJ;
    }

    @Override // g60.h
    public List<A> l(o0 container, o50.h proto) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        List listN = (List) proto.o(this.f31311a.d());
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(h((o50.b) it.next(), container.b()));
        }
        return arrayList;
    }

    protected final f60.a n() {
        return this.f31311a;
    }
}
