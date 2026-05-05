package org.jsoup.select;

import java.util.Iterator;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.jsoup.nodes.m;
import org.jsoup.nodes.t;

/* JADX INFO: compiled from: Evaluator.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class a extends d {
        @Override // org.jsoup.select.d
        protected int e() {
            return 10;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class a0 extends d0 {
        public a0() {
            super(0, 1);
        }

        @Override // org.jsoup.select.d.q
        public String toString() {
            return ":last-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58962a;

        public b(String str) {
            this.f58962a = str;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 2;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.B(this.f58962a);
        }

        public String toString() {
            return String.format("[%s]", this.f58962a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class b0 extends q {
        public b0(int i11, int i12) {
            super(i11, i12);
        }

        @Override // org.jsoup.select.d.q
        protected int k(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.N0() + 1;
        }

        @Override // org.jsoup.select.d.q
        protected String l() {
            return "nth-child";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f58963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f58964b;

        public c(String str, String str2) {
            this(str, str2, true);
        }

        public c(String str, String str2, boolean z11) {
            zi0.b.g(str);
            zi0.b.g(str2);
            this.f58963a = aj0.f.b(str);
            boolean z12 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z12 ? str2.substring(1, str2.length() - 1) : str2;
            if (z11 || !z12) {
                this.f58964b = aj0.f.b(str2);
            } else {
                this.f58964b = aj0.f.a(str2);
            }
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class c0 extends q {
        public c0(int i11, int i12) {
            super(i11, i12);
        }

        @Override // org.jsoup.select.d.q
        protected int k(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            if (mVar2.T() == null) {
                return 0;
            }
            return mVar2.T().H0() - mVar2.N0();
        }

        @Override // org.jsoup.select.d.q
        protected String l() {
            return "nth-last-child";
        }
    }

    /* JADX INFO: renamed from: org.jsoup.select.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Evaluator.java */
    public static final class C0910d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58965a;

        public C0910d(String str) {
            zi0.b.i(str);
            this.f58965a = aj0.f.a(str);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 6;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            Iterator<org.jsoup.nodes.a> it = mVar2.i().i().iterator();
            while (it.hasNext()) {
                if (aj0.f.a(it.next().getKey()).startsWith(this.f58965a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.f58965a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static class d0 extends q {
        public d0(int i11, int i12) {
            super(i11, i12);
        }

        @Override // org.jsoup.select.d.q
        protected int k(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            int i11 = 0;
            if (mVar2.T() == null) {
                return 0;
            }
            for (org.jsoup.nodes.m mVarG = mVar2; mVarG != null; mVarG = mVarG.G()) {
                if (mVarG.N().equals(mVar2.N())) {
                    i11++;
                }
            }
            return i11;
        }

        @Override // org.jsoup.select.d.q
        protected String l() {
            return "nth-last-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class e extends c {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 3;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.B(this.f58963a) && this.f58964b.equalsIgnoreCase(mVar2.c(this.f58963a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.f58963a, this.f58964b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static class e0 extends q {
        public e0(int i11, int i12) {
            super(i11, i12);
        }

        @Override // org.jsoup.select.d.q
        protected int k(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            org.jsoup.nodes.m mVarT = mVar2.T();
            if (mVarT == null) {
                return 0;
            }
            int iN = mVarT.n();
            int i11 = 0;
            for (int i12 = 0; i12 < iN; i12++) {
                org.jsoup.nodes.t tVarM = mVarT.m(i12);
                if (tVarM.N().equals(mVar2.N())) {
                    i11++;
                }
                if (tVarM == mVar2) {
                    return i11;
                }
            }
            return i11;
        }

        @Override // org.jsoup.select.d.q
        protected String l() {
            return "nth-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class f extends c {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 6;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.B(this.f58963a) && aj0.f.a(mVar2.c(this.f58963a)).contains(this.f58964b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.f58963a, this.f58964b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class f0 extends d {
        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            org.jsoup.nodes.m mVarT = mVar2.T();
            return (mVarT == null || (mVarT instanceof org.jsoup.nodes.f) || !mVar2.s1().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class g extends c {
        public g(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 4;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.B(this.f58963a) && aj0.f.a(mVar2.c(this.f58963a)).endsWith(this.f58964b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.f58963a, this.f58964b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class g0 extends d {
        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            org.jsoup.nodes.m mVarT = mVar2.T();
            if (mVarT != null && !(mVarT instanceof org.jsoup.nodes.f)) {
                int i11 = 0;
                for (org.jsoup.nodes.m mVarS0 = mVarT.S0(); mVarS0 != null; mVarS0 = mVarS0.G()) {
                    if (mVarS0.N().equals(mVar2.N())) {
                        i11++;
                    }
                    if (i11 > 1) {
                        break;
                    }
                }
                if (i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class h extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f58966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Pattern f58967b;

        public h(String str, Pattern pattern) {
            this.f58966a = aj0.f.b(str);
            this.f58967b = pattern;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.B(this.f58966a) && this.f58967b.matcher(mVar2.c(this.f58966a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.f58966a, this.f58967b.toString());
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class h0 extends d {
        @Override // org.jsoup.select.d
        protected int e() {
            return 1;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            if (mVar instanceof org.jsoup.nodes.f) {
                mVar = mVar.S0();
            }
            return mVar2 == mVar;
        }

        public String toString() {
            return ":root";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class i extends c {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 3;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return !this.f58964b.equalsIgnoreCase(mVar2.c(this.f58963a));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.f58963a, this.f58964b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    @Deprecated
    public static final class i0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static boolean f58968a = false;

        public i0() {
            if (f58968a) {
                return;
            }
            f58968a = true;
            System.err.println("WARNING: :matchText selector is deprecated and will be removed in a future version. Use Element#selectNodes(String, Class) with selector ::textnode and class TextNode instead.");
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return -1;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            if (mVar2 instanceof org.jsoup.nodes.x) {
                return true;
            }
            for (org.jsoup.nodes.z zVar : mVar2.x1()) {
                org.jsoup.nodes.x xVar = new org.jsoup.nodes.x(org.jsoup.parser.s.r(mVar2.v1(), mVar2.u1().l(), org.jsoup.parser.q.f58934d), mVar2.j(), mVar2.i());
                zVar.f0(xVar);
                xVar.w0(zVar);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class j extends c {
        public j(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 4;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.B(this.f58963a) && aj0.f.a(mVar2.c(this.f58963a)).startsWith(this.f58964b);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.f58963a, this.f58964b);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class j0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f58969a;

        public j0(Pattern pattern) {
            this.f58969a = pattern;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return this.f58969a.matcher(mVar2.w1()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f58969a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class k extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58970a;

        public k(String str) {
            this.f58970a = str;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.Y0(this.f58970a);
        }

        public String toString() {
            return String.format(".%s", this.f58970a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class k0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f58971a;

        public k0(Pattern pattern) {
            this.f58971a = pattern;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 7;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return this.f58971a.matcher(mVar2.j1()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.f58971a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class l extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58972a;

        public l(String str) {
            this.f58972a = aj0.f.a(str);
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return aj0.f.a(mVar2.K0()).contains(this.f58972a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.f58972a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class l0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f58973a;

        public l0(Pattern pattern) {
            this.f58973a = pattern;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 7;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return this.f58973a.matcher(mVar2.z1()).find();
        }

        public String toString() {
            return String.format(":matchesWholeOwnText(%s)", this.f58973a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class m extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58974a;

        public m(String str) {
            this.f58974a = aj0.f.a(aj0.t.t(str));
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return aj0.f.a(mVar2.j1()).contains(this.f58974a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.f58974a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class m0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Pattern f58975a;

        public m0(Pattern pattern) {
            this.f58975a = pattern;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 8;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return this.f58975a.matcher(mVar2.A1()).find();
        }

        public String toString() {
            return String.format(":matchesWholeText(%s)", this.f58975a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class n extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58976a;

        public n(String str) {
            this.f58976a = aj0.f.a(aj0.t.t(str));
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 10;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return aj0.f.a(mVar2.w1()).contains(this.f58976a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.f58976a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class n0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58977a;

        public n0(String str) {
            this.f58977a = str;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 1;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.F(this.f58977a);
        }

        public String toString() {
            return String.format("%s", this.f58977a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class o extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58978a;

        public o(String str) {
            this.f58978a = str;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.z1().contains(this.f58978a);
        }

        public String toString() {
            return String.format(":containsWholeOwnText(%s)", this.f58978a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class o0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58979a;

        public o0(String str) {
            this.f58979a = str;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.N().endsWith(this.f58979a);
        }

        public String toString() {
            return String.format("*|%s", this.f58979a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class p extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58980a;

        public p(String str) {
            this.f58980a = str;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 10;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.A1().contains(this.f58980a);
        }

        public String toString() {
            return String.format(":containsWholeText(%s)", this.f58980a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class p0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58981a;

        public p0(String str) {
            this.f58981a = str;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.N().startsWith(this.f58981a);
        }

        public String toString() {
            return String.format("%s|*", this.f58981a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class q extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final int f58982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f58983b;

        public q(int i11, int i12) {
            this.f58982a = i11;
            this.f58983b = i12;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            org.jsoup.nodes.m mVarT = mVar2.T();
            if (mVarT != null && !(mVarT instanceof org.jsoup.nodes.f)) {
                int iK = k(mVar, mVar2);
                int i11 = this.f58982a;
                if (i11 == 0) {
                    return iK == this.f58983b;
                }
                int i12 = this.f58983b;
                if ((iK - i12) * i11 >= 0 && (iK - i12) % i11 == 0) {
                    return true;
                }
            }
            return false;
        }

        protected abstract int k(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2);

        protected abstract String l();

        public String toString() {
            return String.format(this.f58982a == 0 ? ":%s(%3$d)" : this.f58983b == 0 ? ":%s(%2$dn)" : ":%s(%2$dn%3$+d)", l(), Integer.valueOf(this.f58982a), Integer.valueOf(this.f58983b));
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class r extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58984a;

        public r(String str) {
            this.f58984a = str;
        }

        @Override // org.jsoup.select.d
        protected int e() {
            return 2;
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return this.f58984a.equals(mVar2.c1());
        }

        public String toString() {
            return String.format("#%s", this.f58984a);
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class s extends t {
        public s(int i11) {
            super(i11);
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.N0() == this.f58985a;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.f58985a));
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static abstract class t extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f58985a;

        public t(int i11) {
            this.f58985a = i11;
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class u extends t {
        public u(int i11) {
            super(i11);
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar2.N0() > this.f58985a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.f58985a));
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class v extends t {
        public v(int i11) {
            super(i11);
        }

        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            return mVar != mVar2 && mVar2.N0() < this.f58985a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.f58985a));
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class w extends d {
        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            for (org.jsoup.nodes.t tVarX = mVar2.x(); tVarX != null; tVarX = tVarX.H()) {
                if (tVarX instanceof org.jsoup.nodes.z) {
                    if (!((org.jsoup.nodes.z) tVarX).z0()) {
                        return false;
                    }
                } else if (!(tVarX instanceof org.jsoup.nodes.d) && !(tVarX instanceof org.jsoup.nodes.g)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class x extends d {
        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            org.jsoup.nodes.m mVarT = mVar2.T();
            return (mVarT == null || (mVarT instanceof org.jsoup.nodes.f) || mVar2 != mVarT.S0()) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class y extends e0 {
        public y() {
            super(0, 1);
        }

        @Override // org.jsoup.select.d.q
        public String toString() {
            return ":first-of-type";
        }
    }

    /* JADX INFO: compiled from: Evaluator.java */
    public static final class z extends d {
        @Override // org.jsoup.select.d
        public boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
            org.jsoup.nodes.m mVarT = mVar2.T();
            return (mVarT == null || (mVarT instanceof org.jsoup.nodes.f) || mVar2 != mVarT.h1()) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    protected d() {
    }

    Predicate<org.jsoup.nodes.t> c(final org.jsoup.nodes.m mVar) {
        return new Predicate() { // from class: cj0.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f13070a.h(mVar, (t) obj);
            }
        };
    }

    public Predicate<org.jsoup.nodes.m> d(final org.jsoup.nodes.m mVar) {
        return new Predicate() { // from class: cj0.f
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f13072a.f(mVar, (m) obj);
            }
        };
    }

    protected int e() {
        return 5;
    }

    public abstract boolean f(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2);

    boolean g(org.jsoup.nodes.m mVar, org.jsoup.nodes.s sVar) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean h(org.jsoup.nodes.m mVar, org.jsoup.nodes.t tVar) {
        if (tVar instanceof org.jsoup.nodes.m) {
            return f(mVar, (org.jsoup.nodes.m) tVar);
        }
        if ((tVar instanceof org.jsoup.nodes.s) && j()) {
            return g(mVar, (org.jsoup.nodes.s) tVar);
        }
        return false;
    }

    boolean j() {
        return false;
    }

    protected void i() {
    }
}
