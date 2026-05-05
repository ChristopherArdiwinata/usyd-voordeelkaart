package c00;

import a00.GandalfKVAccessibleIconParams;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import i6.v;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.w;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.j;
import t2.q3;
import t2.s2;
import t2.t3;
import t2.u3;
import t2.x3;
import u5.g0;
import u5.i0;
import u5.l;
import v4.r1;
import x5.TextStyle;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: GandalfUIKVButton.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\u001a·\u0001\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0093\u0002\u0010)\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\"\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0003\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010'\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0004\b)\u0010*\u001a)\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b,\u0010-\u001a7\u00101\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010.\u001a\u00020\u00022\b\b\u0002\u0010/\u001a\u00020\u00072\b\b\u0002\u00100\u001a\u00020\u0007H\u0007¢\u0006\u0004\b1\u00102¨\u00064²\u0006\f\u00103\u001a\u00020\t8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "backgroundColorDisabled", OTUXParamsKeys.OT_UX_BORDER_COLOR, "borderColorPressed", "Ll6/i;", OTUXParamsKeys.OT_UX_BORDER_WIDTH, "", "enabled", OTUXParamsKeys.OT_UX_HEIGHT, "horizontalPadding", "cornerRadius", "Lt2/j$e;", "horizontalArrangement", "inProgress", "", "accessibilityContentDescription", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "Lkotlin/Function1;", "Lt2/t3;", "content", "j", "(Lo4/m;JJJLv4/r1;FZFFFLt2/j$e;ZLjava/lang/String;Lz30/a;Lz30/q;Lz3/q;III)V", "text", "Lx5/b4;", "textStyle", "La00/a;", "endIcon", "endIcon2", "leadingIcon", "carouselTextBehavior", "Li6/j;", "textAlign", "", "textWeight", "ignoreScaled", "endContent", "i", "(Ljava/lang/String;Lx5/b4;Lo4/m;JJJFLv4/r1;ZLa00/a;La00/a;La00/a;ZFFFLt2/j$e;ILjava/lang/Float;ZZLjava/lang/String;Lz30/p;Lz30/a;Lz3/q;IIII)V", "icon", "o", "(La00/a;Lx5/b4;Lo4/m;Lz3/q;II)V", "color", "size", "strokeWidth", "t", "(Lo4/m;JFFLz3/q;II)V", "isPressed", "kv_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    /* JADX WARN: Removed duplicated region for block: B:103:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:364:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final java.lang.String r44, final x5.TextStyle r45, o4.m r46, long r47, long r49, long r51, float r53, v4.r1 r54, boolean r55, a00.GandalfKVAccessibleIconParams r56, a00.GandalfKVAccessibleIconParams r57, a00.GandalfKVAccessibleIconParams r58, boolean r59, float r60, float r61, float r62, t2.j.e r63, int r64, java.lang.Float r65, boolean r66, boolean r67, java.lang.String r68, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r69, final z30.a<l30.j0> r70, kotlin.InterfaceC3901q r71, final int r72, final int r73, final int r74, final int r75) {
        /*
            Method dump skipped, instruction units count: 1587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c00.i.i(java.lang.String, x5.b4, o4.m, long, long, long, float, v4.r1, boolean, a00.a, a00.a, a00.a, boolean, float, float, float, t2.j$e, int, java.lang.Float, boolean, boolean, java.lang.String, z30.p, z30.a, z3.q, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(o4.m r34, long r35, long r37, long r39, v4.r1 r41, float r42, boolean r43, float r44, float r45, float r46, t2.j.e r47, boolean r48, java.lang.String r49, final z30.a<l30.j0> r50, final z30.q<? super t2.t3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r51, kotlin.InterfaceC3901q r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instruction units count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c00.i.j(o4.m, long, long, long, v4.r1, float, boolean, float, float, float, t2.j$e, boolean, java.lang.String, z30.a, z30.q, z3.q, int, int, int):void");
    }

    private static final boolean k(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        if (str != null) {
            g0.b0(semantics, str);
        }
        g0.p0(semantics, l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(boolean z11, j.e eVar, q qVar, t3 Button, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(Button, "$this$Button");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(570830713, i11, -1, "com.ovolab.aswgandalf.ui.kv.components.button.KVButtonContainer.<anonymous> (GandalfUIKVButton.kt:89)");
            }
            if (z11) {
                interfaceC3901q.Y(1842297767);
                t(x3.h(m.INSTANCE, 0.0f, 1, null), i00.a.f35767a.d(), 0.0f, 0.0f, interfaceC3901q, 54, 12);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1842449574);
                e.c cVarI = o4.e.INSTANCE.i();
                m.Companion companion = m.INSTANCE;
                InterfaceC2455v0 interfaceC2455v0B = q3.b(eVar, cVarI, interfaceC3901q, 48);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                m mVarE = k.e(interfaceC3901q, companion);
                g.Companion companion2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion2.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                qVar.invoke(u3.f70811a, interfaceC3901q, 6);
                interfaceC3901q.y();
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(m mVar, long j11, long j12, long j13, r1 r1Var, float f11, boolean z11, float f12, float f13, float f14, j.e eVar, boolean z12, String str, z30.a aVar, q qVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        j(mVar, j11, j12, j13, r1Var, f11, z11, f12, f13, f14, eVar, z12, str, aVar, qVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    private static final void o(final GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams, final TextStyle textStyle, m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        float value;
        String strB;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1985823573);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(gandalfKVAccessibleIconParams) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(textStyle) ? 32 : 16;
        }
        int i14 = i12 & 4;
        if (i14 != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1985823573, i13, -1, "com.ovolab.aswgandalf.ui.kv.components.button.KVButtonIcon (GandalfUIKVButton.kt:222)");
            }
            l6.i size = gandalfKVAccessibleIconParams.getSize();
            if (size == null) {
                interfaceC3901qJ.Y(-1410966706);
                value = k00.a.f(w.h(textStyle.l()), interfaceC3901qJ, 0);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-1410967884);
                interfaceC3901qJ.R();
                value = size.getValue();
            }
            m mVarR = x3.r(mVar, value);
            r1 tint = gandalfKVAccessibleIconParams.getTint();
            long value2 = tint != null ? tint.getValue() : textStyle.h();
            z4.c cVarC = s5.d.c(gandalfKVAccessibleIconParams.getId(), interfaceC3901qJ, 0);
            Integer contentDescription = gandalfKVAccessibleIconParams.getContentDescription();
            if (contentDescription == null) {
                interfaceC3901qJ.Y(-790133508);
                interfaceC3901qJ.R();
                strB = null;
            } else {
                interfaceC3901qJ.Y(-790133507);
                strB = s5.f.b(contentDescription.intValue(), interfaceC3901qJ, 0);
                interfaceC3901qJ.R();
            }
            C3559x2.e(cVarC, strB, mVarR, value2, interfaceC3901qJ, z4.c.f91912g, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final m mVar2 = mVar;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: c00.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.p(gandalfKVAccessibleIconParams, textStyle, mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams, TextStyle textStyle, m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(gandalfKVAccessibleIconParams, textStyle, mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams, String str, int i11, TextStyle textStyle, GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams2, GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams3, p pVar, boolean z11, boolean z12, Float f11, String str2, t3 KVButtonContainer, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901q2;
        boolean zJ;
        t3 t3Var;
        s.i(KVButtonContainer, "$this$KVButtonContainer");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(KVButtonContainer) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1052228389, i13, -1, "com.ovolab.aswgandalf.ui.kv.components.button.KVButton.<anonymous> (GandalfUIKVButton.kt:180)");
            }
            if (gandalfKVAccessibleIconParams == null) {
                interfaceC3901q.Y(2030381637);
                interfaceC3901q.R();
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q.Y(2030381638);
                o(gandalfKVAccessibleIconParams, textStyle, null, interfaceC3901q, 0, 4);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
            }
            interfaceC3901q2.Y(-1874151619);
            interfaceC3901q2.Y(-1874162296);
            m mVarE = m.INSTANCE;
            if (z11) {
                interfaceC3901q2.Y(947813994);
                interfaceC3901q2.R();
                zJ = false;
            } else {
                interfaceC3901q2.Y(2108784587);
                zJ = k00.a.j(interfaceC3901q2, 0);
                interfaceC3901q2.R();
            }
            if (zJ) {
                mVarE = KVButtonContainer.a(mVarE, 1.0f, false);
            }
            interfaceC3901q2.R();
            if (z12) {
                mVarE = t3.e(KVButtonContainer, mVarE, 1.0f, false, 2, null);
            }
            if (f11 != null) {
                t3Var = KVButtonContainer;
                m mVarE2 = t3.e(t3Var, mVarE, f11.floatValue(), false, 2, null);
                if (mVarE2 != null) {
                    mVarE = mVarE2;
                }
            } else {
                t3Var = KVButtonContainer;
            }
            m mVarD = null;
            m mVarF = s2.f(t3Var.c(mVarE, o4.e.INSTANCE.i()), 0.0f, l6.i.j(-1), 1, null);
            if (str2 == null) {
                interfaceC3901q2.Y(-163183486);
            } else {
                interfaceC3901q2.Y(-163183485);
                Object objE = interfaceC3901q2.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: c00.c
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return i.r((i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                mVarD = u5.w.d(mVarF, false, (z30.l) objE, 1, null);
            }
            interfaceC3901q2.R();
            m mVar = mVarD == null ? mVarF : mVarD;
            interfaceC3901q2.R();
            C3423nc.o(str, mVar, 0L, null, 0L, null, null, null, 0L, null, i6.j.h(i11), 0L, v.INSTANCE.b(), false, a00.b.a(1, 0, interfaceC3901q2, 6, 2), 0, null, textStyle, interfaceC3901q, 0, 384, 109564);
            if (gandalfKVAccessibleIconParams2 == null) {
                interfaceC3901q.Y(2031275429);
            } else {
                interfaceC3901q.Y(2031275430);
                o(gandalfKVAccessibleIconParams2, textStyle, null, interfaceC3901q, 0, 4);
            }
            interfaceC3901q.R();
            if (gandalfKVAccessibleIconParams3 == null) {
                interfaceC3901q.Y(2031359749);
            } else {
                interfaceC3901q.Y(2031359750);
                o(gandalfKVAccessibleIconParams3, textStyle, null, interfaceC3901q, 0, 4);
            }
            interfaceC3901q.R();
            if (pVar == null) {
                interfaceC3901q.Y(2031444286);
            } else {
                interfaceC3901q.Y(-1874132189);
                pVar.invoke(interfaceC3901q, 0);
            }
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.s(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(String str, TextStyle textStyle, m mVar, long j11, long j12, long j13, float f11, r1 r1Var, boolean z11, GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams, GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams2, GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams3, boolean z12, float f12, float f13, float f14, j.e eVar, int i11, Float f15, boolean z13, boolean z14, String str2, p pVar, z30.a aVar, int i12, int i13, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        i(str, textStyle, mVar, j11, j12, j13, f11, r1Var, z11, gandalfKVAccessibleIconParams, gandalfKVAccessibleIconParams2, gandalfKVAccessibleIconParams3, z12, f12, f13, f14, eVar, i11, f15, z13, z14, str2, pVar, aVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), C3905q3.a(i14), i15);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t(o4.m r18, long r19, float r21, float r22, kotlin.InterfaceC3901q r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c00.i.t(o4.m, long, float, float, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(m mVar, long j11, float f11, float f12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t(mVar, j11, f11, f12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
