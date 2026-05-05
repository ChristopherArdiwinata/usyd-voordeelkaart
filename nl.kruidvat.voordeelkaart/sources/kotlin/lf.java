package kotlin;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.text.style.TabStopSpan;
import android.widget.TextView;
import b7.a;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d7.h;
import i6.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.w;
import nl.kruidvat.customer.app.core.c;
import nl.kruidvat.customer.utils.b0;
import o4.m;
import u5.g0;
import u5.i0;
import v4.t1;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;
import x5.l;
import x60.o;
import x60.q;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: KVTextHtml.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000f\u001a-\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001a\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a7\u0010 \u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lx5/e;", "text", "Lv4/r1;", OTUXParamsKeys.OT_UX_LINK_COLOR, "", "openInBrowser", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "Landroid/content/Context;", "context", "p", "(Lx5/e;JZLnl/kruidvat/customer/app/core/c;Landroid/content/Context;Lz3/q;I)Lx5/e;", "", "html", "t", "(Ljava/lang/String;)Ljava/lang/String;", "tableHtml", "r", "", "Ltb0/ih;", "rows", "isHeader", "Ll30/j0;", "s", "(Ljava/lang/String;Ljava/util/List;Z)V", "", "o", "(Ljava/util/List;)Ljava/lang/String;", "Lo4/m;", "modifier", "Lx5/b4;", "style", "h", "(Ljava/lang/String;Lo4/m;Lx5/b4;ZLz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class lf {
    /* JADX WARN: Removed duplicated region for block: B:144:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final java.lang.String r72, o4.m r73, x5.TextStyle r74, boolean r75, kotlin.InterfaceC3901q r76, final int r77, final int r78) {
        /*
            Method dump skipped, instruction units count: 1842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.lf.h(java.lang.String, o4.m, x5.b4, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView i(TextStyle textStyle, final boolean z11, final c cVar, final Context ctx) {
        s.i(ctx, "ctx");
        TextView textView = new TextView(ctx);
        textView.setMovementMethod(new b0(new l() { // from class: tb0.kf
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(lf.j(z11, cVar, ctx, (String) obj));
            }
        }));
        textView.setMaxLines(Integer.MAX_VALUE);
        textView.setSingleLine(false);
        if (textStyle != null) {
            textView.setTextSize(2, w.h(textStyle.l()));
            textView.setTextColor(t1.j(textStyle.h()));
        } else {
            textView.setTextSize(2, 14.0f);
        }
        textView.setLinkTextColor(a.d(ctx, nl.kruidvat.voordeelkaart.R.color.link_color));
        if (Build.VERSION.SDK_INT >= 34 && textStyle != null) {
            textView.setLineHeight(2, w.h(textStyle.s()));
        }
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(boolean z11, c cVar, Context context, String url) {
        s.i(url, "url");
        if (z11) {
            cVar.F(context, url);
            return true;
        }
        c.y(cVar, context, url, null, false, 12, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(String str, Context context, TextView textView) {
        int iO0;
        s.i(textView, "textView");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str, 0));
        spannableStringBuilder.setSpan(new TabStopSpan.Standard((int) (200 * context.getResources().getDisplayMetrics().density)), 0, spannableStringBuilder.length(), 33);
        String string = spannableStringBuilder.toString();
        s.h(string, "toString(...)");
        for (String str2 : u.q("Bestelmoment", "Bezorgmoment", "Moment de commande", "Jour de livraison")) {
            int length = 0;
            while (length < string.length() && (iO0 = r.o0(string, str2, length, false, 4, null)) != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(1), iO0, str2.length() + iO0, 33);
                length = str2.length() + iO0;
            }
        }
        textView.setText(spannableStringBuilder);
        Typeface typefaceH = h.h(context, nl.kruidvat.voordeelkaart.R.font.kruidvat_regular);
        if (typefaceH != null) {
            textView.setTypeface(typefaceH);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(String str, m mVar, TextStyle textStyle, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(str, mVar, textStyle, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(String str, m mVar, TextStyle textStyle, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(str, mVar, textStyle, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final String o(List<TableRowData> list) {
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (TableRowData tableRowData : list) {
            StringBuilder sb3 = new StringBuilder();
            int i11 = 0;
            for (Object obj : tableRowData.a()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    u.x();
                }
                TableCell tableCell = (TableCell) obj;
                if (tableCell.getIsHeader()) {
                    sb3.append("<b>" + tableCell.getContent() + "</b>");
                } else {
                    sb3.append(tableCell.getContent());
                }
                if (i11 == 0 && tableRowData.a().size() > 1) {
                    sb3.append("\t");
                }
                i11 = i12;
            }
            sb2.append(sb3.toString());
            sb2.append("<br/>");
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }

    private static final e p(e eVar, long j11, final boolean z11, final c cVar, final Context context, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1832964026, i11, -1, "nl.kruidvat.customer.app.ui.common.buildLinkedText (KVTextHtml.kt:55)");
        }
        interfaceC3901q.Y(541845304);
        e.b bVar = new e.b(0, 1, null);
        List<e.Range<String>> listI = eVar.i("URL", 0, eVar.length());
        if (listI.isEmpty()) {
            interfaceC3901q.Y(-919393799);
            interfaceC3901q.R();
            bVar.i(eVar);
        } else {
            interfaceC3901q.Y(-919317291);
            Iterator<T> it = listI.iterator();
            int iF = 0;
            while (it.hasNext()) {
                e.Range range = (e.Range) it.next();
                bVar.i(eVar.subSequence(iF, range.h()));
                String str = (String) range.g();
                boolean zG = ((((i11 & 896) ^ 384) > 256 && interfaceC3901q.b(z11)) || (i11 & 384) == 256) | interfaceC3901q.G(cVar) | interfaceC3901q.G(context);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new x5.m() { // from class: tb0.jf
                        @Override // x5.m
                        public final void a(x5.l lVar) {
                            lf.q(z11, cVar, context, lVar);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                int iO = bVar.o(new l.b(str, null, (x5.m) objE, 2, null));
                try {
                    int iQ = bVar.q(new SpanStyle(j11, 0L, null, null, null, null, null, 0L, null, null, null, 0L, k.INSTANCE.d(), null, null, null, 61438, null));
                    try {
                        bVar.i(eVar.subSequence(range.h(), range.f()));
                        j0 j0Var = j0.f45804a;
                        bVar.n(iO);
                        iF = range.f();
                    } finally {
                    }
                } catch (Throwable th2) {
                    bVar.n(iO);
                    throw th2;
                }
            }
            if (iF < eVar.length()) {
                bVar.i(eVar.subSequence(iF, eVar.length()));
            }
            interfaceC3901q.R();
        }
        e eVarR = bVar.r();
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return eVarR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(boolean z11, c cVar, Context context, x5.l clickedAnnotation) {
        String url;
        s.i(clickedAnnotation, "clickedAnnotation");
        l.b bVar = clickedAnnotation instanceof l.b ? (l.b) clickedAnnotation : null;
        if (bVar == null || (url = bVar.getUrl()) == null) {
            return;
        }
        if (z11) {
            cVar.F(context, url);
        } else {
            c.y(cVar, context, url, null, false, 12, null);
        }
    }

    private static final String r(String str) {
        ArrayList arrayList = new ArrayList();
        q qVar = q.IGNORE_CASE;
        q qVar2 = q.DOT_MATCHES_ALL;
        x60.k kVarD = o.d(new o("<thead[^>]*>(.*?)</thead>", (Set<? extends q>) a1.i(qVar, qVar2)), str, 0, 2, null);
        if (kVarD != null) {
            s(kVarD.b().get(1), arrayList, true);
        }
        x60.k kVarD2 = o.d(new o("<tbody[^>]*>(.*?)</tbody>", (Set<? extends q>) a1.i(qVar, qVar2)), str, 0, 2, null);
        if (kVarD2 != null) {
            s(kVarD2.b().get(1), arrayList, false);
        } else {
            if (kVarD != null) {
                str = r.P(str, kVarD.getValue(), "", false, 4, null);
            }
            s(str, arrayList, false);
        }
        return o(arrayList);
    }

    private static final void s(String str, List<TableRowData> list, boolean z11) {
        Iterator it = o.f(new o("<tr[^>]*>(.*?)</tr>", (Set<? extends q>) a1.i(q.IGNORE_CASE, q.DOT_MATCHES_ALL)), str, 0, 2, null).iterator();
        while (it.hasNext()) {
            String str2 = ((x60.k) it.next()).b().get(1);
            ArrayList arrayList = new ArrayList();
            boolean Z = r.Z(str2, "<th", true);
            Iterator it2 = o.f(new o("<th[^>]*>(.*?)</th>", (Set<? extends q>) a1.i(q.IGNORE_CASE, q.DOT_MATCHES_ALL)), str2, 0, 2, null).iterator();
            while (it2.hasNext()) {
                arrayList.add(new TableCell(r.m1(Html.fromHtml(((x60.k) it2.next()).b().get(1), 0).toString()).toString(), true));
            }
            Iterator it3 = o.f(new o("<td[^>]*>(.*?)</td>", (Set<? extends q>) a1.i(q.IGNORE_CASE, q.DOT_MATCHES_ALL)), str2, 0, 2, null).iterator();
            while (it3.hasNext()) {
                arrayList.add(new TableCell(r.m1(Html.fromHtml(((x60.k) it3.next()).b().get(1), 0).toString()).toString(), z11 || Z));
            }
            if (!arrayList.isEmpty()) {
                list.add(new TableRowData(arrayList));
            }
        }
    }

    private static final String t(String str) {
        String strP = str;
        for (x60.k kVar : o.f(new o("<table[^>]*>(.*?)</table>", (Set<? extends q>) a1.i(q.IGNORE_CASE, q.DOT_MATCHES_ALL)), str, 0, 2, null)) {
            strP = r.P(strP, kVar.getValue(), r(kVar.b().get(1)), false, 4, null);
        }
        return strP;
    }
}
