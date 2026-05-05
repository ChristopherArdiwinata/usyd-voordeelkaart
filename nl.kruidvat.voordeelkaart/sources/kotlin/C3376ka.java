package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i2.j1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import l6.i;
import n2.j;
import n2.p1;
import n5.g;
import o4.e;
import o4.m;
import r2.k;
import t2.s;
import t2.y;
import v4.e4;
import v4.r1;
import y3.m0;
import y3.u;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.ka, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001ai\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u001a\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001d\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0014\u0010\u001e\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017\"\u0014\u0010 \u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017\"\u0014\u0010!\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017\"\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"", "checked", "Lkotlin/Function1;", "Ll30/j0;", "onCheckedChange", "Lo4/m;", "modifier", "Lkotlin/Function0;", "thumbContent", "enabled", "Lv3/ga;", "colors", "Lr2/m;", "interactionSource", "c", "(ZLz30/l;Lo4/m;Lz30/p;ZLv3/ga;Lr2/m;Lz3/q;II)V", "Lr2/k;", "Lv4/e4;", "thumbShape", "e", "(Lo4/m;ZZLv3/ga;Lz30/p;Lr2/k;Lv4/e4;Lz3/q;I)V", "Ll6/i;", "a", "F", "k", "()F", "ThumbDiameter", "b", "l", "UncheckedThumbDiameter", "SwitchWidth", "d", "SwitchHeight", "ThumbPadding", "Li2/j1;", "", "f", "Li2/j1;", "SnapSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3376ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f78476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f78477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f78478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f78479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j1<Float> f78480f;

    static {
        m0 m0Var = m0.f89167a;
        float fP = m0Var.p();
        f78475a = fP;
        f78476b = m0Var.z();
        f78477c = m0Var.w();
        float fT = m0Var.t();
        f78478d = fT;
        f78479e = i.j(i.j(fT - fP) / 2);
        f78480f = new j1<>(0, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final boolean r21, final z30.l<? super java.lang.Boolean, l30.j0> r22, o4.m r23, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r24, boolean r25, kotlin.C3316ga r26, r2.m r27, kotlin.InterfaceC3901q r28, final int r29, final int r30) {
        /*
            Method dump skipped, instruction units count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3376ka.c(boolean, z30.l, o4.m, z30.p, boolean, v3.ga, r2.m, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(boolean z11, l lVar, m mVar, p pVar, boolean z12, C3316ga c3316ga, r2.m mVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(z11, lVar, mVar, pVar, z12, c3316ga, mVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void e(final m mVar, final boolean z11, final boolean z12, final C3316ga c3316ga, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final k kVar, e4 e4Var, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final e4 e4Var2 = e4Var;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-670917213);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.b(z12) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.X(c3316ga) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.X(kVar) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.X(e4Var2) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i12) != 599186, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-670917213, i12, -1, "androidx.compose.material3.SwitchImpl (Switch.kt:143)");
            }
            long jD = c3316ga.d(z12, z11);
            long jC = c3316ga.c(z12, z11);
            m0 m0Var = m0.f89167a;
            e4 e4VarG = C3328h7.g(m0Var.v(), interfaceC3901qJ, 6);
            m mVarC = j.c(n2.p.h(mVar, m0Var.u(), c3316ga.a(z12, z11), e4VarG), jD, e4VarG);
            e.Companion companion = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = s.i(companion.o(), false);
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, mVarC);
            g.Companion companion2 = g.INSTANCE;
            a<g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            m mVarE2 = p1.e(y.f70889a.j(m.INSTANCE, companion.h()).x(new ThumbElement(kVar, z11, C3296f5.b(u.FastSpatial, interfaceC3901qJ, 6))), kVar, C3507t6.e(false, i.j(m0Var.s() / 2), 0L, 4, null));
            e4Var2 = e4Var;
            m mVarC2 = j.c(mVarE2, jC, e4Var2);
            InterfaceC2455v0 interfaceC2455v0I2 = s.i(companion.e(), false);
            int iA2 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE3 = o4.k.e(interfaceC3901qJ, mVarC2);
            a<g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I2, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            p<g, Integer, j0> pVarC2 = companion2.c();
            if (interfaceC3901qC2.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE3, companion2.e());
            if (pVar != null) {
                interfaceC3901qJ.Y(1235836927);
                C3881n0.c(C3412n1.a().d(r1.j(c3316ga.b(z12, z11))), pVar, interfaceC3901qJ, C3877m3.f91614i | ((i12 >> 9) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(1236071411);
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.ja
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3376ka.f(mVar, z11, z12, c3316ga, pVar, kVar, e4Var2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(m mVar, boolean z11, boolean z12, C3316ga c3316ga, p pVar, k kVar, e4 e4Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e(mVar, z11, z12, c3316ga, pVar, kVar, e4Var, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final float k() {
        return f78475a;
    }

    public static final float l() {
        return f78476b;
    }
}
