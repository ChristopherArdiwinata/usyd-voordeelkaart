package org.jsoup.nodes;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jsoup.nodes.f;
import org.jsoup.select.Selector;
import org.jsoup.select.d;

/* JADX INFO: compiled from: Element.java */
/* JADX INFO: loaded from: classes6.dex */
public class m extends t implements Iterable<m> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<m> f58757g = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f58758h = new a(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f58759i = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f58760j = org.jsoup.nodes.b.C("baseUri");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    org.jsoup.parser.s f58761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f58762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    org.jsoup.nodes.b f58763f;

    /* JADX INFO: compiled from: Element.java */
    static final class a extends ArrayList<t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f58764a;

        public a(int i11) {
            super(i11);
            this.f58764a = true;
        }

        int a() {
            return ((ArrayList) this).modCount;
        }
    }

    /* JADX INFO: compiled from: Element.java */
    private static class b implements cj0.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final StringBuilder f58765a;

        public b(StringBuilder sb2) {
            this.f58765a = sb2;
        }

        @Override // cj0.h
        public void a(t tVar, int i11) {
            if (tVar instanceof m) {
                m mVar = (m) tVar;
                t tVarH = tVar.H();
                if (mVar.f58761d.i()) {
                    return;
                }
                if (((tVarH instanceof z) || ((tVarH instanceof m) && ((m) tVarH).f58761d.i())) && !z.B0(this.f58765a)) {
                    this.f58765a.append(' ');
                }
            }
        }

        @Override // cj0.h
        public void c(t tVar, int i11) {
            if (tVar instanceof z) {
                m.B0(this.f58765a, (z) tVar);
            } else if (tVar instanceof m) {
                m mVar = (m) tVar;
                if (this.f58765a.length() > 0) {
                    if ((mVar.g1() || mVar.F("br")) && !z.B0(this.f58765a)) {
                        this.f58765a.append(' ');
                    }
                }
            }
        }
    }

    public m(org.jsoup.parser.s sVar, String str, org.jsoup.nodes.b bVar) {
        zi0.b.i(sVar);
        this.f58762e = f58758h;
        this.f58763f = bVar;
        this.f58761d = sVar;
        if (aj0.t.j(str)) {
            return;
        }
        g0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void B0(StringBuilder sb2, z zVar) {
        String strY0 = zVar.y0();
        if (m1(zVar.f58779a) || (zVar instanceof c)) {
            sb2.append(strY0);
        } else {
            aj0.t.d(sb2, strY0, z.B0(sb2));
        }
    }

    private static String B1(Stream<t> stream) {
        return (String) stream.map(new Function() { // from class: org.jsoup.nodes.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return m.s0((t) obj);
            }
        }).collect(aj0.t.s(""));
    }

    private <T> List<T> R0(final Class<T> cls) {
        Stream<t> stream = this.f58762e.stream();
        Objects.requireNonNull(cls);
        return (List) stream.filter(new Predicate() { // from class: org.jsoup.nodes.i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance((t) obj);
            }
        }).map(new Function() { // from class: org.jsoup.nodes.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return cls.cast((t) obj);
            }
        }).collect(Collectors.collectingAndThen(Collectors.toList(), new Function() { // from class: org.jsoup.nodes.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Collections.unmodifiableList((List) obj);
            }
        }));
    }

    private static <E extends m> int d1(m mVar, List<E> list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (list.get(i11) == mVar) {
                return i11;
            }
        }
        return 0;
    }

    private void k1(StringBuilder sb2) {
        for (int i11 = 0; i11 < n(); i11++) {
            t tVar = this.f58762e.get(i11);
            if (tVar instanceof z) {
                B0(sb2, (z) tVar);
            } else if (tVar.F("br") && !z.B0(sb2)) {
                sb2.append(" ");
            }
        }
    }

    static boolean m1(t tVar) {
        if (tVar instanceof m) {
            m mVarT = (m) tVar;
            int i11 = 0;
            while (!mVarT.f58761d.n()) {
                mVarT = mVarT.T();
                i11++;
                if (i11 >= 6 || mVarT == null) {
                }
            }
            return true;
        }
        return false;
    }

    private String o1(f.a.EnumC0907a enumC0907a) {
        return enumC0907a == f.a.EnumC0907a.xml ? aj0.f.c(v1()) : v1();
    }

    static String p1(m mVar, String str) {
        while (mVar != null) {
            org.jsoup.nodes.b bVar = mVar.f58763f;
            if (bVar != null && bVar.r(str)) {
                return mVar.f58763f.o(str);
            }
            mVar = mVar.T();
        }
        return null;
    }

    public static /* synthetic */ String s0(t tVar) {
        return tVar instanceof z ? ((z) tVar).y0() : tVar.F("br") ? "\n" : "";
    }

    public static /* synthetic */ void t0(StringBuilder sb2, t tVar, int i11) {
        if (tVar instanceof e) {
            sb2.append(((e) tVar).y0());
        } else if (tVar instanceof d) {
            sb2.append(((d) tVar).y0());
        } else if (tVar instanceof c) {
            sb2.append(((c) tVar).y0());
        }
    }

    private void t1(List<m> list) {
        Map<String, Object> mapP = i().P();
        mapP.put("jsoup.childEls", new WeakReference(list));
        mapP.put("jsoup.childElsMod", Integer.valueOf(this.f58762e.a()));
    }

    public String A1() {
        return B1(K());
    }

    @Override // org.jsoup.nodes.t
    protected boolean C() {
        return this.f58763f != null;
    }

    public m E0(t tVar) {
        return (m) super.l(tVar);
    }

    List<m> F0() {
        List<m> list;
        Integer num;
        org.jsoup.nodes.b bVar = this.f58763f;
        if (bVar != null && bVar.v()) {
            Map<String, Object> mapP = this.f58763f.P();
            WeakReference weakReference = (WeakReference) mapP.get("jsoup.childEls");
            if (weakReference != null && (list = (List) weakReference.get()) != null && (num = (Integer) mapP.get("jsoup.childElsMod")) != null && num.intValue() == this.f58762e.a()) {
                return list;
            }
        }
        return null;
    }

    List<m> G0() {
        List<m> listF0;
        if (n() == 0) {
            return f58757g;
        }
        synchronized (this.f58762e) {
            try {
                listF0 = F0();
                if (listF0 == null) {
                    listF0 = R0(m.class);
                    t1(listF0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listF0;
    }

    public int H0() {
        if (n() == 0) {
            return 0;
        }
        return G0().size();
    }

    public m I0() {
        if (this.f58763f != null) {
            super.p();
            if (this.f58763f.f58736a == 0) {
                this.f58763f = null;
            }
        }
        return this;
    }

    @Override // org.jsoup.nodes.t
    public String J() {
        return this.f58761d.b();
    }

    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public m q() {
        return (m) super.q();
    }

    public String K0() {
        final StringBuilder sbE = aj0.t.e();
        y1(new cj0.h() { // from class: org.jsoup.nodes.l
            @Override // cj0.h
            public final void c(t tVar, int i11) {
                m.t0(sbE, tVar, i11);
            }
        });
        return aj0.t.v(sbE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public m r(t tVar) {
        m mVar = (m) super.r(tVar);
        a aVar = new a(this.f58762e.size());
        mVar.f58762e = aVar;
        aVar.addAll(this.f58762e);
        org.jsoup.nodes.b bVar = this.f58763f;
        if (bVar != null) {
            org.jsoup.nodes.b bVarClone = bVar.clone();
            mVar.f58763f = bVarClone;
            bVarClone.Q("jsoup.childEls", null);
        }
        return mVar;
    }

    @Override // org.jsoup.nodes.t
    public String M() {
        return z1();
    }

    public boolean M0(String str, String str2) {
        return this.f58761d.m().equals(str) && this.f58761d.l().equals(str2);
    }

    @Override // org.jsoup.nodes.t
    public String N() {
        return this.f58761d.m();
    }

    public int N0() {
        if (T() == null) {
            return 0;
        }
        return d1(this, T().G0());
    }

    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public m v() {
        int size = this.f58762e.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f58762e.get(i11).f58779a = null;
        }
        this.f58762e.clear();
        return this;
    }

    @Override // org.jsoup.nodes.t
    void Q(aj0.g gVar, f.a aVar) {
        String strO1 = o1(aVar.m());
        gVar.a('<').b(strO1);
        org.jsoup.nodes.b bVar = this.f58763f;
        if (bVar != null) {
            bVar.x(gVar, aVar);
        }
        if (!this.f58762e.isEmpty()) {
            gVar.a('>');
            return;
        }
        boolean z11 = aVar.m() == f.a.EnumC0907a.xml || !this.f58761d.l().equals("http://www.w3.org/1999/xhtml");
        if (z11 && (this.f58761d.c(org.jsoup.parser.s.f58948j) || (this.f58761d.j() && (this.f58761d.e() || this.f58761d.k())))) {
            gVar.b(" />");
        } else if (z11 || !this.f58761d.e()) {
            gVar.b("></").b(strO1).a('>');
        } else {
            gVar.a('>');
        }
    }

    public y Q0() {
        return y.b(this, false);
    }

    public m S0() {
        int size = this.f58762e.size();
        for (int i11 = 0; i11 < size; i11++) {
            t tVar = this.f58762e.get(i11);
            if (tVar instanceof m) {
                return (m) tVar;
            }
        }
        return null;
    }

    public m U0() {
        return T() != null ? T().S0() : this;
    }

    public cj0.d V0(String str) {
        zi0.b.g(str);
        return org.jsoup.select.a.a(new d.n0(aj0.f.b(str)), this);
    }

    public boolean Y0(String str) {
        String str2;
        org.jsoup.nodes.b bVar = this.f58763f;
        if (bVar == null) {
            return false;
        }
        String strP = bVar.p("class");
        int length = strP.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strP);
            }
            int i11 = 0;
            boolean z11 = false;
            int i12 = 0;
            while (i11 < length) {
                if (!Character.isWhitespace(strP.charAt(i11))) {
                    str2 = str;
                    if (!z11) {
                        i12 = i11;
                        z11 = true;
                    }
                } else if (z11) {
                    if (i11 - i12 == length2) {
                        str2 = str;
                        if (strP.regionMatches(true, i12, str2, 0, length2)) {
                            return true;
                        }
                    } else {
                        str2 = str;
                    }
                    z11 = false;
                } else {
                    str2 = str;
                }
                i11++;
                str = str2;
            }
            String str3 = str;
            if (z11 && length - i12 == length2) {
                return strP.regionMatches(true, i12, str3, 0, length2);
            }
        }
        return false;
    }

    boolean Z0() {
        return this.f58762e.f58764a;
    }

    public <T extends Appendable> T a1(T t11) {
        t tVarX = x();
        if (tVarX != null) {
            w wVarI = w.i(tVarX, aj0.g.d(t11));
            while (tVarX != null) {
                wVarI.b(tVarX);
                tVarX = tVarX.H();
            }
        }
        return t11;
    }

    public String b1() {
        StringBuilder sbE = aj0.t.e();
        a1(sbE);
        String strV = aj0.t.v(sbE);
        return v.a(this).l() ? strV.trim() : strV;
    }

    public String c1() {
        org.jsoup.nodes.b bVar = this.f58763f;
        return bVar != null ? bVar.p("id") : "";
    }

    public m e1(int i11, Collection<? extends t> collection) {
        zi0.b.j(collection, "Children collection to be inserted must not be null.");
        int iN = n();
        if (i11 < 0) {
            i11 += iN + 1;
        }
        zi0.b.d(i11 >= 0 && i11 <= iN, "Insert position out of bounds.");
        b(i11, (t[]) collection.toArray(new t[0]));
        return this;
    }

    void f1() {
        this.f58762e.f58764a = false;
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super m> consumer) {
        stream().forEach(consumer);
    }

    public boolean g1() {
        return this.f58761d.d();
    }

    public m h1() {
        for (int size = this.f58762e.size() - 1; size >= 0; size--) {
            t tVar = this.f58762e.get(size);
            if (tVar instanceof m) {
                return (m) tVar;
            }
        }
        return null;
    }

    @Override // org.jsoup.nodes.t
    public org.jsoup.nodes.b i() {
        if (this.f58763f == null) {
            this.f58763f = new org.jsoup.nodes.b();
        }
        return this.f58763f;
    }

    void i1(aj0.g gVar, f.a aVar) {
        if (this.f58762e.isEmpty()) {
            return;
        }
        gVar.b("</").b(o1(aVar.m())).a('>');
    }

    @Override // java.lang.Iterable
    public Iterator<m> iterator() {
        return new u(this, m.class);
    }

    @Override // org.jsoup.nodes.t
    public String j() {
        String strP1 = p1(this, f58760j);
        return strP1 != null ? strP1 : "";
    }

    public String j1() {
        StringBuilder sbE = aj0.t.e();
        k1(sbE);
        return aj0.t.v(sbE).trim();
    }

    @Override // org.jsoup.nodes.t
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public final m T() {
        return this.f58779a;
    }

    @Override // org.jsoup.nodes.t
    public int n() {
        return this.f58762e.size();
    }

    void n1() {
        int size = this.f58762e.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f58762e.get(i11).k0(i11);
        }
        this.f58762e.f58764a = true;
    }

    public cj0.d q1(String str) {
        return Selector.b(str, this);
    }

    public m r1() {
        String strJ = j();
        if (strJ.isEmpty()) {
            strJ = null;
        }
        org.jsoup.parser.s sVar = this.f58761d;
        org.jsoup.nodes.b bVar = this.f58763f;
        return new m(sVar, strJ, bVar != null ? bVar.clone() : null);
    }

    public cj0.d s1() {
        if (this.f58779a == null) {
            return new cj0.d(0);
        }
        List<m> listG0 = T().G0();
        cj0.d dVar = new cj0.d(listG0.size() - 1);
        for (m mVar : listG0) {
            if (mVar != this) {
                dVar.add(mVar);
            }
        }
        return dVar;
    }

    public Stream<m> stream() {
        return v.d(this, m.class);
    }

    @Override // org.jsoup.nodes.t
    protected void t(String str) {
        i().G(f58760j, str);
    }

    public org.jsoup.parser.s u1() {
        return this.f58761d;
    }

    public String v1() {
        return this.f58761d.b();
    }

    @Override // org.jsoup.nodes.t
    protected List<t> w() {
        if (this.f58762e == f58758h) {
            this.f58762e = new a(4);
        }
        return this.f58762e;
    }

    public m w0(t tVar) {
        zi0.b.i(tVar);
        c0(tVar);
        w();
        this.f58762e.add(tVar);
        tVar.k0(this.f58762e.size() - 1);
        return this;
    }

    public String w1() {
        StringBuilder sbE = aj0.t.e();
        new b(sbE).b(this);
        return aj0.t.v(sbE).trim();
    }

    public m x0(Collection<? extends t> collection) {
        e1(-1, collection);
        return this;
    }

    public List<z> x1() {
        return R0(z.class);
    }

    public m y0(String str) {
        return z0(str, this.f58761d.l());
    }

    public m y1(cj0.h hVar) {
        return (m) super.q0(hVar);
    }

    public m z0(String str, String str2) {
        org.jsoup.parser.r rVarB = v.b(this);
        m mVar = new m(rVarB.o().v(str, str2, rVarB.n()), j());
        w0(mVar);
        return mVar;
    }

    public String z1() {
        return B1(this.f58762e.stream());
    }

    public m(org.jsoup.parser.s sVar, String str) {
        this(sVar, str, null);
    }
}
