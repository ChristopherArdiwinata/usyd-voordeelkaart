package org.jsoup.parser;

import com.adjust.sdk.Constants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: compiled from: TagSet.java */
/* JADX INFO: loaded from: classes6.dex */
public class h0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final h0 f58803d = s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Map<String, s>> f58804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f58805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<Consumer<s>> f58806c;

    public h0() {
        this.f58804a = new HashMap();
        this.f58805b = null;
    }

    public static /* synthetic */ Map k(String str) {
        return new HashMap();
    }

    public static h0 o() {
        return new h0(f58803d);
    }

    private void q(s sVar) {
        ArrayList<Consumer<s>> arrayList = this.f58806c;
        if (arrayList != null) {
            Iterator<Consumer<s>> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().accept(sVar);
            }
        }
        this.f58804a.computeIfAbsent(sVar.f58953a, new Function() { // from class: org.jsoup.parser.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return h0.k((String) obj);
            }
        }).put(sVar.f58954b, sVar);
    }

    static h0 s() {
        String[] strArr = {"html", "head", "body", "frameset", "script", "noscript", "style", Constants.REFERRER_API_META, "link", OTUXParamsKeys.OT_UX_TITLE, "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "br", "button", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "center", "template", "dir", "applet", "marquee", "listing", "#root"};
        String[] strArr2 = {"object", "base", "font", "tt", "i", "b", "u", "big", Constants.SMALL, "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "rtc", "a", "img", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", OTUXParamsKeys.OT_UX_SUMMARY, "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s", "strike", "nobr", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21723h};
        String[] strArr3 = {OTUXParamsKeys.OT_UX_TITLE, "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s", "button"};
        String[] strArr4 = {Constants.REFERRER_API_META, "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        String[] strArr5 = {"pre", "plaintext", OTUXParamsKeys.OT_UX_TITLE, "textarea", "script"};
        String[] strArr6 = {OTUXParamsKeys.OT_UX_TITLE, "textarea"};
        return new h0().t("http://www.w3.org/1999/xhtml", strArr, new Consumer() { // from class: org.jsoup.parser.y
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58945g);
            }
        }).t("http://www.w3.org/1999/xhtml", strArr2, new Consumer() { // from class: org.jsoup.parser.c0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(0);
            }
        }).t("http://www.w3.org/1999/xhtml", strArr3, new Consumer() { // from class: org.jsoup.parser.d0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58946h);
            }
        }).t("http://www.w3.org/1999/xhtml", strArr4, new Consumer() { // from class: org.jsoup.parser.e0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58944f);
            }
        }).t("http://www.w3.org/1999/xhtml", strArr5, new Consumer() { // from class: org.jsoup.parser.f0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58949k);
            }
        }).t("http://www.w3.org/1999/xhtml", strArr6, new Consumer() { // from class: org.jsoup.parser.g0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58950l);
            }
        }).t("http://www.w3.org/1999/xhtml", new String[]{"iframe", "noembed", "noframes", "script", "style", "xmp"}, new Consumer() { // from class: org.jsoup.parser.u
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58951m);
            }
        }).t("http://www.w3.org/1999/xhtml", aj0.k.f2376a, new Consumer() { // from class: org.jsoup.parser.v
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58952n);
            }
        }).t("http://www.w3.org/1998/Math/MathML", new String[]{"math"}, new Consumer() { // from class: org.jsoup.parser.w
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58945g);
            }
        }).t("http://www.w3.org/1998/Math/MathML", new String[]{"mi", "mo", "msup", "mn", "mtext"}, new Consumer() { // from class: org.jsoup.parser.x
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(0);
            }
        }).t("http://www.w3.org/2000/svg", new String[]{"svg", "femerge", "femergenode"}, new Consumer() { // from class: org.jsoup.parser.z
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58945g);
            }
        }).t("http://www.w3.org/2000/svg", new String[]{"text"}, new Consumer() { // from class: org.jsoup.parser.a0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(0);
            }
        }).t("http://www.w3.org/2000/svg", new String[]{"script"}, new Consumer() { // from class: org.jsoup.parser.b0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((s) obj).o(s.f58951m);
            }
        });
    }

    private h0 t(String str, String[] strArr, Consumer<s> consumer) {
        for (String str2 : strArr) {
            s sVarR = r(str2, str);
            if (sVarR == null) {
                sVarR = new s(str2, str2, str);
                sVarR.f58956d = 0;
                p(sVarR);
            }
            consumer.accept(sVarR);
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h0) {
            return Objects.equals(this.f58804a, ((h0) obj).f58804a);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f58804a);
    }

    public h0 p(s sVar) {
        sVar.o(s.f58943e);
        q(sVar);
        return this;
    }

    public s r(String str, String str2) {
        s sVarR;
        s sVar;
        zi0.b.i(str);
        zi0.b.i(str2);
        Map<String, s> map = this.f58804a.get(str2);
        if (map != null && (sVar = map.get(str)) != null) {
            return sVar;
        }
        h0 h0Var = this.f58805b;
        if (h0Var == null || (sVarR = h0Var.r(str, str2)) == null) {
            return null;
        }
        s sVarA = sVarR.clone();
        q(sVarA);
        return sVarA;
    }

    s u(String str, String str2, String str3, boolean z11) {
        zi0.b.i(str);
        zi0.b.i(str3);
        String strTrim = str.trim();
        zi0.b.g(strTrim);
        s sVarR = r(strTrim, str3);
        if (sVarR != null) {
            return sVarR;
        }
        if (str2 == null) {
            str2 = q.a(strTrim);
        }
        if (!z11) {
            strTrim = str2;
        }
        s sVarR2 = r(str2, str3);
        if (sVarR2 == null) {
            s sVar = new s(strTrim, str2, str3);
            q(sVar);
            return sVar;
        }
        if (!z11 || strTrim.equals(str2)) {
            return sVarR2;
        }
        s sVarA = sVarR2.clone();
        sVarA.f58954b = strTrim;
        q(sVarA);
        return sVarA;
    }

    public s v(String str, String str2, q qVar) {
        return u(str, null, str2, qVar.f());
    }

    public h0(h0 h0Var) {
        this.f58804a = new HashMap();
        this.f58805b = h0Var;
    }
}
