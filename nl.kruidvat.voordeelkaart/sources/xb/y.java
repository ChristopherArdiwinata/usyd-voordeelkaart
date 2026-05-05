package xb;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import t2.d0;
import v4.s1;
import xb.e;

/* JADX INFO: compiled from: SubcomposeAsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aµ\u0001\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\bH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u009b\u0001\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\bH\u0003¢\u0006\u0004\b\u001f\u0010 \u001ag\u0010#\u001a\u00020\u000b*\u00020\u00192\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"", "model", "", "contentDescription", "Lwb/s;", "imageLoader", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Lxb/e$c;", "transform", "Ll30/j0;", "onState", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "Lv4/y2;", "filterQuality", "", "clipToBounds", "Lxb/z;", "content", "d", "(Ljava/lang/Object;Ljava/lang/String;Lwb/s;Lo4/m;Lz30/l;Lz30/l;Lo4/e;Ll5/l;FLv4/s1;IZLz30/q;Lz3/q;III)V", "Lyb/c;", "state", "e", "(Lyb/c;Ljava/lang/String;Lo4/m;Lz30/l;Lz30/l;Lo4/e;Ll5/l;FLv4/s1;IZLz30/q;Lz3/q;III)V", "Lz4/c;", "painter", "f", "(Lxb/z;Lo4/m;Lz4/c;Ljava/lang/String;Lo4/e;Ll5/l;FLv4/s1;ZLz3/q;II)V", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {
    public static final void d(Object obj, String str, wb.s sVar, o4.m mVar, z30.l<? super e.c, ? extends e.c> lVar, z30.l<? super e.c, j0> lVar2, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, int i11, boolean z11, z30.q<? super z, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3901q interfaceC3901q, int i12, int i13, int i14) {
        o4.m mVar2 = (i14 & 8) != 0 ? o4.m.INSTANCE : mVar;
        z30.l<? super e.c, ? extends e.c> lVarA = (i14 & 16) != 0 ? e.INSTANCE.a() : lVar;
        z30.l<? super e.c, j0> lVar3 = (i14 & 32) != 0 ? null : lVar2;
        o4.e eVarE = (i14 & 64) != 0 ? o4.e.INSTANCE.e() : eVar;
        InterfaceC2414l interfaceC2414lE = (i14 & 128) != 0 ? InterfaceC2414l.INSTANCE.e() : interfaceC2414l;
        float f12 = (i14 & 256) != 0 ? 1.0f : f11;
        s1 s1Var2 = (i14 & 512) != 0 ? null : s1Var;
        int iB = (i14 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? x4.f.INSTANCE.b() : i11;
        boolean z12 = (i14 & 2048) != 0 ? true : z11;
        if (C3804c0.m()) {
            C3804c0.q(-734720902, i12, i13, "coil3.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:141)");
        }
        int i15 = i12 >> 3;
        e(new yb.c(obj, (c) interfaceC3901q.Q(p.c()), sVar), str, mVar2, lVarA, lVar3, eVarE, interfaceC2414lE, f12, s1Var2, iB, z12, qVar, interfaceC3901q, (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (3670016 & i15) | (29360128 & i15) | (i15 & 234881024) | ((i13 << 27) & 1879048192), (i13 >> 3) & R.styleable.AppCompatTheme_windowNoTitle, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void e(final yb.c r19, final java.lang.String r20, o4.m r21, final z30.l<? super xb.e.c, ? extends xb.e.c> r22, final z30.l<? super xb.e.c, l30.j0> r23, final o4.e r24, final kotlin.InterfaceC2414l r25, final float r26, final v4.s1 r27, final int r28, final boolean r29, final z30.q<? super xb.z, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xb.y.e(yb.c, java.lang.String, o4.m, z30.l, z30.l, o4.e, l5.l, float, v4.s1, int, boolean, z30.q, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final xb.z r21, o4.m r22, z4.c r23, java.lang.String r24, o4.e r25, kotlin.InterfaceC2414l r26, float r27, v4.s1 r28, boolean r29, kotlin.InterfaceC3901q r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xb.y.f(xb.z, o4.m, z4.c, java.lang.String, o4.e, l5.l, float, v4.s1, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(z zVar, o4.m mVar, z4.c cVar, String str, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(zVar, mVar, cVar, str, eVar, interfaceC2414l, f11, s1Var, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(mc.i iVar, z30.q qVar, e eVar, String str, o4.e eVar2, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, boolean z11, d0 d0Var, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(d0Var) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-374957172, i12, -1, "coil3.compose.SubcomposeAsyncImage.<anonymous> (SubcomposeAsyncImage.kt:215)");
            }
            ((j) iVar).I(d0Var.getConstraints());
            qVar.invoke(new RealSubcomposeAsyncImageScope(d0Var, eVar, str, eVar2, interfaceC2414l, f11, s1Var, z11), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(yb.c cVar, String str, o4.m mVar, z30.l lVar, z30.l lVar2, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, int i11, boolean z11, z30.q qVar, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        e(cVar, str, mVar, lVar, lVar2, eVar, interfaceC2414l, f11, s1Var, i11, z11, qVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }
}
