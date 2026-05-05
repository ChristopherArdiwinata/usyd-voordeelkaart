package com.caverock.androidsvg;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.adjust.sdk.Constants;
import com.caverock.androidsvg.b;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SVG.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f14445g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f0 f14446a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14447b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14448c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f14449d = 96.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.r f14450e = new b.r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, l0> f14451f = new HashMap();

    /* JADX INFO: compiled from: SVG.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14452a;

        static {
            int[] iArr = new int[d1.values().length];
            f14452a = iArr;
            try {
                iArr[d1.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14452a[d1.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14452a[d1.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14452a[d1.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14452a[d1.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14452a[d1.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14452a[d1.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14452a[d1.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14452a[d1.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class a0 extends z {
        a0() {
        }

        @Override // com.caverock.androidsvg.g.z, com.caverock.androidsvg.g.n0
        String o() {
            return "polygon";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class a1 extends y0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        List<p> f14453o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        List<p> f14454p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        List<p> f14455q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        List<p> f14456r;

        a1() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class b0 extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        p f14461o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        p f14462p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14463q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        p f14464r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        p f14465s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        p f14466t;

        b0() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "rect";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface b1 {
    }

    /* JADX INFO: compiled from: SVG.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        p f14467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p f14468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        p f14469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p f14470d;

        c(p pVar, p pVar2, p pVar3, p pVar4) {
            this.f14467a = pVar;
            this.f14468b = pVar2;
            this.f14469c = pVar3;
            this.f14470d = pVar4;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class c1 extends n0 implements x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f14471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b1 f14472d;

        c1(String str) {
            this.f14471c = str;
        }

        @Override // com.caverock.androidsvg.g.x0
        public b1 d() {
            return this.f14472d;
        }

        public String toString() {
            return "TextChild: '" + this.f14471c + "'";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class d extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        p f14473o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        p f14474p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14475q;

        d() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "circle";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    enum d1 {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* JADX INFO: compiled from: SVG.java */
    static class e extends m implements t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f14485p;

        e() {
        }

        @Override // com.caverock.androidsvg.g.m, com.caverock.androidsvg.g.n0
        String o() {
            return "clipPath";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class e0 implements Cloneable {
        f A;
        Boolean B;
        c C;
        String D;
        String E;
        String F;
        Boolean H;
        Boolean L;
        o0 M;
        Float N;
        String Q;
        e W1;
        a X;
        String Y;
        o0 Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f14486a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        o0 f14487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f14488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Float f14489d;

        /* JADX INFO: renamed from: d1, reason: collision with root package name */
        Float f14490d1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        o0 f14491e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Float f14492f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p f14493g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c f14494h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        d f14495i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Float f14496j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        p[] f14497k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        p f14498l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Float f14499m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        f f14500n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        List<String> f14501o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        p f14502p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Integer f14503q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        b f14504r;

        /* JADX INFO: renamed from: s1, reason: collision with root package name */
        o0 f14505s1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        EnumC0235g f14506x;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        Float f14507x1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        h f14508y;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        i f14509y1;

        /* JADX INFO: compiled from: SVG.java */
        public enum a {
            NonZero,
            EvenOdd
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum b {
            Normal,
            Italic,
            Oblique
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum c {
            Butt,
            Round,
            Square
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum d {
            Miter,
            Round,
            Bevel
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum e {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum f {
            Start,
            Middle,
            End
        }

        /* JADX INFO: renamed from: com.caverock.androidsvg.g$e0$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SVG.java */
        public enum EnumC0235g {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum h {
            LTR,
            RTL
        }

        /* JADX INFO: compiled from: SVG.java */
        public enum i {
            None,
            NonScalingStroke
        }

        e0() {
        }

        static e0 a() {
            e0 e0Var = new e0();
            e0Var.f14486a = -1L;
            f fVar = f.f14515b;
            e0Var.f14487b = fVar;
            a aVar = a.NonZero;
            e0Var.f14488c = aVar;
            Float fValueOf = Float.valueOf(1.0f);
            e0Var.f14489d = fValueOf;
            e0Var.f14491e = null;
            e0Var.f14492f = fValueOf;
            e0Var.f14493g = new p(1.0f);
            e0Var.f14494h = c.Butt;
            e0Var.f14495i = d.Miter;
            e0Var.f14496j = Float.valueOf(4.0f);
            e0Var.f14497k = null;
            e0Var.f14498l = new p(0.0f);
            e0Var.f14499m = fValueOf;
            e0Var.f14500n = fVar;
            e0Var.f14501o = null;
            e0Var.f14502p = new p(12.0f, d1.pt);
            e0Var.f14503q = Integer.valueOf(Constants.MINIMAL_ERROR_STATUS_CODE);
            e0Var.f14504r = b.Normal;
            e0Var.f14506x = EnumC0235g.None;
            e0Var.f14508y = h.LTR;
            e0Var.A = f.Start;
            Boolean bool = Boolean.TRUE;
            e0Var.B = bool;
            e0Var.C = null;
            e0Var.D = null;
            e0Var.E = null;
            e0Var.F = null;
            e0Var.H = bool;
            e0Var.L = bool;
            e0Var.M = fVar;
            e0Var.N = fValueOf;
            e0Var.Q = null;
            e0Var.X = aVar;
            e0Var.Y = null;
            e0Var.Z = null;
            e0Var.f14490d1 = fValueOf;
            e0Var.f14505s1 = null;
            e0Var.f14507x1 = fValueOf;
            e0Var.f14509y1 = i.None;
            e0Var.W1 = e.auto;
            return e0Var;
        }

        void b(boolean z11) {
            Float fValueOf = Float.valueOf(1.0f);
            Boolean bool = Boolean.TRUE;
            this.H = bool;
            if (!z11) {
                bool = Boolean.FALSE;
            }
            this.B = bool;
            this.C = null;
            this.Q = null;
            this.f14499m = fValueOf;
            this.M = f.f14515b;
            this.N = fValueOf;
            this.Y = null;
            this.Z = null;
            this.f14490d1 = fValueOf;
            this.f14505s1 = null;
            this.f14507x1 = fValueOf;
            this.f14509y1 = i.None;
        }

        protected Object clone() throws CloneNotSupportedException {
            e0 e0Var = (e0) super.clone();
            p[] pVarArr = this.f14497k;
            if (pVarArr != null) {
                e0Var.f14497k = (p[]) pVarArr.clone();
            }
            return e0Var;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class e1 extends m {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f14510p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14511q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        p f14512r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        p f14513s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        p f14514t;

        e1() {
        }

        @Override // com.caverock.androidsvg.g.m, com.caverock.androidsvg.g.n0
        String o() {
            return "use";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class f extends o0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f14515b = new f(-16777216);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final f f14516c = new f(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14517a;

        f(int i11) {
            this.f14517a = i11;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f14517a));
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class f0 extends r0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14518q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        p f14519r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        p f14520s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        p f14521t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public String f14522u;

        f0() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "svg";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class f1 extends r0 implements t {
        f1() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "view";
        }
    }

    /* JADX INFO: renamed from: com.caverock.androidsvg.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SVG.java */
    static class C0236g extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static C0236g f14523a = new C0236g();

        private C0236g() {
        }

        static C0236g a() {
            return f14523a;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface g0 {
        Set<String> a();

        String b();

        void c(Set<String> set);

        void e(Set<String> set);

        Set<String> g();

        void h(Set<String> set);

        void j(Set<String> set);

        void k(String str);

        Set<String> m();

        Set<String> n();
    }

    /* JADX INFO: compiled from: SVG.java */
    static class h extends m implements t {
        h() {
        }

        @Override // com.caverock.androidsvg.g.m, com.caverock.androidsvg.g.n0
        String o() {
            return "defs";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class h0 extends k0 implements j0, g0 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        List<n0> f14524i = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Set<String> f14525j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        String f14526k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Set<String> f14527l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Set<String> f14528m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Set<String> f14529n = null;

        h0() {
        }

        @Override // com.caverock.androidsvg.g.g0
        public Set<String> a() {
            return null;
        }

        @Override // com.caverock.androidsvg.g.g0
        public String b() {
            return this.f14526k;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void c(Set<String> set) {
            this.f14529n = set;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void e(Set<String> set) {
            this.f14525j = set;
        }

        @Override // com.caverock.androidsvg.g.j0
        public List<n0> f() {
            return this.f14524i;
        }

        @Override // com.caverock.androidsvg.g.g0
        public Set<String> g() {
            return this.f14525j;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void h(Set<String> set) {
            this.f14527l = set;
        }

        @Override // com.caverock.androidsvg.g.j0
        public void i(n0 n0Var) throws SVGParseException {
            this.f14524i.add(n0Var);
        }

        @Override // com.caverock.androidsvg.g.g0
        public void j(Set<String> set) {
            this.f14528m = set;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void k(String str) {
            this.f14526k = str;
        }

        @Override // com.caverock.androidsvg.g.g0
        public Set<String> m() {
            return this.f14528m;
        }

        @Override // com.caverock.androidsvg.g.g0
        public Set<String> n() {
            return this.f14529n;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class i extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        p f14530o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        p f14531p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14532q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        p f14533r;

        i() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "ellipse";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class i0 extends k0 implements g0 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Set<String> f14534i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f14535j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Set<String> f14536k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Set<String> f14537l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Set<String> f14538m = null;

        i0() {
        }

        @Override // com.caverock.androidsvg.g.g0
        public Set<String> a() {
            return this.f14536k;
        }

        @Override // com.caverock.androidsvg.g.g0
        public String b() {
            return this.f14535j;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void c(Set<String> set) {
            this.f14538m = set;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void e(Set<String> set) {
            this.f14534i = set;
        }

        @Override // com.caverock.androidsvg.g.g0
        public Set<String> g() {
            return this.f14534i;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void h(Set<String> set) {
            this.f14536k = set;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void j(Set<String> set) {
            this.f14537l = set;
        }

        @Override // com.caverock.androidsvg.g.g0
        public void k(String str) {
            this.f14535j = str;
        }

        @Override // com.caverock.androidsvg.g.g0
        public Set<String> m() {
            return this.f14537l;
        }

        @Override // com.caverock.androidsvg.g.g0
        public Set<String> n() {
            return this.f14538m;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class j extends l0 implements j0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List<n0> f14539h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Boolean f14540i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Matrix f14541j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        k f14542k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f14543l;

        j() {
        }

        @Override // com.caverock.androidsvg.g.j0
        public List<n0> f() {
            return this.f14539h;
        }

        @Override // com.caverock.androidsvg.g.j0
        public void i(n0 n0Var) throws SVGParseException {
            if (n0Var instanceof d0) {
                this.f14539h.add(n0Var);
                return;
            }
            throw new SVGParseException("Gradient elements cannot contain " + n0Var + " elements.");
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface j0 {
        List<n0> f();

        void i(n0 n0Var) throws SVGParseException;
    }

    /* JADX INFO: compiled from: SVG.java */
    enum k {
        pad,
        reflect,
        repeat
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class k0 extends l0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        b f14544h = null;

        k0() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class l extends i0 implements n {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Matrix f14545n;

        l() {
        }

        @Override // com.caverock.androidsvg.g.n
        public void l(Matrix matrix) {
            this.f14545n = matrix;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class l0 extends n0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f14546c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Boolean f14547d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e0 f14548e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        e0 f14549f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<String> f14550g = null;

        l0() {
        }

        public String toString() {
            return o();
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class m extends h0 implements n {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Matrix f14551o;

        m() {
        }

        @Override // com.caverock.androidsvg.g.n
        public void l(Matrix matrix) {
            this.f14551o = matrix;
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "group";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class m0 extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        p f14552m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        p f14553n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        p f14554o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        p f14555p;

        m0() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "linearGradient";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface n {
        void l(Matrix matrix);
    }

    /* JADX INFO: compiled from: SVG.java */
    static class n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f14556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j0 f14557b;

        n0() {
        }

        String o() {
            return "";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class o extends p0 implements n {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f14558p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14559q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        p f14560r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        p f14561s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        p f14562t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Matrix f14563u;

        o() {
        }

        @Override // com.caverock.androidsvg.g.n
        public void l(Matrix matrix) {
            this.f14563u = matrix;
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "image";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class o0 implements Cloneable {
        o0() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class p0 extends h0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        com.caverock.androidsvg.e f14566o = null;

        p0() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class q extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        p f14567o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        p f14568p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14569q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        p f14570r;

        q() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "line";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class q0 extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        p f14571m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        p f14572n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        p f14573o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        p f14574p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14575q;

        q0() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "radialGradient";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class r extends r0 implements t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f14576q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        p f14577r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        p f14578s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        p f14579t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        p f14580u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Float f14581v;

        r() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "marker";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class r0 extends p0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        b f14582p;

        r0() {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class s extends h0 implements t {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f14583o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f14584p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p f14585q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        p f14586r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        p f14587s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        p f14588t;

        s() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "mask";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class s0 extends m {
        s0() {
        }

        @Override // com.caverock.androidsvg.g.m, com.caverock.androidsvg.g.n0
        String o() {
            return "switch";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface t {
    }

    /* JADX INFO: compiled from: SVG.java */
    static class t0 extends r0 implements t {
        t0() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "symbol";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class u extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f14589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        o0 f14590b;

        u(String str, o0 o0Var) {
            this.f14589a = str;
            this.f14590b = o0Var;
        }

        public String toString() {
            return this.f14589a + " " + this.f14590b;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class u0 extends y0 implements x0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f14591o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private b1 f14592p;

        u0() {
        }

        @Override // com.caverock.androidsvg.g.x0
        public b1 d() {
            return this.f14592p;
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "tref";
        }

        public void p(b1 b1Var) {
            this.f14592p = b1Var;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class v extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        w f14593o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Float f14594p;

        v() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "path";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class v0 extends a1 implements x0 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private b1 f14595s;

        v0() {
        }

        @Override // com.caverock.androidsvg.g.x0
        public b1 d() {
            return this.f14595s;
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "tspan";
        }

        public void p(b1 b1Var) {
            this.f14595s = b1Var;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class w implements x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14597b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f14599d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f14596a = new byte[8];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float[] f14598c = new float[16];

        w() {
        }

        private void b(byte b11) {
            int i11 = this.f14597b;
            byte[] bArr = this.f14596a;
            if (i11 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f14596a = bArr2;
            }
            byte[] bArr3 = this.f14596a;
            int i12 = this.f14597b;
            this.f14597b = i12 + 1;
            bArr3[i12] = b11;
        }

        private void g(int i11) {
            float[] fArr = this.f14598c;
            if (fArr.length < this.f14599d + i11) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f14598c = fArr2;
            }
        }

        @Override // com.caverock.androidsvg.g.x
        public void a(float f11, float f12) {
            b((byte) 0);
            g(2);
            float[] fArr = this.f14598c;
            int i11 = this.f14599d;
            int i12 = i11 + 1;
            this.f14599d = i12;
            fArr[i11] = f11;
            this.f14599d = i11 + 2;
            fArr[i12] = f12;
        }

        @Override // com.caverock.androidsvg.g.x
        public void c(float f11, float f12, float f13, float f14, float f15, float f16) {
            b((byte) 2);
            g(6);
            float[] fArr = this.f14598c;
            int i11 = this.f14599d;
            int i12 = i11 + 1;
            this.f14599d = i12;
            fArr[i11] = f11;
            int i13 = i11 + 2;
            this.f14599d = i13;
            fArr[i12] = f12;
            int i14 = i11 + 3;
            this.f14599d = i14;
            fArr[i13] = f13;
            int i15 = i11 + 4;
            this.f14599d = i15;
            fArr[i14] = f14;
            int i16 = i11 + 5;
            this.f14599d = i16;
            fArr[i15] = f15;
            this.f14599d = i11 + 6;
            fArr[i16] = f16;
        }

        @Override // com.caverock.androidsvg.g.x
        public void close() {
            b((byte) 8);
        }

        @Override // com.caverock.androidsvg.g.x
        public void d(float f11, float f12) {
            b((byte) 1);
            g(2);
            float[] fArr = this.f14598c;
            int i11 = this.f14599d;
            int i12 = i11 + 1;
            this.f14599d = i12;
            fArr[i11] = f11;
            this.f14599d = i11 + 2;
            fArr[i12] = f12;
        }

        @Override // com.caverock.androidsvg.g.x
        public void e(float f11, float f12, float f13, float f14) {
            b((byte) 3);
            g(4);
            float[] fArr = this.f14598c;
            int i11 = this.f14599d;
            int i12 = i11 + 1;
            this.f14599d = i12;
            fArr[i11] = f11;
            int i13 = i11 + 2;
            this.f14599d = i13;
            fArr[i12] = f12;
            int i14 = i11 + 3;
            this.f14599d = i14;
            fArr[i13] = f13;
            this.f14599d = i11 + 4;
            fArr[i14] = f14;
        }

        @Override // com.caverock.androidsvg.g.x
        public void f(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            b((byte) ((z11 ? 2 : 0) | 4 | (z12 ? 1 : 0)));
            g(5);
            float[] fArr = this.f14598c;
            int i11 = this.f14599d;
            int i12 = i11 + 1;
            this.f14599d = i12;
            fArr[i11] = f11;
            int i13 = i11 + 2;
            this.f14599d = i13;
            fArr[i12] = f12;
            int i14 = i11 + 3;
            this.f14599d = i14;
            fArr[i13] = f13;
            int i15 = i11 + 4;
            this.f14599d = i15;
            fArr[i14] = f14;
            this.f14599d = i11 + 5;
            fArr[i15] = f15;
        }

        void h(x xVar) {
            int i11 = 0;
            for (int i12 = 0; i12 < this.f14597b; i12++) {
                byte b11 = this.f14596a[i12];
                if (b11 == 0) {
                    float[] fArr = this.f14598c;
                    int i13 = i11 + 1;
                    float f11 = fArr[i11];
                    i11 += 2;
                    xVar.a(f11, fArr[i13]);
                } else if (b11 == 1) {
                    float[] fArr2 = this.f14598c;
                    int i14 = i11 + 1;
                    float f12 = fArr2[i11];
                    i11 += 2;
                    xVar.d(f12, fArr2[i14]);
                } else if (b11 == 2) {
                    float[] fArr3 = this.f14598c;
                    xVar.c(fArr3[i11], fArr3[i11 + 1], fArr3[i11 + 2], fArr3[i11 + 3], fArr3[i11 + 4], fArr3[i11 + 5]);
                    i11 += 6;
                } else if (b11 == 3) {
                    float[] fArr4 = this.f14598c;
                    float f13 = fArr4[i11];
                    float f14 = fArr4[i11 + 1];
                    int i15 = i11 + 3;
                    float f15 = fArr4[i11 + 2];
                    i11 += 4;
                    xVar.e(f13, f14, f15, fArr4[i15]);
                } else if (b11 != 8) {
                    boolean z11 = (b11 & 2) != 0;
                    boolean z12 = (b11 & 1) != 0;
                    float[] fArr5 = this.f14598c;
                    xVar.f(fArr5[i11], fArr5[i11 + 1], fArr5[i11 + 2], z11, z12, fArr5[i11 + 3], fArr5[i11 + 4]);
                    i11 += 5;
                } else {
                    xVar.close();
                }
            }
        }

        boolean i() {
            return this.f14597b == 0;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class w0 extends a1 implements b1, n {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Matrix f14600s;

        w0() {
        }

        @Override // com.caverock.androidsvg.g.n
        public void l(Matrix matrix) {
            this.f14600s = matrix;
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "text";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    interface x {
        void a(float f11, float f12);

        void c(float f11, float f12, float f13, float f14, float f15, float f16);

        void close();

        void d(float f11, float f12);

        void e(float f11, float f12, float f13, float f14);

        void f(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15);
    }

    /* JADX INFO: compiled from: SVG.java */
    interface x0 {
        b1 d();
    }

    /* JADX INFO: compiled from: SVG.java */
    static class y extends r0 implements t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Boolean f14601q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Boolean f14602r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Matrix f14603s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        p f14604t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        p f14605u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        p f14606v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        p f14607w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f14608x;

        y() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "pattern";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static abstract class y0 extends h0 {
        y0() {
        }

        @Override // com.caverock.androidsvg.g.h0, com.caverock.androidsvg.g.j0
        public void i(n0 n0Var) throws SVGParseException {
            if (n0Var instanceof x0) {
                this.f14524i.add(n0Var);
                return;
            }
            throw new SVGParseException("Text content elements cannot contain " + n0Var + " elements.");
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class z extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float[] f14609o;

        z() {
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "polyline";
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class z0 extends y0 implements x0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f14610o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        p f14611p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private b1 f14612q;

        z0() {
        }

        @Override // com.caverock.androidsvg.g.x0
        public b1 d() {
            return this.f14612q;
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "textPath";
        }

        public void p(b1 b1Var) {
            this.f14612q = b1Var;
        }
    }

    g() {
    }

    private String c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    private b e(float f11) {
        d1 d1Var;
        d1 d1Var2;
        d1 d1Var3;
        d1 d1Var4;
        float fB;
        d1 d1Var5;
        f0 f0Var = this.f14446a;
        p pVar = f0Var.f14520s;
        p pVar2 = f0Var.f14521t;
        if (pVar == null || pVar.k() || (d1Var = pVar.f14565b) == (d1Var2 = d1.percent) || d1Var == (d1Var3 = d1.em) || d1Var == (d1Var4 = d1.ex)) {
            return new b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fB2 = pVar.b(f11);
        if (pVar2 == null) {
            b bVar = this.f14446a.f14582p;
            fB = bVar != null ? (bVar.f14460d * fB2) / bVar.f14459c : fB2;
        } else {
            if (pVar2.k() || (d1Var5 = pVar2.f14565b) == d1Var2 || d1Var5 == d1Var3 || d1Var5 == d1Var4) {
                return new b(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fB = pVar2.b(f11);
        }
        return new b(0.0f, 0.0f, fB2, fB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private l0 i(j0 j0Var, String str) {
        l0 l0VarI;
        l0 l0Var = (l0) j0Var;
        if (str.equals(l0Var.f14546c)) {
            return l0Var;
        }
        for (Object obj : j0Var.f()) {
            if (obj instanceof l0) {
                l0 l0Var2 = (l0) obj;
                if (str.equals(l0Var2.f14546c)) {
                    return l0Var2;
                }
                if ((obj instanceof j0) && (l0VarI = i((j0) obj, str)) != null) {
                    return l0VarI;
                }
            }
        }
        return null;
    }

    static ho.a k() {
        return null;
    }

    public static g l(InputStream inputStream) throws SVGParseException {
        return new com.caverock.androidsvg.i().z(inputStream, f14445g);
    }

    void a(b.r rVar) {
        this.f14450e.b(rVar);
    }

    void b() {
        this.f14450e.e(b.u.RenderOptions);
    }

    List<b.p> d() {
        return this.f14450e.c();
    }

    public float f() {
        if (this.f14446a != null) {
            return e(this.f14449d).f14460d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public RectF g() {
        f0 f0Var = this.f14446a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        b bVar = f0Var.f14582p;
        if (bVar == null) {
            return null;
        }
        return bVar.d();
    }

    public float h() {
        if (this.f14446a != null) {
            return e(this.f14449d).f14459c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    l0 j(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f14446a.f14546c)) {
            return this.f14446a;
        }
        if (this.f14451f.containsKey(str)) {
            return this.f14451f.get(str);
        }
        l0 l0VarI = i(this.f14446a, str);
        this.f14451f.put(str, l0VarI);
        return l0VarI;
    }

    f0 m() {
        return this.f14446a;
    }

    boolean n() {
        return !this.f14450e.d();
    }

    public void o(Canvas canvas, com.caverock.androidsvg.f fVar) {
        if (fVar == null) {
            fVar = new com.caverock.androidsvg.f();
        }
        if (!fVar.g()) {
            fVar.h(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new com.caverock.androidsvg.h(canvas, this.f14449d).G0(this, fVar);
    }

    n0 p(String str) {
        if (str == null) {
            return null;
        }
        String strC = c(str);
        if (strC.length() <= 1 || !strC.startsWith("#")) {
            return null;
        }
        return j(strC.substring(1));
    }

    void q(String str) {
        this.f14448c = str;
    }

    public void r(String str) throws SVGParseException {
        f0 f0Var = this.f14446a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f14521t = com.caverock.androidsvg.i.o0(str);
    }

    public void s(float f11, float f12, float f13, float f14) {
        f0 f0Var = this.f14446a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f14582p = new b(f11, f12, f13, f14);
    }

    public void t(String str) throws SVGParseException {
        f0 f0Var = this.f14446a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f14520s = com.caverock.androidsvg.i.o0(str);
    }

    void u(f0 f0Var) {
        this.f14446a = f0Var;
    }

    void v(String str) {
        this.f14447b = str;
    }

    /* JADX INFO: compiled from: SVG.java */
    static class p implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f14564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d1 f14565b;

        p(float f11, d1 d1Var) {
            this.f14564a = f11;
            this.f14565b = d1Var;
        }

        float a() {
            return this.f14564a;
        }

        float b(float f11) {
            int i11 = a.f14452a[this.f14565b.ordinal()];
            if (i11 == 1) {
                return this.f14564a;
            }
            switch (i11) {
                case 4:
                    return this.f14564a * f11;
                case 5:
                    return (this.f14564a * f11) / 2.54f;
                case 6:
                    return (this.f14564a * f11) / 25.4f;
                case 7:
                    return (this.f14564a * f11) / 72.0f;
                case 8:
                    return (this.f14564a * f11) / 6.0f;
                default:
                    return this.f14564a;
            }
        }

        float c(com.caverock.androidsvg.h hVar) {
            if (this.f14565b != d1.percent) {
                return e(hVar);
            }
            b bVarS = hVar.S();
            if (bVarS == null) {
                return this.f14564a;
            }
            float f11 = bVarS.f14459c;
            if (f11 == bVarS.f14460d) {
                return (this.f14564a * f11) / 100.0f;
            }
            return (this.f14564a * ((float) (Math.sqrt((f11 * f11) + (r6 * r6)) / 1.414213562373095d))) / 100.0f;
        }

        float d(com.caverock.androidsvg.h hVar, float f11) {
            return this.f14565b == d1.percent ? (this.f14564a * f11) / 100.0f : e(hVar);
        }

        float e(com.caverock.androidsvg.h hVar) {
            switch (a.f14452a[this.f14565b.ordinal()]) {
                case 9:
                    b bVarS = hVar.S();
                    if (bVarS != null) {
                    }
                    break;
            }
            return this.f14564a;
        }

        float i(com.caverock.androidsvg.h hVar) {
            if (this.f14565b != d1.percent) {
                return e(hVar);
            }
            b bVarS = hVar.S();
            return bVarS == null ? this.f14564a : (this.f14564a * bVarS.f14460d) / 100.0f;
        }

        boolean j() {
            return this.f14564a < 0.0f;
        }

        boolean k() {
            return this.f14564a == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f14564a) + this.f14565b;
        }

        p(float f11) {
            this.f14564a = f11;
            this.f14565b = d1.px;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f14457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f14458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f14459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f14460d;

        b(float f11, float f12, float f13, float f14) {
            this.f14457a = f11;
            this.f14458b = f12;
            this.f14459c = f13;
            this.f14460d = f14;
        }

        static b a(float f11, float f12, float f13, float f14) {
            return new b(f11, f12, f13 - f11, f14 - f12);
        }

        float b() {
            return this.f14457a + this.f14459c;
        }

        float c() {
            return this.f14458b + this.f14460d;
        }

        RectF d() {
            return new RectF(this.f14457a, this.f14458b, b(), c());
        }

        void e(b bVar) {
            float f11 = bVar.f14457a;
            if (f11 < this.f14457a) {
                this.f14457a = f11;
            }
            float f12 = bVar.f14458b;
            if (f12 < this.f14458b) {
                this.f14458b = f12;
            }
            if (bVar.b() > b()) {
                this.f14459c = bVar.b() - this.f14457a;
            }
            if (bVar.c() > c()) {
                this.f14460d = bVar.c() - this.f14458b;
            }
        }

        public String toString() {
            return "[" + this.f14457a + " " + this.f14458b + " " + this.f14459c + " " + this.f14460d + "]";
        }

        b(b bVar) {
            this.f14457a = bVar.f14457a;
            this.f14458b = bVar.f14458b;
            this.f14459c = bVar.f14459c;
            this.f14460d = bVar.f14460d;
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class c0 extends l0 implements j0 {
        c0() {
        }

        @Override // com.caverock.androidsvg.g.j0
        public List<n0> f() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "solidColor";
        }

        @Override // com.caverock.androidsvg.g.j0
        public void i(n0 n0Var) {
        }
    }

    /* JADX INFO: compiled from: SVG.java */
    static class d0 extends l0 implements j0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Float f14476h;

        d0() {
        }

        @Override // com.caverock.androidsvg.g.j0
        public List<n0> f() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.caverock.androidsvg.g.n0
        String o() {
            return "stop";
        }

        @Override // com.caverock.androidsvg.g.j0
        public void i(n0 n0Var) {
        }
    }
}
