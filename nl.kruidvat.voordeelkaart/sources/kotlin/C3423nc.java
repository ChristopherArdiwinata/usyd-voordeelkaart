package kotlin;

import b6.FontWeight;
import b6.z;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import i6.j;
import i6.k;
import java.util.Map;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.c4;
import kotlin.jvm.internal.s;
import l30.j0;
import o4.m;
import x5.SpanStyle;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.e;
import x5.l;
import x5.t3;
import y3.s0;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.nc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÛ\u0001\u0010#\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$\u001aï\u0001\u0010)\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b)\u0010*\u001aÏ\u0001\u0010+\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b+\u0010,\u001aã\u0001\u0010-\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b-\u0010.\u001a%\u00102\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020!2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001f00H\u0007¢\u0006\u0004\b2\u00103\u001a\u001f\u00106\u001a\u00020%2\u0006\u0010\u0001\u001a\u00020%2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107\u001a\u000f\u00108\u001a\u000204H\u0003¢\u0006\u0004\b8\u00109\"\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020!0:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"", "text", "Lo4/m;", "modifier", "Lv4/r1;", "color", "Lc3/c4;", "autoSize", "Ll6/w;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lb6/z;", "fontStyle", "Lb6/e0;", "fontWeight", "Lb6/m;", "fontFamily", "letterSpacing", "Li6/k;", "textDecoration", "Li6/j;", "textAlign", "lineHeight", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Lkotlin/Function1;", "Lx5/s3;", "Ll30/j0;", "onTextLayout", "Lx5/b4;", "style", "o", "(Ljava/lang/String;Lo4/m;JLc3/c4;JLb6/z;Lb6/e0;Lb6/m;JLi6/k;Li6/j;JIZIILz30/l;Lx5/b4;Lz3/q;III)V", "Lx5/e;", "", "Lc3/y2;", "inlineContent", "p", "(Lx5/e;Lo4/m;JLc3/c4;JLb6/z;Lb6/e0;Lb6/m;JLi6/k;Li6/j;JIZIILjava/util/Map;Lz30/l;Lx5/b4;Lz3/q;III)V", "m", "(Ljava/lang/String;Lo4/m;JJLb6/z;Lb6/e0;Lb6/m;JLi6/k;Li6/j;JIZIILz30/l;Lx5/b4;Lz3/q;III)V", "n", "(Lx5/e;Lo4/m;JJLb6/z;Lb6/e0;Lb6/m;JLi6/k;Li6/j;JIZIILjava/util/Map;Lz30/l;Lx5/b4;Lz3/q;III)V", "value", "Lkotlin/Function0;", "content", "k", "(Lx5/b4;Lz30/p;Lz3/q;I)V", "Lx5/t3;", "linkStyles", "w", "(Lx5/e;Lx5/t3;)Lx5/e;", "z", "(Lz3/q;I)Lx5/t3;", "Lz3/l3;", "a", "Lz3/l3;", "y", "()Lz3/l3;", "LocalTextStyle", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3423nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<TextStyle> f78767a = C3881n0.g(C3837g5.r(), new a() { // from class: v3.ec
        @Override // z30.a
        public final Object invoke() {
            return C3423nc.j();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyle j() {
        return s0.a();
    }

    public static final void k(final TextStyle textStyle, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(15327438);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(textStyle) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(15327438, i12, -1, "androidx.compose.material3.ProvideTextStyle (Text.kt:459)");
            }
            AbstractC3870l3<TextStyle> abstractC3870l3 = f78767a;
            C3881n0.c(abstractC3870l3.d(((TextStyle) interfaceC3901qJ.Q(abstractC3870l3)).J(textStyle)), pVar, interfaceC3901qJ, (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | C3877m3.f91614i);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.mc
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3423nc.l(textStyle, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(TextStyle textStyle, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        k(textStyle, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0118  */
    @l30.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void m(final java.lang.String r45, o4.m r46, long r47, long r49, b6.z r51, b6.FontWeight r52, b6.m r53, long r54, i6.k r56, i6.j r57, long r58, int r60, boolean r61, int r62, int r63, z30.l r64, x5.TextStyle r65, kotlin.InterfaceC3901q r66, final int r67, final int r68, final int r69) {
        /*
            Method dump skipped, instruction units count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3423nc.m(java.lang.String, o4.m, long, long, b6.z, b6.e0, b6.m, long, i6.k, i6.j, long, int, boolean, int, int, z30.l, x5.b4, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012c  */
    @l30.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void n(final x5.e r39, o4.m r40, long r41, long r43, b6.z r45, b6.FontWeight r46, b6.m r47, long r48, i6.k r50, i6.j r51, long r52, int r54, boolean r55, int r56, int r57, java.util.Map r58, z30.l r59, x5.TextStyle r60, kotlin.InterfaceC3901q r61, final int r62, final int r63, final int r64) {
        /*
            Method dump skipped, instruction units count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3423nc.n(x5.e, o4.m, long, long, b6.z, b6.e0, b6.m, long, i6.k, i6.j, long, int, boolean, int, int, java.util.Map, z30.l, x5.b4, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(final java.lang.String r48, o4.m r49, long r50, kotlin.c4 r52, long r53, b6.z r55, b6.FontWeight r56, b6.m r57, long r58, i6.k r60, i6.j r61, long r62, int r64, boolean r65, int r66, int r67, z30.l<? super x5.TextLayoutResult, l30.j0> r68, x5.TextStyle r69, kotlin.InterfaceC3901q r70, final int r71, final int r72, final int r73) {
        /*
            Method dump skipped, instruction units count: 1161
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3423nc.o(java.lang.String, o4.m, long, c3.c4, long, b6.z, b6.e0, b6.m, long, i6.k, i6.j, long, int, boolean, int, int, z30.l, x5.b4, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:312:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(final x5.e r66, o4.m r67, long r68, kotlin.c4 r70, long r71, b6.z r73, b6.FontWeight r74, b6.m r75, long r76, i6.k r78, i6.j r79, long r80, int r82, boolean r83, int r84, int r85, java.util.Map<java.lang.String, kotlin.y2> r86, z30.l<? super x5.TextLayoutResult, l30.j0> r87, x5.TextStyle r88, kotlin.InterfaceC3901q r89, final int r90, final int r91, final int r92) {
        /*
            Method dump skipped, instruction units count: 1275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3423nc.p(x5.e, o4.m, long, c3.c4, long, b6.z, b6.e0, b6.m, long, i6.k, i6.j, long, int, boolean, int, int, java.util.Map, z30.l, x5.b4, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(TextLayoutResult textLayoutResult) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(e eVar, m mVar, long j11, long j12, z zVar, FontWeight fontWeight, b6.m mVar2, long j13, k kVar, j jVar, long j14, int i11, boolean z11, int i12, int i13, Map map, l lVar, TextStyle textStyle, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        n(eVar, mVar, j11, j12, zVar, fontWeight, mVar2, j13, kVar, jVar, j14, i11, z11, i12, i13, map, lVar, textStyle, interfaceC3901q, C3905q3.a(i14 | 1), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(String str, m mVar, long j11, c4 c4Var, long j12, z zVar, FontWeight fontWeight, b6.m mVar2, long j13, k kVar, j jVar, long j14, int i11, boolean z11, int i12, int i13, l lVar, TextStyle textStyle, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        o(str, mVar, j11, c4Var, j12, zVar, fontWeight, mVar2, j13, kVar, jVar, j14, i11, z11, i12, i13, lVar, textStyle, interfaceC3901q, C3905q3.a(i14 | 1), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(TextLayoutResult textLayoutResult) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(e eVar, m mVar, long j11, c4 c4Var, long j12, z zVar, FontWeight fontWeight, b6.m mVar2, long j13, k kVar, j jVar, long j14, int i11, boolean z11, int i12, int i13, Map map, l lVar, TextStyle textStyle, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        p(eVar, mVar, j11, c4Var, j12, zVar, fontWeight, mVar2, j13, kVar, jVar, j14, i11, z11, i12, i13, map, lVar, textStyle, interfaceC3901q, C3905q3.a(i14 | 1), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(String str, m mVar, long j11, long j12, z zVar, FontWeight fontWeight, b6.m mVar2, long j13, k kVar, j jVar, long j14, int i11, boolean z11, int i12, int i13, l lVar, TextStyle textStyle, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        m(str, mVar, j11, j12, zVar, fontWeight, mVar2, j13, kVar, jVar, j14, i11, z11, i12, i13, lVar, textStyle, interfaceC3901q, C3905q3.a(i14 | 1), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    private static final e w(e eVar, final t3 t3Var) {
        return eVar.p(new l() { // from class: v3.lc
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3423nc.x(t3Var, (e.Range) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.Range x(t3 t3Var, e.Range range) {
        e.a aVar = (e.a) range.g();
        if (aVar instanceof l.b) {
            l.b bVar = (l.b) aVar;
            if (bVar.getStyles() == null) {
                s.g(range, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation.Url>");
                return e.Range.e(range, l.b.d(bVar, null, t3Var, null, 5, null), 0, 0, null, 14, null);
            }
        }
        if (aVar instanceof l.a) {
            l.a aVar2 = (l.a) aVar;
            if (aVar2.getStyles() == null) {
                s.g(range, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation.Clickable>");
                return e.Range.e(range, l.a.d(aVar2, null, t3Var, null, 5, null), 0, 0, null, 14, null);
            }
        }
        return range;
    }

    public static final AbstractC3870l3<TextStyle> y() {
        return f78767a;
    }

    private static final t3 z(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1113329403, i11, -1, "androidx.compose.material3.rememberTextLinkStyles (Text.kt:481)");
        }
        long primary = C3294f3.f77854a.a(interfaceC3901q, 6).getPrimary();
        boolean zE = interfaceC3901q.e(primary);
        Object objE = interfaceC3901q.E();
        if (zE || objE == InterfaceC3901q.INSTANCE.a()) {
            t3 t3Var = new t3(new SpanStyle(primary, 0L, null, null, null, null, null, 0L, null, null, null, 0L, k.INSTANCE.d(), null, null, null, 61438, null), null, null, null, 14, null);
            interfaceC3901q.w(t3Var);
            objE = t3Var;
        }
        t3 t3Var2 = (t3) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return t3Var2;
    }
}
