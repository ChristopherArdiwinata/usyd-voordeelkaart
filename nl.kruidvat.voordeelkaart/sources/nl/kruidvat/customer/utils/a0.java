package nl.kruidvat.customer.utils;

import android.graphics.Color;
import android.text.Html;
import android.text.Spanned;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.C1421b;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.t0;
import nl.kruidvat.customer.utils.t;
import v4.r1;
import v4.t1;

/* JADX INFO: compiled from: HtmlContentParser.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0018J\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\tR\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010/\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\u0014\u00101\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010*R\u0014\u00103\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*R\u0014\u00105\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u00104¨\u00066"}, d2 = {"Lnl/kruidvat/customer/utils/a0;", "", "<init>", "()V", "", "html", "", "Lnl/kruidvat/customer/utils/t;", "r", "(Ljava/lang/String;)Ljava/util/List;", "Lx60/k;", "match", "Lnl/kruidvat/customer/utils/t$a;", "s", "(Lx60/k;)Lnl/kruidvat/customer/utils/t$a;", "", "ordered", "Lnl/kruidvat/customer/utils/t$c;", "u", "(Lx60/k;Z)Ljava/util/List;", "Lnl/kruidvat/customer/utils/t$d;", "w", "(Lx60/k;)Lnl/kruidvat/customer/utils/t$d;", "i", "(Ljava/lang/String;)Ljava/lang/String;", "k", "Lx5/e;", "t", "(Ljava/lang/String;)Lx5/e;", "Landroid/text/Spanned;", "spanned", "x", "(Landroid/text/Spanned;)Lx5/e;", "attributes", "h", "rawColor", "j", "g", "htmlString", "p", "Lx60/o;", "b", "Lx60/o;", "headingPattern", "c", "ulPattern", "d", "olPattern", "e", "pPattern", "f", "liPattern", "Ljava/lang/String;", "BR_PLACEHOLDER", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f54823a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final x60.o headingPattern;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final x60.o ulPattern;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final x60.o olPattern;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final x60.o pPattern;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final x60.o liPattern;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final String BR_PLACEHOLDER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f54830h;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Integer.valueOf(((TagMatch) t11).getStart()), Integer.valueOf(((TagMatch) t12).getStart()));
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.utils.a0$b, reason: from toString */
    /* JADX INFO: compiled from: HtmlContentParser.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\f¨\u0006\u001b"}, d2 = {"nl/kruidvat/customer/utils/a0$b", "", "", "start", "end", "Lx60/k;", "match", "", "type", "<init>", "(IILx60/k;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "Lx60/k;", "()Lx60/k;", "d", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class TagMatch {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int start;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int end;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final x60.k match;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String type;

        public TagMatch(int i11, int i12, x60.k match, String type) {
            kotlin.jvm.internal.s.i(match, "match");
            kotlin.jvm.internal.s.i(type, "type");
            this.start = i11;
            this.end = i12;
            this.match = match;
            this.type = type;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final x60.k getMatch() {
            return this.match;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TagMatch)) {
                return false;
            }
            TagMatch tagMatch = (TagMatch) other;
            return this.start == tagMatch.start && this.end == tagMatch.end && kotlin.jvm.internal.s.e(this.match, tagMatch.match) && kotlin.jvm.internal.s.e(this.type, tagMatch.type);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + this.match.hashCode()) * 31) + this.type.hashCode();
        }

        public String toString() {
            return "TagMatch(start=" + this.start + ", end=" + this.end + ", match=" + this.match + ", type=" + this.type + ")";
        }
    }

    static {
        x60.q qVar = x60.q.IGNORE_CASE;
        x60.q qVar2 = x60.q.DOT_MATCHES_ALL;
        headingPattern = new x60.o("<h([1-6])[^>]*>(.*?)</h[1-6]>", (Set<? extends x60.q>) a1.i(qVar, qVar2));
        ulPattern = new x60.o("<ul[^>]*>(.*?)</ul>", (Set<? extends x60.q>) a1.i(qVar, qVar2));
        olPattern = new x60.o("<ol[^>]*>(.*?)</ol>", (Set<? extends x60.q>) a1.i(qVar, qVar2));
        pPattern = new x60.o("<p([^>]*)>(.*?)</p>", (Set<? extends x60.q>) a1.i(qVar, qVar2));
        liPattern = new x60.o("<li[^>]*>(.*?)</li>", (Set<? extends x60.q>) a1.i(qVar, qVar2));
        BR_PLACEHOLDER = "\ue001";
        f54830h = 8;
    }

    private a0() {
    }

    private final String g(String html) {
        return x60.r.P(x60.r.P(x60.r.P(x60.r.P(x60.r.P(x60.r.P(x60.r.P(x60.r.P(x60.r.P(x60.r.P(x60.r.P(x60.r.P(html, "&oacute;", "ó", false, 4, null), "&eacute;", "é", false, 4, null), "&aacute;", "á", false, 4, null), "&iacute;", "í", false, 4, null), "&uacute;", "ú", false, 4, null), "&ntilde;", "ñ", false, 4, null), "&nbsp;", " ", false, 4, null), "&#8217;", "'", false, 4, null), "&quot;", "\"", false, 4, null), "&amp;", "&", false, 4, null), "&lt;", "<", false, 4, null), "&gt;", ">", false, 4, null);
    }

    private final String h(String attributes) {
        List<String> listB;
        String str;
        String string;
        if (x60.r.q0(attributes)) {
            return null;
        }
        x60.q qVar = x60.q.IGNORE_CASE;
        x60.k kVarD = x60.o.d(new x60.o("style\\s*=\\s*(['\"])(.*?)\\1", (Set<? extends x60.q>) a1.i(qVar, x60.q.DOT_MATCHES_ALL)), attributes, 0, 2, null);
        if (kVarD == null) {
            return null;
        }
        x60.k kVarD2 = x60.o.d(new x60.o("color\\s*:\\s*([^;]+)", qVar), kVarD.b().get(2), 0, 2, null);
        if (kVarD2 == null || (listB = kVarD2.b()) == null || (str = listB.get(1)) == null || (string = x60.r.m1(str).toString()) == null) {
            return null;
        }
        return j(string);
    }

    private final String i(String html) {
        x60.q qVar = x60.q.IGNORE_CASE;
        return new x60.o("</br\\s*>", qVar).k(new x60.o("<br\\s*>\\s*</br\\s*>", qVar).k(html, "<br><br>"), "<br>");
    }

    private final String j(String rawColor) {
        String string = x60.r.m1(rawColor).toString();
        try {
            int color = Color.parseColor(string);
            t0 t0Var = t0.f45130a;
            String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(color & 16777215)}, 1));
            kotlin.jvm.internal.s.h(str, "format(...)");
            return str;
        } catch (IllegalArgumentException unused) {
            long jA = C1421b.a(string);
            if (r1.p(jA, r1.INSTANCE.h())) {
                return string;
            }
            t0 t0Var2 = t0.f45130a;
            String str2 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(t1.j(jA) & 16777215)}, 1));
            kotlin.jvm.internal.s.h(str2, "format(...)");
            return str2;
        }
    }

    private final String k(String html) {
        x60.q qVar = x60.q.IGNORE_CASE;
        x60.q qVar2 = x60.q.DOT_MATCHES_ALL;
        return new x60.o("<span[^>]*>(.*?)</span>", (Set<? extends x60.q>) a1.i(qVar, qVar2)).l(new x60.o("<span\\s[^>]*style=\"[^\"]*font-style\\s*:\\s*italic[^\"]*\"[^>]*>(.*?)</span>", (Set<? extends x60.q>) a1.i(qVar, qVar2)).l(new x60.o("<span\\s[^>]*style=\"[^\"]*font-weight\\s*:\\s*(bold|[5-9]\\d{2})[^\"]*\"[^>]*>(.*?)</span>", (Set<? extends x60.q>) a1.i(qVar, qVar2)).l(new x60.o("<span\\s[^>]*style\\s*=\\s*(['\"])[^'\"]*color\\s*:\\s*([^;'\"]+)[^'\"]*\\1[^>]*>(.*?)</span>", (Set<? extends x60.q>) a1.i(qVar, qVar2)).l(html, new z30.l() { // from class: nl.kruidvat.customer.utils.v
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a0.l((x60.k) obj);
            }
        }), new z30.l() { // from class: nl.kruidvat.customer.utils.w
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a0.m((x60.k) obj);
            }
        }), new z30.l() { // from class: nl.kruidvat.customer.utils.x
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a0.n((x60.k) obj);
            }
        }), new z30.l() { // from class: nl.kruidvat.customer.utils.y
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a0.o((x60.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(x60.k match) {
        kotlin.jvm.internal.s.i(match, "match");
        return "<font color=\"" + f54823a.j(match.b().get(2)) + "\">" + ((Object) match.b().get(3)) + "</font>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence m(x60.k match) {
        kotlin.jvm.internal.s.i(match, "match");
        return "<b>" + ((Object) match.b().get(2)) + "</b>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence n(x60.k match) {
        kotlin.jvm.internal.s.i(match, "match");
        return "<i>" + ((Object) match.b().get(1)) + "</i>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence o(x60.k match) {
        kotlin.jvm.internal.s.i(match, "match");
        return match.b().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TagMatch q(String str, x60.k it) {
        kotlin.jvm.internal.s.i(it, "it");
        return new TagMatch(it.c().getFirst(), it.c().getLast() + 1, it, str);
    }

    private final List<t> r(String html) {
        if (x60.r.q0(html)) {
            return kotlin.collections.u.n();
        }
        List<String> listM = new x60.o("<br\\s*/?>(\\s*</br>)?", x60.q.IGNORE_CASE).m(html, 0);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            x5.e eVarT = f54823a.t(x60.r.m1((String) it.next()).toString());
            if (!x60.r.q0(eVarT)) {
                arrayList.add(new t.Paragraph(eVarT));
            } else if (!arrayList.isEmpty()) {
                arrayList.add(t.b.f54898a);
            }
        }
        if (!arrayList.isEmpty()) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (listIterator.hasPrevious()) {
                if (!(((t) listIterator.previous()) instanceof t.b)) {
                    return kotlin.collections.u.b1(arrayList, listIterator.nextIndex() + 1);
                }
            }
        }
        return kotlin.collections.u.n();
    }

    private final t.Heading s(x60.k match) {
        Integer numV = x60.r.v(match.b().get(1));
        if (numV == null) {
            return null;
        }
        int iIntValue = numV.intValue();
        String string = x60.r.m1(Html.fromHtml(match.b().get(2), 0).toString()).toString();
        if (x60.r.q0(string)) {
            return null;
        }
        return new t.Heading(string, iIntValue);
    }

    private final x5.e t(String html) {
        Spanned spannedA = m7.b.a(new x60.o("<br\\s*/?>", x60.q.IGNORE_CASE).k(k(html), BR_PLACEHOLDER), 0);
        kotlin.jvm.internal.s.h(spannedA, "fromHtml(...)");
        return x(spannedA);
    }

    private final List<t.ListItem> u(x60.k match, final boolean ordered) {
        return w60.k.Z(w60.k.S(x60.o.f(liPattern, match.b().get(1), 0, 2, null), new z30.p() { // from class: nl.kruidvat.customer.utils.z
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return a0.v(ordered, ((Integer) obj).intValue(), (x60.k) obj2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t.ListItem v(boolean z11, int i11, x60.k liMatch) {
        kotlin.jvm.internal.s.i(liMatch, "liMatch");
        x5.e eVarT = f54823a.t(liMatch.b().get(1));
        if (x60.r.q0(eVarT)) {
            return null;
        }
        if (z11) {
            i11++;
        }
        return new t.ListItem(eVarT, z11, i11);
    }

    private final t.Paragraph w(x60.k match) {
        String str = match.b().get(1);
        String str2 = match.b().get(2);
        String strH = h(str);
        if (strH != null) {
            str2 = "<span style=\"color: " + strH + "\">" + str2 + "</span>";
        }
        x5.e eVarT = t(str2);
        if (x60.r.q0(eVarT)) {
            return null;
        }
        return new t.Paragraph(eVarT);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final x5.e x(android.text.Spanned r38) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.utils.a0.x(android.text.Spanned):x5.e");
    }

    public final List<t> p(String htmlString) {
        t.Heading headingS;
        t.Paragraph paragraphW;
        kotlin.jvm.internal.s.i(htmlString, "htmlString");
        if (x60.r.q0(htmlString)) {
            return kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        String strI = i(g(htmlString));
        List<l30.s> listQ = kotlin.collections.u.q(l30.z.a(headingPattern, "heading"), l30.z.a(ulPattern, "ul"), l30.z.a(olPattern, "ol"), l30.z.a(pPattern, "paragraph"));
        ArrayList arrayList2 = new ArrayList();
        for (l30.s sVar : listQ) {
            x60.o oVar = (x60.o) sVar.a();
            final String str = (String) sVar.b();
            kotlin.collections.u.E(arrayList2, w60.k.R(x60.o.f(oVar, strI, 0, 2, null), new z30.l() { // from class: nl.kruidvat.customer.utils.u
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return a0.q(str, (x60.k) obj);
                }
            }));
        }
        int end = 0;
        for (TagMatch tagMatch : kotlin.collections.u.Y0(arrayList2, new a())) {
            if (tagMatch.getStart() > end) {
                String strSubstring = strI.substring(end, tagMatch.getStart());
                kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
                arrayList.addAll(r(x60.r.m1(strSubstring).toString()));
            }
            String type = tagMatch.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != 3549) {
                if (iHashCode != 3735) {
                    if (iHashCode != 795311618) {
                        if (iHashCode == 1949288814 && type.equals("paragraph") && (paragraphW = w(tagMatch.getMatch())) != null) {
                            arrayList.add(paragraphW);
                        }
                    } else if (type.equals("heading") && (headingS = s(tagMatch.getMatch())) != null) {
                        arrayList.add(headingS);
                    }
                } else if (type.equals("ul")) {
                    arrayList.addAll(u(tagMatch.getMatch(), false));
                }
            } else if (type.equals("ol")) {
                arrayList.addAll(u(tagMatch.getMatch(), true));
            }
            end = tagMatch.getEnd();
        }
        if (end < strI.length()) {
            String strSubstring2 = strI.substring(end);
            kotlin.jvm.internal.s.h(strSubstring2, "substring(...)");
            arrayList.addAll(r(x60.r.m1(strSubstring2).toString()));
        }
        if (arrayList.isEmpty()) {
            String string = x60.r.m1(pPattern.k(olPattern.k(ulPattern.k(headingPattern.k(strI, ""), ""), ""), "")).toString();
            if (!x60.r.q0(string)) {
                Iterator<T> it = new x60.o("<br\\s*/?\\s*>\\s*<br\\s*/?\\s*>", x60.q.IGNORE_CASE).m(string, 0).iterator();
                while (it.hasNext()) {
                    x5.e eVarT = f54823a.t(x60.r.m1((String) it.next()).toString());
                    if (!x60.r.q0(eVarT)) {
                        arrayList.add(new t.Paragraph(eVarT));
                    }
                }
            }
        }
        return arrayList;
    }
}
