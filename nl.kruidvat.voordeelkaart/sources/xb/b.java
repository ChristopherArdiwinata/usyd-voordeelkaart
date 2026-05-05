package xb;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import lc.ImageRequest;
import n5.g;
import v4.s1;
import xb.e;
import yb.ContentPainterElement;

/* JADX INFO: compiled from: AsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aß\u0001\u0010 \u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a¡\u0001\u0010%\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\f2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b%\u0010&\u001a\u0085\u0001\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\f2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"", "model", "", "contentDescription", "Lwb/s;", "imageLoader", "Lo4/m;", "modifier", "Lz4/c;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lxb/e$c$c;", "Ll30/j0;", "onLoading", "Lxb/e$c$d;", "onSuccess", "Lxb/e$c$b;", "onError", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "Lv4/y2;", "filterQuality", "", "clipToBounds", "c", "(Ljava/lang/Object;Ljava/lang/String;Lwb/s;Lo4/m;Lz4/c;Lz4/c;Lz4/c;Lz30/l;Lz30/l;Lz30/l;Lo4/e;Ll5/l;FLv4/s1;IZLz3/q;III)V", "Lxb/e$c;", "transform", "onState", "d", "(Ljava/lang/Object;Ljava/lang/String;Lwb/s;Lo4/m;Lz30/l;Lz30/l;Lo4/e;Ll5/l;FLv4/s1;IZLz3/q;III)V", "Lyb/c;", "state", "b", "(Lyb/c;Ljava/lang/String;Lo4/m;Lz30/l;Lz30/l;Lo4/e;Ll5/l;FLv4/s1;IZLz3/q;II)V", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    private static final void b(final yb.c cVar, final String str, final o4.m mVar, final z30.l<? super e.c, ? extends e.c> lVar, final z30.l<? super e.c, j0> lVar2, final o4.e eVar, final InterfaceC2414l interfaceC2414l, final float f11, final s1 s1Var, final int i11, final boolean z11, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        yb.c cVar2;
        int i14;
        String str2;
        z30.l<? super e.c, ? extends e.c> lVar3;
        z30.l<? super e.c, j0> lVar4;
        o4.e eVar2;
        float f12;
        s1 s1Var2;
        int i15;
        int i16;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1236588022);
        if ((i12 & 6) == 0) {
            cVar2 = cVar;
            i14 = (interfaceC3901qJ.X(cVar2) ? 4 : 2) | i12;
        } else {
            cVar2 = cVar;
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            str2 = str;
            i14 |= interfaceC3901qJ.X(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            lVar3 = lVar;
            i14 |= interfaceC3901qJ.G(lVar3) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        } else {
            lVar3 = lVar;
        }
        if ((i12 & 24576) == 0) {
            lVar4 = lVar2;
            i14 |= interfaceC3901qJ.G(lVar4) ? 16384 : 8192;
        } else {
            lVar4 = lVar2;
        }
        if ((196608 & i12) == 0) {
            eVar2 = eVar;
            i14 |= interfaceC3901qJ.X(eVar2) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        } else {
            eVar2 = eVar;
        }
        if ((1572864 & i12) == 0) {
            i14 |= interfaceC3901qJ.X(interfaceC2414l) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            f12 = f11;
            i14 |= interfaceC3901qJ.c(f12) ? 8388608 : 4194304;
        } else {
            f12 = f11;
        }
        if ((100663296 & i12) == 0) {
            s1Var2 = s1Var;
            i14 |= interfaceC3901qJ.X(s1Var2) ? 67108864 : 33554432;
        } else {
            s1Var2 = s1Var;
        }
        if ((805306368 & i12) == 0) {
            i15 = i11;
            i14 |= interfaceC3901qJ.d(i15) ? 536870912 : 268435456;
        } else {
            i15 = i11;
        }
        if ((i13 & 6) == 0) {
            i16 = i13 | (interfaceC3901qJ.b(z11) ? 4 : 2);
        } else {
            i16 = i13;
        }
        if (interfaceC3901qJ.q(((i14 & 306783379) == 306783378 && (i16 & 3) == 2) ? false : true, i14 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1236588022, i14, i16, "coil3.compose.AsyncImage (AsyncImage.kt:152)");
            }
            ImageRequest imageRequestM = yb.o.m(cVar2.getModel(), interfaceC2414l, interfaceC3901qJ, (i14 >> 15) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            yb.o.v(imageRequestM);
            int i17 = i15;
            o4.m mVarX = mVar.x(new ContentPainterElement(imageRequestM, cVar2.getImageLoader(), cVar2.getModelEqualityDelegate(), lVar3, lVar4, i17, eVar2, interfaceC2414l, f12, s1Var2, z11, yb.o.j(interfaceC3901qJ, 0), str2, null));
            InterfaceC2455v0 interfaceC2455v0F = yb.o.f();
            int iA = C3873m.a(interfaceC3901qJ, 0);
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarX);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0F, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            z30.p<n5.g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xb.a
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b.e(cVar, str, mVar, lVar, lVar2, eVar, interfaceC2414l, f11, s1Var, i11, z11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void c(Object obj, String str, wb.s sVar, o4.m mVar, z4.c cVar, z4.c cVar2, z4.c cVar3, z30.l<? super e.c.Loading, j0> lVar, z30.l<? super e.c.Success, j0> lVar2, z30.l<? super e.c.Error, j0> lVar3, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, int i11, boolean z11, InterfaceC3901q interfaceC3901q, int i12, int i13, int i14) {
        boolean z12;
        o4.m mVar2 = (i14 & 8) != 0 ? o4.m.INSTANCE : mVar;
        z4.c cVar4 = (i14 & 16) != 0 ? null : cVar;
        z4.c cVar5 = (i14 & 32) != 0 ? null : cVar2;
        z4.c cVar6 = (i14 & 64) != 0 ? cVar5 : cVar3;
        z30.l<? super e.c.Loading, j0> lVar4 = (i14 & 128) != 0 ? null : lVar;
        z30.l<? super e.c.Success, j0> lVar5 = (i14 & 256) != 0 ? null : lVar2;
        z30.l<? super e.c.Error, j0> lVar6 = (i14 & 512) != 0 ? null : lVar3;
        o4.e eVarE = (i14 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? o4.e.INSTANCE.e() : eVar;
        InterfaceC2414l interfaceC2414lE = (i14 & 2048) != 0 ? InterfaceC2414l.INSTANCE.e() : interfaceC2414l;
        float f12 = (i14 & 4096) != 0 ? 1.0f : f11;
        s1 s1Var2 = (i14 & 8192) == 0 ? s1Var : null;
        int iB = (i14 & 16384) != 0 ? x4.f.INSTANCE.b() : i11;
        boolean z13 = (i14 & 32768) != 0 ? true : z11;
        if (C3804c0.m()) {
            z12 = z13;
            C3804c0.q(-1128374444, i12, i13, "coil3.compose.AsyncImage (AsyncImage.kt:72)");
        } else {
            z12 = z13;
        }
        int i15 = i13 << 15;
        b(new yb.c(obj, (c) interfaceC3901q.Q(p.c()), sVar), str, mVar2, yb.o.r(cVar4, cVar5, cVar6), yb.o.h(lVar4, lVar5, lVar6), eVarE, interfaceC2414lE, f12, s1Var2, iB, z12, interfaceC3901q, ((i12 >> 3) & 896) | (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (458752 & i15) | (3670016 & i15) | (29360128 & i15) | (234881024 & i15) | (i15 & 1879048192), (i13 >> 15) & 14);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void d(Object obj, String str, wb.s sVar, o4.m mVar, z30.l<? super e.c, ? extends e.c> lVar, z30.l<? super e.c, j0> lVar2, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, int i11, boolean z11, InterfaceC3901q interfaceC3901q, int i12, int i13, int i14) {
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
            C3804c0.q(40041566, i12, i13, "coil3.compose.AsyncImage (AsyncImage.kt:125)");
        }
        int i15 = i12 >> 3;
        b(new yb.c(obj, (c) interfaceC3901q.Q(p.c()), sVar), str, mVar2, lVarA, lVar3, eVarE, interfaceC2414lE, f12, s1Var2, iB, z12, interfaceC3901q, (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (3670016 & i15) | (29360128 & i15) | (i15 & 234881024) | ((i13 << 27) & 1879048192), (i13 >> 3) & 14);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(yb.c cVar, String str, o4.m mVar, z30.l lVar, z30.l lVar2, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, int i11, boolean z11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        b(cVar, str, mVar, lVar, lVar2, eVar, interfaceC2414l, f11, s1Var, i11, z11, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13));
        return j0.f45804a;
    }
}
