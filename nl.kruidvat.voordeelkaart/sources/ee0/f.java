package ee0;

import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import b6.m;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import v4.Shadow;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.u3;
import x5.v3;

/* JADX INFO: compiled from: AutoSizeText.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aë\u0001\u0010%\u001a\u00020#2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!H\u0007¢\u0006\u0004\b%\u0010&\u001a\u0081\u0002\u0010+\u001a\u00020#2\u0006\u0010\u0001\u001a\u00020'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020)0(2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!H\u0007¢\u0006\u0004\b+\u0010,\u001aq\u0010.\u001a\u00020\t*\u00020-2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b.\u0010/\u001aS\u00109\u001a\u00020\u0019*\u00020-2\u0006\u0010\u0001\u001a\u00020'2\u0006\u00100\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00102\u001a\u0002012\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:¨\u0006;"}, d2 = {"", "text", "Lo4/m;", "modifier", "Lv4/r1;", "color", "", "Ll6/w;", "suggestedFontSizes", "Lx5/b4;", "style", "Lb6/z;", "fontStyle", "Lb6/e0;", "fontWeight", "Lb6/m;", "fontFamily", "letterSpacing", "Li6/k;", "textDecoration", "Li6/j;", "textAlign", "lineHeight", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "minFontSize", "Lv4/c4;", "shadow", "Lkotlin/Function1;", "Lx5/s3;", "Ll30/j0;", "onTextLayout", "f", "(Ljava/lang/String;Lo4/m;JLjava/util/List;Lx5/b4;Lb6/z;Lb6/e0;Lb6/m;JLi6/k;IJIZIILl6/w;Lv4/c4;Lz30/l;Lz3/q;III)V", "Lx5/e;", "", "Lc3/y2;", "inlineContent", "g", "(Lx5/e;Lo4/m;JLjava/util/List;Lx5/b4;Lb6/z;Lb6/e0;Lb6/m;JLi6/k;IJIZIILl6/w;Lv4/c4;Ljava/util/Map;Lz30/l;Lz3/q;III)V", "Lt2/d0;", "m", "(Lt2/d0;Lx5/b4;Lb6/m;JLb6/e0;Lb6/z;JLi6/k;IJLv4/c4;Lz3/q;III)Lx5/b4;", "textStyle", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "Lx5/u3;", "textMeasurer", "n", "(Lt2/d0;Lx5/e;Lx5/b4;ILl6/u;ZLl6/e;Lb6/m$b;Lx5/u3;)Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final java.lang.String r40, o4.m r41, long r42, java.util.List<l6.w> r44, x5.TextStyle r45, b6.z r46, b6.FontWeight r47, b6.m r48, long r49, i6.k r51, int r52, long r53, int r55, boolean r56, int r57, int r58, l6.w r59, v4.Shadow r60, z30.l<? super x5.TextLayoutResult, l30.j0> r61, kotlin.InterfaceC3901q r62, final int r63, final int r64, final int r65) {
        /*
            Method dump skipped, instruction units count: 1107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ee0.f.f(java.lang.String, o4.m, long, java.util.List, x5.b4, b6.z, b6.e0, b6.m, long, i6.k, int, long, int, boolean, int, int, l6.w, v4.c4, z30.l, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:314:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final x5.e r40, o4.m r41, long r42, java.util.List<l6.w> r44, x5.TextStyle r45, b6.z r46, b6.FontWeight r47, b6.m r48, long r49, i6.k r51, int r52, long r53, int r55, boolean r56, int r57, int r58, l6.w r59, v4.Shadow r60, java.util.Map<java.lang.String, kotlin.y2> r61, z30.l<? super x5.TextLayoutResult, l30.j0> r62, kotlin.InterfaceC3901q r63, final int r64, final int r65, final int r66) {
        /*
            Method dump skipped, instruction units count: 1181
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ee0.f.g(x5.e, o4.m, long, java.util.List, x5.b4, b6.z, b6.e0, b6.m, long, i6.k, int, long, int, boolean, int, int, l6.w, v4.c4, java.util.Map, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(TextLayoutResult it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(String str, o4.m mVar, long j11, List list, TextStyle textStyle, b6.z zVar, FontWeight fontWeight, b6.m mVar2, long j12, i6.k kVar, int i11, long j13, int i12, boolean z11, int i13, int i14, l6.w wVar, Shadow shadow, z30.l lVar, int i15, int i16, int i17, InterfaceC3901q interfaceC3901q, int i18) {
        f(str, mVar, j11, list, textStyle, zVar, fontWeight, mVar2, j12, kVar, i11, j13, i12, z11, i13, i14, wVar, shadow, lVar, interfaceC3901q, C3905q3.a(i15 | 1), C3905q3.a(i16), i17);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(TextLayoutResult it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Iterable] */
    public static final l30.j0 k(TextStyle textStyle, b6.m mVar, long j11, FontWeight fontWeight, b6.z zVar, long j12, i6.k kVar, int i11, long j13, Shadow shadow, List list, x5.e eVar, int i12, boolean z11, int i13, int i14, Map map, z30.l lVar, l6.w wVar, t2.d0 BoxWithConstraints, InterfaceC3901q interfaceC3901q, int i15) {
        ?? arrayList;
        kotlin.jvm.internal.s.i(BoxWithConstraints, "$this$BoxWithConstraints");
        int i16 = (i15 & 6) == 0 ? i15 | (interfaceC3901q.X(BoxWithConstraints) ? 4 : 2) : i15;
        if (interfaceC3901q.q((i16 & 19) != 18, i16 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1518126903, i16, -1, "nl.kruidvat.customer.app.ui.utils.AutoSizeText.<anonymous> (AutoSizeText.kt:115)");
            }
            int i17 = 0;
            TextStyle textStyleM = m(BoxWithConstraints, textStyle, mVar, j11, fontWeight, zVar, j12, kVar, i11, j13, shadow, interfaceC3901q, i16 & 14, 0, 0);
            if (list.isEmpty()) {
                int iH = (int) l6.w.h(textStyleM.l());
                arrayList = new ArrayList(iH);
                for (int i18 = 0; i18 < iH; i18++) {
                    arrayList.add(l6.w.b(l6.x.f(l6.w.h(textStyleM.l()) - i18)));
                }
            } else {
                arrayList = list;
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long packedValue = ((l6.w) it.next()).getPackedValue();
                if (wVar != null) {
                    packedValue = l6.x.f(Math.max(l6.w.h(packedValue), l6.w.h(wVar.getPackedValue())));
                }
                arrayList2.add(l6.w.b(packedValue));
            }
            interfaceC3901q.Y(1368954413);
            int i19 = 0;
            TextStyle textStyleC = textStyleM;
            while (true) {
                int i21 = i17;
                if (!n(BoxWithConstraints, eVar, textStyleC, i12, (l6.u) interfaceC3901q.Q(c1.n()), z11, (l6.e) interfaceC3901q.Q(c1.h()), (m.b) interfaceC3901q.Q(c1.j()), v3.a(i17, interfaceC3901q, i17, 1)) || arrayList2.size() <= (i19 = i19 + 1)) {
                    break;
                }
                float fH = l6.w.h(textStyleC.l());
                long packedValue2 = ((l6.w) arrayList2.get(i19)).getPackedValue();
                textStyleC = TextStyle.c(textStyleC, 0L, packedValue2, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.f(l6.w.h(textStyleC.s()) - (fH - l6.w.h(packedValue2))), null, null, null, 0, 0, null, 16646141, null);
                i17 = i21;
            }
            interfaceC3901q.R();
            C3423nc.p(eVar, o4.m.INSTANCE, j11, null, l6.w.INSTANCE.a(), zVar, fontWeight, mVar, j12, kVar, i6.j.h(i11), j13, i13, z11, i12, i14, map, lVar, textStyleC, interfaceC3901q, 24624, 0, 8);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(x5.e eVar, o4.m mVar, long j11, List list, TextStyle textStyle, b6.z zVar, FontWeight fontWeight, b6.m mVar2, long j12, i6.k kVar, int i11, long j13, int i12, boolean z11, int i13, int i14, l6.w wVar, Shadow shadow, Map map, z30.l lVar, int i15, int i16, int i17, InterfaceC3901q interfaceC3901q, int i18) {
        g(eVar, mVar, j11, list, textStyle, zVar, fontWeight, mVar2, j12, kVar, i11, j13, i12, z11, i13, i14, wVar, shadow, map, lVar, interfaceC3901q, C3905q3.a(i15 | 1), C3905q3.a(i16), i17);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final x5.TextStyle m(t2.d0 r54, x5.TextStyle r55, b6.m r56, long r57, b6.FontWeight r59, b6.z r60, long r61, i6.k r63, int r64, long r65, v4.Shadow r67, kotlin.InterfaceC3901q r68, int r69, int r70, int r71) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ee0.f.m(t2.d0, x5.b4, b6.m, long, b6.e0, b6.z, long, i6.k, int, long, v4.c4, z3.q, int, int, int):x5.b4");
    }

    private static final boolean n(t2.d0 d0Var, x5.e eVar, TextStyle textStyle, int i11, l6.u uVar, boolean z11, l6.e eVar2, m.b bVar, u3 u3Var) {
        return u3.d(u3Var, eVar, textStyle, i6.v.INSTANCE.a(), z11, i11, null, d0Var.getConstraints(), uVar, eVar2, bVar, false, 1056, null).i();
    }
}
