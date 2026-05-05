package org.jsoup.parser;

import org.jsoup.nodes.y;

/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f58808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f58809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f58810c;

    /* JADX INFO: compiled from: Token.java */
    static final class b extends c {
        b(String str) {
            t(str);
        }

        @Override // org.jsoup.parser.i0.c
        public String toString() {
            return "<![CDATA[" + u() + "]]>";
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class d extends i0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j0 f58812d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f58813e;

        d() {
            super(j.Comment);
            this.f58812d = new j0();
            this.f58813e = false;
        }

        @Override // org.jsoup.parser.i0
        i0 o() {
            super.o();
            this.f58812d.f();
            this.f58813e = false;
            return this;
        }

        d s(char c11) {
            this.f58812d.a(c11);
            return this;
        }

        d t(String str) {
            this.f58812d.b(str);
            return this;
        }

        public String toString() {
            return "<!--" + u() + "-->";
        }

        String u() {
            return this.f58812d.h();
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class e extends i0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0 f58814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f58815e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final j0 f58816f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final j0 f58817g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f58818h;

        e() {
            super(j.Doctype);
            this.f58814d = new j0();
            this.f58815e = null;
            this.f58816f = new j0();
            this.f58817g = new j0();
            this.f58818h = false;
        }

        @Override // org.jsoup.parser.i0
        i0 o() {
            super.o();
            this.f58814d.f();
            this.f58815e = null;
            this.f58816f.f();
            this.f58817g.f();
            this.f58818h = false;
            return this;
        }

        String s() {
            return this.f58814d.h();
        }

        String t() {
            return this.f58815e;
        }

        public String toString() {
            return "<!doctype " + s() + ">";
        }

        String u() {
            return this.f58816f.h();
        }

        public String v() {
            return this.f58817g.h();
        }

        public boolean w() {
            return this.f58818h;
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class f extends i0 {
        f() {
            super(j.EOF);
        }

        @Override // org.jsoup.parser.i0
        i0 o() {
            super.o();
            return this;
        }

        public String toString() {
            return "";
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class g extends i {
        g(o0 o0Var) {
            super(j.EndTag, o0Var);
        }

        public String toString() {
            return "</" + M() + ">";
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static final class h extends i {
        h(o0 o0Var) {
            super(j.StartTag, o0Var);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.i0.i, org.jsoup.parser.i0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public i o() {
            super.o();
            this.f58822g = null;
            return this;
        }

        public String toString() {
            String str = E() ? "/>" : ">";
            if (!D() || this.f58822g.size() <= 0) {
                return "<" + M() + str;
            }
            return "<" + M() + " " + this.f58822g.toString() + str;
        }
    }

    /* JADX INFO: compiled from: Token.java */
    static abstract class i extends i0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected j0 f58819d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected String f58820e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f58821f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        org.jsoup.nodes.b f58822g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final j0 f58823h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final j0 f58824i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f58825j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final o0 f58826k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final boolean f58827l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f58828m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f58829n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f58830o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f58831p;

        i(j jVar, o0 o0Var) {
            super(jVar);
            this.f58819d = new j0();
            this.f58821f = false;
            this.f58823h = new j0();
            this.f58824i = new j0();
            this.f58825j = false;
            this.f58826k = o0Var;
            this.f58827l = o0Var.f58930m;
        }

        private void A(int i11, int i12) {
            if (this.f58827l) {
                int i13 = this.f58830o;
                if (i13 > -1) {
                    i11 = i13;
                }
                this.f58830o = i11;
                this.f58831p = i12;
            }
        }

        private void K() {
            this.f58823h.f();
            this.f58824i.f();
            this.f58825j = false;
            if (this.f58827l) {
                this.f58831p = -1;
                this.f58830o = -1;
                this.f58829n = -1;
                this.f58828m = -1;
            }
        }

        private void N(String str) {
            if (this.f58827l && n()) {
                o0 o0Var = e().f58826k;
                l lVar = o0Var.f58919b;
                if (!o0Var.f58925h.e()) {
                    str = aj0.f.a(str);
                }
                if (this.f58822g.N(str).a().a()) {
                    return;
                }
                if (!this.f58824i.e()) {
                    int i11 = this.f58829n;
                    this.f58831p = i11;
                    this.f58830o = i11;
                }
                int i12 = this.f58828m;
                y.b bVar = new y.b(i12, lVar.Y1(i12), lVar.d0(this.f58828m));
                int i13 = this.f58829n;
                org.jsoup.nodes.y yVar = new org.jsoup.nodes.y(bVar, new y.b(i13, lVar.Y1(i13), lVar.d0(this.f58829n)));
                int i14 = this.f58830o;
                y.b bVar2 = new y.b(i14, lVar.Y1(i14), lVar.d0(this.f58830o));
                int i15 = this.f58831p;
                this.f58822g.M(str, new y.a(yVar, new org.jsoup.nodes.y(bVar2, new y.b(i15, lVar.Y1(i15), lVar.d0(this.f58831p)))));
            }
        }

        private void z(int i11, int i12) {
            if (this.f58827l) {
                int i13 = this.f58828m;
                if (i13 > -1) {
                    i11 = i13;
                }
                this.f58828m = i11;
                this.f58829n = i12;
            }
        }

        final void B() {
            if (this.f58823h.e()) {
                H();
            }
        }

        final boolean C(String str) {
            org.jsoup.nodes.b bVar = this.f58822g;
            return bVar != null && bVar.t(str);
        }

        final boolean D() {
            return this.f58822g != null;
        }

        final boolean E() {
            return this.f58821f;
        }

        final String F() {
            return this.f58819d.h();
        }

        final i G(String str) {
            this.f58819d.g(str);
            this.f58820e = q.a(this.f58819d.h());
            return this;
        }

        final void H() {
            if (this.f58822g == null) {
                this.f58822g = new org.jsoup.nodes.b();
            }
            if (this.f58823h.e() && this.f58822g.size() < 512) {
                String strTrim = this.f58823h.h().trim();
                if (!strTrim.isEmpty()) {
                    this.f58822g.b(strTrim, this.f58824i.e() ? this.f58824i.h() : this.f58825j ? "" : null);
                    N(strTrim);
                }
            }
            K();
        }

        final String I() {
            String str = this.f58820e;
            zi0.b.b(str == null || str.isEmpty());
            return this.f58820e;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.i0
        /* JADX INFO: renamed from: J */
        public i o() {
            super.o();
            this.f58819d.f();
            this.f58820e = null;
            this.f58821f = false;
            this.f58822g = null;
            K();
            return this;
        }

        final void L() {
            this.f58825j = true;
        }

        final String M() {
            String strH = this.f58819d.h();
            return strH.isEmpty() ? "[unset]" : strH;
        }

        final void s(char c11, int i11, int i12) {
            this.f58823h.a(c11);
            z(i11, i12);
        }

        final void t(String str, int i11, int i12) {
            this.f58823h.b(str.replace((char) 0, (char) 65533));
            z(i11, i12);
        }

        final void u(char c11, int i11, int i12) {
            this.f58824i.a(c11);
            A(i11, i12);
        }

        final void v(String str, int i11, int i12) {
            this.f58824i.b(str);
            A(i11, i12);
        }

        final void w(int[] iArr, int i11, int i12) {
            for (int i13 : iArr) {
                this.f58824i.c(i13);
            }
            A(i11, i12);
        }

        final void x(char c11) {
            y(String.valueOf(c11));
        }

        final void y(String str) {
            this.f58819d.b(str.replace((char) 0, (char) 65533));
            this.f58820e = q.a(this.f58819d.h());
        }
    }

    /* JADX INFO: compiled from: Token.java */
    public enum j {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        XmlDecl,
        EOF
    }

    /* JADX INFO: compiled from: Token.java */
    static final class k extends i {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f58832q;

        public k(o0 o0Var) {
            super(j.XmlDecl, o0Var);
            this.f58832q = true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.i0.i, org.jsoup.parser.i0
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public k o() {
            super.o();
            this.f58832q = true;
            return this;
        }

        public String toString() {
            boolean z11 = this.f58832q;
            String str = z11 ? "<!" : "<?";
            String str2 = z11 ? ">" : "?>";
            if (!D() || this.f58822g.size() <= 0) {
                return str + M() + str2;
            }
            return str + M() + " " + this.f58822g.toString() + str2;
        }
    }

    final c a() {
        return (c) this;
    }

    final d b() {
        return (d) this;
    }

    final e c() {
        return (e) this;
    }

    final g d() {
        return (g) this;
    }

    final h e() {
        return (h) this;
    }

    int f() {
        return this.f58810c;
    }

    void g(int i11) {
        this.f58810c = i11;
    }

    final boolean h() {
        return this instanceof b;
    }

    final boolean i() {
        return this.f58808a == j.Character;
    }

    final boolean j() {
        return this.f58808a == j.Comment;
    }

    final boolean k() {
        return this.f58808a == j.Doctype;
    }

    final boolean l() {
        return this.f58808a == j.EOF;
    }

    final boolean m() {
        return this.f58808a == j.EndTag;
    }

    final boolean n() {
        return this.f58808a == j.StartTag;
    }

    i0 o() {
        this.f58809b = -1;
        this.f58810c = -1;
        return this;
    }

    int p() {
        return this.f58809b;
    }

    void q(int i11) {
        this.f58809b = i11;
    }

    String r() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: compiled from: Token.java */
    static class c extends i0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0 f58811d;

        c() {
            super(j.Character);
            this.f58811d = new j0();
        }

        @Override // org.jsoup.parser.i0
        i0 o() {
            super.o();
            this.f58811d.f();
            return this;
        }

        c s(String str) {
            this.f58811d.b(str);
            return this;
        }

        c t(String str) {
            this.f58811d.g(str);
            return this;
        }

        public String toString() {
            return u();
        }

        String u() {
            return this.f58811d.h();
        }

        c(c cVar) {
            super(j.Character);
            j0 j0Var = new j0();
            this.f58811d = j0Var;
            this.f58809b = cVar.f58809b;
            this.f58810c = cVar.f58810c;
            j0Var.g(cVar.f58811d.h());
        }
    }

    private i0(j jVar) {
        this.f58810c = -1;
        this.f58808a = jVar;
    }
}
