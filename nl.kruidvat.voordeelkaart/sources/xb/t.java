package xb;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3804c0;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import v4.s1;
import wb.d0;
import xb.e;

/* JADX INFO: compiled from: SingletonAsyncImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a×\u0001\u0010\u001e\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0099\u0001\u0010#\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\n2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"", "model", "", "contentDescription", "Lo4/m;", "modifier", "Lz4/c;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lxb/e$c$c;", "Ll30/j0;", "onLoading", "Lxb/e$c$d;", "onSuccess", "Lxb/e$c$b;", "onError", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "Lv4/y2;", "filterQuality", "", "clipToBounds", "b", "(Ljava/lang/Object;Ljava/lang/String;Lo4/m;Lz4/c;Lz4/c;Lz4/c;Lz30/l;Lz30/l;Lz30/l;Lo4/e;Ll5/l;FLv4/s1;IZLz3/q;III)V", "Lxb/e$c;", "transform", "onState", "a", "(Ljava/lang/Object;Ljava/lang/String;Lo4/m;Lz30/l;Lz30/l;Lo4/e;Ll5/l;FLv4/s1;IZLz3/q;III)V", "coil-compose_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    public static final void a(Object obj, String str, o4.m mVar, z30.l<? super e.c, ? extends e.c> lVar, z30.l<? super e.c, j0> lVar2, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, int i11, boolean z11, InterfaceC3901q interfaceC3901q, int i12, int i13, int i14) {
        o4.m mVar2 = (i14 & 4) != 0 ? o4.m.INSTANCE : mVar;
        z30.l<? super e.c, ? extends e.c> lVarA = (i14 & 8) != 0 ? e.INSTANCE.a() : lVar;
        z30.l<? super e.c, j0> lVar3 = (i14 & 16) != 0 ? null : lVar2;
        o4.e eVarE = (i14 & 32) != 0 ? o4.e.INSTANCE.e() : eVar;
        InterfaceC2414l interfaceC2414lE = (i14 & 64) != 0 ? InterfaceC2414l.INSTANCE.e() : interfaceC2414l;
        float f12 = (i14 & 128) != 0 ? 1.0f : f11;
        s1 s1Var2 = (i14 & 256) != 0 ? null : s1Var;
        int iB = (i14 & 512) != 0 ? x4.f.INSTANCE.b() : i11;
        boolean z12 = (i14 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? true : z11;
        if (C3804c0.m()) {
            C3804c0.q(1976030921, i12, i13, "coil3.compose.AsyncImage (SingletonAsyncImage.kt:117)");
        }
        int i15 = i12 << 3;
        b.d(obj, str, d0.a((Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d())), mVar2, lVarA, lVar3, eVarE, interfaceC2414lE, f12, s1Var2, iB, z12, interfaceC3901q, (i12 & R.styleable.AppCompatTheme_windowNoTitle) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (3670016 & i15) | (29360128 & i15) | (234881024 & i15) | (i15 & 1879048192), ((i12 >> 27) & 14) | ((i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void b(Object obj, String str, o4.m mVar, z4.c cVar, z4.c cVar2, z4.c cVar3, z30.l<? super e.c.Loading, j0> lVar, z30.l<? super e.c.Success, j0> lVar2, z30.l<? super e.c.Error, j0> lVar3, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, int i11, boolean z11, InterfaceC3901q interfaceC3901q, int i12, int i13, int i14) {
        o4.m mVar2 = (i14 & 4) != 0 ? o4.m.INSTANCE : mVar;
        z4.c cVar4 = (i14 & 8) != 0 ? null : cVar;
        z4.c cVar5 = (i14 & 16) != 0 ? null : cVar2;
        z4.c cVar6 = (i14 & 32) != 0 ? cVar5 : cVar3;
        z30.l<? super e.c.Loading, j0> lVar4 = (i14 & 64) != 0 ? null : lVar;
        z30.l<? super e.c.Success, j0> lVar5 = (i14 & 128) != 0 ? null : lVar2;
        z30.l<? super e.c.Error, j0> lVar6 = (i14 & 256) != 0 ? null : lVar3;
        o4.e eVarE = (i14 & 512) != 0 ? o4.e.INSTANCE.e() : eVar;
        InterfaceC2414l interfaceC2414lE = (i14 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? InterfaceC2414l.INSTANCE.e() : interfaceC2414l;
        float f12 = (i14 & 2048) != 0 ? 1.0f : f11;
        s1 s1Var2 = (i14 & 4096) != 0 ? null : s1Var;
        int iB = (i14 & 8192) != 0 ? x4.f.INSTANCE.b() : i11;
        boolean z12 = (i14 & 16384) != 0 ? true : z11;
        if (C3804c0.m()) {
            C3804c0.q(-846727149, i12, i13, "coil3.compose.AsyncImage (SingletonAsyncImage.kt:61)");
        }
        int i15 = i12 << 3;
        int i16 = i13 << 3;
        b.c(obj, str, d0.a((Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d())), mVar2, cVar4, cVar5, cVar6, lVar4, lVar5, lVar6, eVarE, interfaceC2414lE, f12, s1Var2, iB, z12, interfaceC3901q, (i12 & R.styleable.AppCompatTheme_windowNoTitle) | (i15 & 7168) | (i15 & 57344) | (i15 & 458752) | (i15 & 3670016) | (i15 & 29360128) | (i15 & 234881024) | (i15 & 1879048192), ((i12 >> 27) & 14) | (i16 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i16 & 896) | (i16 & 7168) | (i16 & 57344) | (i16 & 458752), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }
}
