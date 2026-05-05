package org.jsoup.nodes;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.nio.charset.Charset;
import org.jsoup.nodes.o;
import org.jsoup.select.d;

/* JADX INFO: compiled from: Document.java */
/* JADX INFO: loaded from: classes6.dex */
public class f extends m {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final org.jsoup.select.d f58742o = new d.n0(OTUXParamsKeys.OT_UX_TITLE);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f58743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private org.jsoup.parser.r f58744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f58745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f58746n;

    /* JADX INFO: compiled from: Document.java */
    public static class a implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.c f58747a = o.c.base;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Charset f58748b = zi0.a.f93430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f58749c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f58750d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f58751e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f58752f = 30;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private EnumC0907a f58753g = EnumC0907a.html;

        /* JADX INFO: renamed from: org.jsoup.nodes.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Document.java */
        public enum EnumC0907a {
            html,
            xml
        }

        public Charset a() {
            return this.f58748b;
        }

        public a b(String str) {
            c(Charset.forName(str));
            return this;
        }

        public a c(Charset charset) {
            this.f58748b = charset;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a clone() {
            try {
                a aVar = (a) super.clone();
                aVar.b(this.f58748b.name());
                aVar.f58747a = o.c.valueOf(this.f58747a.name());
                return aVar;
            } catch (CloneNotSupportedException e11) {
                throw new RuntimeException(e11);
            }
        }

        public o.c e() {
            return this.f58747a;
        }

        public int i() {
            return this.f58751e;
        }

        public int j() {
            return this.f58752f;
        }

        public boolean k() {
            return this.f58750d;
        }

        public boolean l() {
            return this.f58749c;
        }

        public EnumC0907a m() {
            return this.f58753g;
        }
    }

    /* JADX INFO: compiled from: Document.java */
    public enum b {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public f(String str, String str2) {
        this(str, str2, org.jsoup.parser.r.e());
    }

    public static f E1(String str) {
        zi0.b.i(str);
        f fVar = new f(str);
        m mVarY0 = fVar.y0("html");
        mVarY0.y0("head");
        mVarY0.y0("body");
        return fVar;
    }

    private m F1() {
        for (m mVarS0 = S0(); mVarS0 != null; mVarS0 = mVarS0.G()) {
            if (mVarS0.F("html")) {
                return mVarS0;
            }
        }
        return y0("html");
    }

    public m C1() {
        m mVarF1 = F1();
        for (m mVarS0 = mVarF1.S0(); mVarS0 != null; mVarS0 = mVarS0.G()) {
            if (mVarS0.F("body") || mVarS0.F("frameset")) {
                return mVarS0;
            }
        }
        return mVarF1.y0("body");
    }

    @Override // org.jsoup.nodes.m, org.jsoup.nodes.t
    /* JADX INFO: renamed from: D1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public f q() {
        f fVar = (f) super.q();
        org.jsoup.nodes.b bVar = this.f58763f;
        if (bVar != null) {
            fVar.f58763f = bVar.clone();
        }
        fVar.f58743k = this.f58743k.clone();
        return fVar;
    }

    public a G1() {
        return this.f58743k;
    }

    public f H1(a aVar) {
        zi0.b.i(aVar);
        this.f58743k = aVar;
        return this;
    }

    public f I1(org.jsoup.parser.r rVar) {
        this.f58744l = rVar;
        return this;
    }

    @Override // org.jsoup.nodes.m, org.jsoup.nodes.t
    public String J() {
        return "#document";
    }

    public org.jsoup.parser.r J1() {
        return this.f58744l;
    }

    public b K1() {
        return this.f58745m;
    }

    public f L1(b bVar) {
        this.f58745m = bVar;
        return this;
    }

    @Override // org.jsoup.nodes.m
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public f r1() {
        f fVar = new f(u1().l(), j(), this.f58744l);
        org.jsoup.nodes.b bVar = this.f58763f;
        if (bVar != null) {
            fVar.f58763f = bVar.clone();
        }
        fVar.f58743k = this.f58743k.clone();
        return fVar;
    }

    @Override // org.jsoup.nodes.t
    public String O() {
        return super.b1();
    }

    private f(String str, String str2, org.jsoup.parser.r rVar) {
        super(new org.jsoup.parser.s("#root", str), str2);
        this.f58743k = new a();
        this.f58745m = b.noQuirks;
        this.f58746n = str2;
        this.f58744l = rVar;
    }

    public f(String str) {
        this("http://www.w3.org/1999/xhtml", str);
    }
}
