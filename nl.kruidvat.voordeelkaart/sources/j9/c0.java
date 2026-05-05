package j9;

import com.adyen.threeds2.R;
import f2.m1;
import f2.o1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.C1832h1;
import kotlin.C1840j1;
import kotlin.C1856n1;
import kotlin.C1896z;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.o0;

/* JADX INFO: compiled from: NavGraphImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010)\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J7\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020 2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\bH\u0001¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0,H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0000¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u00020 H\u0000¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0006H\u0000¢\u0006\u0004\b6\u00107J!\u00109\u001a\u00020\u0019\"\b\b\u0000\u00108*\u00020\u00012\u0006\u00105\u001a\u00028\u0000H\u0000¢\u0006\u0004\b9\u0010:J7\u0010?\u001a\u00020\u0019\"\u0004\b\u0000\u001082\f\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000;2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060=H\u0000¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0E8AX\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\bG\u0010HR\"\u00102\u001a\u00020 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u00104R$\u0010Q\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u00107R.\u0010T\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00068\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010M\u001a\u0004\bR\u0010O\"\u0004\bS\u00107R$\u0010W\u001a\u00020 2\u0006\u00102\u001a\u00020 8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bU\u0010K\"\u0004\bV\u00104R\u0014\u0010Y\u001a\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010O¨\u0006Z"}, d2 = {"Lj9/c0;", "", "Le9/n1;", "graph", "<init>", "(Le9/n1;)V", "", "route", "", "searchChildren", "searchParent", "Le9/j1;", "lastVisited", "Le9/j1$b;", "s", "(Ljava/lang/String;ZZLe9/j1;)Le9/j1$b;", "bestMatch", "Le9/h1;", "navDeepLinkRequest", "r", "(Le9/j1$b;Le9/h1;ZZLe9/j1;)Le9/j1$b;", "superBestMatch", "q", "(Le9/j1$b;Le9/h1;)Le9/j1$b;", "node", "Ll30/j0;", "b", "(Le9/j1;)V", "", "nodes", "c", "(Ljava/util/Collection;)V", "", "resId", "d", "(I)Le9/j1;", "matchingDest", "g", "(ILe9/j1;ZLe9/j1;)Le9/j1;", "e", "(Ljava/lang/String;)Le9/j1;", "searchParents", "f", "(Ljava/lang/String;Z)Le9/j1;", "", "p", "()Ljava/util/Iterator;", "superName", "i", "(Ljava/lang/String;)Ljava/lang/String;", "startDestId", "v", "(I)V", "startDestRoute", "x", "(Ljava/lang/String;)V", "T", "w", "(Ljava/lang/Object;)V", "Ls70/b;", "serializer", "Lkotlin/Function1;", "parseRoute", "y", "(Ls70/b;Lz30/l;)V", "a", "Le9/n1;", "getGraph", "()Le9/n1;", "Lf2/m1;", "Lf2/m1;", "j", "()Lf2/m1;", "I", "l", "()I", "setStartDestId$navigation_common_release", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "t", "startDestIdName", "o", "A", "startDestinationRoute", "n", "z", "startDestinationId", "k", "startDestDisplayName", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C1856n1 graph;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m1<C1840j1> nodes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int startDestId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String startDestIdName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String startDestinationRoute;

    /* JADX INFO: compiled from: NavGraphImpl.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0011"}, d2 = {"j9/c0$a", "", "Le9/j1;", "", "hasNext", "()Z", "b", "()Le9/j1;", "Ll30/j0;", "remove", "()V", "", "a", "I", "index", "Z", "wentToNext", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Iterator<C1840j1>, a40.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private int index = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean wentToNext;

        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1840j1 next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.wentToNext = true;
            m1<C1840j1> m1VarJ = c0.this.j();
            int i11 = this.index + 1;
            this.index = i11;
            return m1VarJ.r(i11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index + 1 < c0.this.j().q();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.wentToNext) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            m1<C1840j1> m1VarJ = c0.this.j();
            m1VarJ.r(this.index).F(null);
            m1VarJ.o(this.index);
            this.index--;
            this.wentToNext = false;
        }
    }

    public c0(C1856n1 graph) {
        kotlin.jvm.internal.s.i(graph, "graph");
        this.graph = graph;
        this.nodes = new m1<>(0, 1, null);
    }

    public static /* synthetic */ C1840j1 h(c0 c0Var, int i11, C1840j1 c1840j1, boolean z11, C1840j1 c1840j12, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            c1840j12 = null;
        }
        return c0Var.g(i11, c1840j1, z11, c1840j12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u(Object obj, C1840j1 startDestination) {
        kotlin.jvm.internal.s.i(startDestination, "startDestination");
        Map<String, C1896z> mapJ = startDestination.j();
        LinkedHashMap linkedHashMap = new LinkedHashMap(r0.e(mapJ.size()));
        Iterator<T> it = mapJ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((C1896z) entry.getValue()).a());
        }
        return k9.r.r(obj, linkedHashMap);
    }

    public final void A(String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else {
            if (kotlin.jvm.internal.s.e(str, this.graph.r())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this.graph).toString());
            }
            if (x60.r.q0(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            iHashCode = C1840j1.INSTANCE.c(str).hashCode();
        }
        this.startDestId = iHashCode;
        this.startDestinationRoute = str;
    }

    public final void b(C1840j1 node) {
        kotlin.jvm.internal.s.i(node, "node");
        int iN = node.n();
        String strR = node.r();
        if (iN == 0 && strR == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (this.graph.r() != null && kotlin.jvm.internal.s.e(strR, this.graph.r())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this.graph).toString());
        }
        if (iN == this.graph.n()) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this.graph).toString());
        }
        C1840j1 c1840j1E = this.nodes.e(iN);
        if (c1840j1E == node) {
            return;
        }
        if (node.getParent() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (c1840j1E != null) {
            c1840j1E.F(null);
        }
        node.F(this.graph);
        this.nodes.n(node.n(), node);
    }

    public final void c(Collection<? extends C1840j1> nodes) {
        kotlin.jvm.internal.s.i(nodes, "nodes");
        for (C1840j1 c1840j1 : nodes) {
            if (c1840j1 != null) {
                b(c1840j1);
            }
        }
    }

    public final C1840j1 d(int resId) {
        return h(this, resId, this.graph, false, null, 8, null);
    }

    public final C1840j1 e(String route) {
        if (route == null || x60.r.q0(route)) {
            return null;
        }
        return f(route, true);
    }

    public final C1840j1 f(String route, boolean searchParents) {
        Object next;
        kotlin.jvm.internal.s.i(route, "route");
        Iterator it = w60.k.g(o1.b(this.nodes)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C1840j1 c1840j1 = (C1840j1) next;
            if (x60.r.I(c1840j1.r(), route, false, 2, null) || c1840j1.w(route) != null) {
                break;
            }
        }
        C1840j1 c1840j12 = (C1840j1) next;
        if (c1840j12 != null) {
            return c1840j12;
        }
        if (!searchParents || this.graph.getParent() == null) {
            return null;
        }
        C1856n1 parent = this.graph.getParent();
        kotlin.jvm.internal.s.f(parent);
        return parent.L(route);
    }

    public final C1840j1 g(int resId, C1840j1 lastVisited, boolean searchChildren, C1840j1 matchingDest) {
        C1840j1 c1840j1E = this.nodes.e(resId);
        if (matchingDest != null) {
            if (kotlin.jvm.internal.s.e(c1840j1E, matchingDest) && kotlin.jvm.internal.s.e(c1840j1E.getParent(), matchingDest.getParent())) {
                return c1840j1E;
            }
            c1840j1E = null;
        } else if (c1840j1E != null) {
            return c1840j1E;
        }
        if (searchChildren) {
            Iterator it = w60.k.g(o1.b(this.nodes)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    c1840j1E = null;
                    break;
                }
                C1840j1 c1840j1 = (C1840j1) it.next();
                C1840j1 c1840j1N = (!(c1840j1 instanceof C1856n1) || kotlin.jvm.internal.s.e(c1840j1, lastVisited)) ? null : ((C1856n1) c1840j1).N(resId, this.graph, true, matchingDest);
                if (c1840j1N != null) {
                    c1840j1E = c1840j1N;
                    break;
                }
            }
        }
        if (c1840j1E != null) {
            return c1840j1E;
        }
        if (this.graph.getParent() == null || kotlin.jvm.internal.s.e(this.graph.getParent(), lastVisited)) {
            return null;
        }
        C1856n1 parent = this.graph.getParent();
        kotlin.jvm.internal.s.f(parent);
        return parent.N(resId, this.graph, searchChildren, matchingDest);
    }

    public final String i(String superName) {
        kotlin.jvm.internal.s.i(superName, "superName");
        return this.graph.n() != 0 ? superName : "the root navigation";
    }

    public final m1<C1840j1> j() {
        return this.nodes;
    }

    public final String k() {
        if (this.startDestIdName == null) {
            String strValueOf = this.startDestinationRoute;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.startDestId);
            }
            this.startDestIdName = strValueOf;
        }
        String str = this.startDestIdName;
        kotlin.jvm.internal.s.f(str);
        return str;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getStartDestId() {
        return this.startDestId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getStartDestIdName() {
        return this.startDestIdName;
    }

    public final int n() {
        return this.startDestId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getStartDestinationRoute() {
        return this.startDestinationRoute;
    }

    public final Iterator<C1840j1> p() {
        return new a();
    }

    public final C1840j1.b q(C1840j1.b superBestMatch, C1832h1 navDeepLinkRequest) {
        kotlin.jvm.internal.s.i(navDeepLinkRequest, "navDeepLinkRequest");
        return r(superBestMatch, navDeepLinkRequest, true, false, this.graph);
    }

    public final C1840j1.b r(C1840j1.b bestMatch, C1832h1 navDeepLinkRequest, boolean searchChildren, boolean searchParent, C1840j1 lastVisited) {
        C1840j1.b bVar;
        kotlin.jvm.internal.s.i(navDeepLinkRequest, "navDeepLinkRequest");
        kotlin.jvm.internal.s.i(lastVisited, "lastVisited");
        C1840j1.b bVarT = null;
        if (searchChildren) {
            C1856n1 c1856n1 = this.graph;
            ArrayList arrayList = new ArrayList();
            for (C1840j1 c1840j1 : c1856n1) {
                C1840j1.b bVarV = !kotlin.jvm.internal.s.e(c1840j1, lastVisited) ? c1840j1.v(navDeepLinkRequest) : null;
                if (bVarV != null) {
                    arrayList.add(bVarV);
                }
            }
            bVar = (C1840j1.b) kotlin.collections.u.I0(arrayList);
        } else {
            bVar = null;
        }
        C1856n1 parent = this.graph.getParent();
        if (parent != null && searchParent && !kotlin.jvm.internal.s.e(parent, lastVisited)) {
            bVarT = parent.T(navDeepLinkRequest, searchChildren, true, this.graph);
        }
        return (C1840j1.b) kotlin.collections.u.I0(kotlin.collections.u.s(bestMatch, bVar, bVarT));
    }

    public final C1840j1.b s(String route, boolean searchChildren, boolean searchParent, C1840j1 lastVisited) {
        C1840j1.b bVar;
        kotlin.jvm.internal.s.i(route, "route");
        kotlin.jvm.internal.s.i(lastVisited, "lastVisited");
        C1840j1.b bVarW = this.graph.w(route);
        C1840j1.b bVarU = null;
        if (searchChildren) {
            C1856n1 c1856n1 = this.graph;
            ArrayList arrayList = new ArrayList();
            for (C1840j1 c1840j1 : c1856n1) {
                C1840j1.b bVarU2 = kotlin.jvm.internal.s.e(c1840j1, lastVisited) ? null : c1840j1 instanceof C1856n1 ? ((C1856n1) c1840j1).U(route, true, false, this.graph) : c1840j1.w(route);
                if (bVarU2 != null) {
                    arrayList.add(bVarU2);
                }
            }
            bVar = (C1840j1.b) kotlin.collections.u.I0(arrayList);
        } else {
            bVar = null;
        }
        C1856n1 parent = this.graph.getParent();
        if (parent != null && searchParent && !kotlin.jvm.internal.s.e(parent, lastVisited)) {
            bVarU = parent.U(route, searchChildren, true, this.graph);
        }
        return (C1840j1.b) kotlin.collections.u.I0(kotlin.collections.u.s(bVarW, bVar, bVarU));
    }

    public final void t(String str) {
        this.startDestIdName = str;
    }

    public final void v(int startDestId) {
        z(startDestId);
    }

    public final <T> void w(final T startDestRoute) {
        kotlin.jvm.internal.s.i(startDestRoute, "startDestRoute");
        y(s70.q.b(o0.c(startDestRoute.getClass())), new z30.l() { // from class: j9.b0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c0.u(startDestRoute, (C1840j1) obj);
            }
        });
    }

    public final void x(String startDestRoute) {
        kotlin.jvm.internal.s.i(startDestRoute, "startDestRoute");
        A(startDestRoute);
    }

    public final <T> void y(s70.b<T> serializer, z30.l<? super C1840j1, String> parseRoute) {
        kotlin.jvm.internal.s.i(serializer, "serializer");
        kotlin.jvm.internal.s.i(parseRoute, "parseRoute");
        int iJ = k9.r.j(serializer);
        C1840j1 c1840j1D = d(iJ);
        if (c1840j1D != null) {
            A(parseRoute.invoke(c1840j1D));
            this.startDestId = iJ;
        } else {
            throw new IllegalStateException(("Cannot find startDestination " + serializer.getDescriptor().getSerialName() + " from NavGraph. Ensure the starting NavDestination was added with route from KClass.").toString());
        }
    }

    public final void z(int i11) {
        if (i11 != this.graph.n()) {
            if (this.startDestinationRoute != null) {
                A(null);
            }
            this.startDestId = i11;
            this.startDestIdName = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i11 + " cannot use the same id as the graph " + this.graph).toString());
    }
}
