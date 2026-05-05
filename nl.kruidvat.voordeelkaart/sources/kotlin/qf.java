package kotlin;

import cj0.d;
import com.adyen.threeds2.R;
import ee0.SpannableTextParams;
import ee0.SpannableTextString;
import java.util.List;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import o4.m;
import org.jsoup.nodes.f;
import x5.TextStyle;
import x60.r;
import yi0.a;
import z30.l;

/* JADX INFO: compiled from: KVTextLink.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a?\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e²\u0006\u0014\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\nX\u008a\u0084\u0002"}, d2 = {"", "text", "Lx5/b4;", "style", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Ll30/j0;", "onClickLink", "e", "(Ljava/lang/String;Lx5/b4;Lo4/m;Lz30/l;Lz3/q;II)V", "", "Lee0/v0;", "spannableStrings", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class qf {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final java.lang.String r27, final x5.TextStyle r28, o4.m r29, z30.l<? super java.lang.String, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.qf.e(java.lang.String, x5.b4, o4.m, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(String it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(String str, final l lVar) {
        try {
            if (r.b0(str, "href=", false, 2, null)) {
                f fVarC = a.c(str);
                s.h(fVarC, "parse(...)");
                String strW1 = fVarC.w1();
                s.h(strW1, "text(...)");
                d dVarV0 = fVarC.V0("a");
                s.h(dVarV0, "getElementsByTag(...)");
                String strP = dVarV0.p();
                s.h(strP, "text(...)");
                final String strI = dVarV0.i("href");
                s.h(strI, "attr(...)");
                List listP0 = r.P0(strW1, new String[]{strP}, false, 2, 2, null);
                return u.q(new SpannableTextString((String) listP0.get(0), null, 2, null), new SpannableTextString(strP, new SpannableTextParams(0L, false, new z30.a() { // from class: tb0.pf
                    @Override // z30.a
                    public final Object invoke() {
                        return qf.h(lVar, strI);
                    }
                }, 3, null)), new SpannableTextString((String) listP0.get(1), null, 2, null));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(l lVar, String str) {
        lVar.invoke(str);
        return j0.f45804a;
    }

    private static final List<SpannableTextString> i(InterfaceC3928t5<? extends List<SpannableTextString>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(String str, TextStyle textStyle, m mVar, l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(str, textStyle, mVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
