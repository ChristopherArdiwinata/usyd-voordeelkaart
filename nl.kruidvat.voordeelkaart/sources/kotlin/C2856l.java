package kotlin;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import com.adjust.sdk.network.ErrorCodes;
import com.adyen.threeds2.R;
import da0.APDGroup;
import da0.APDSubSection;
import da0.b;
import ee0.l0;
import h4.m;
import kotlin.C2396g1;
import kotlin.C3042h7;
import kotlin.C3156t4;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3480r9;
import kotlin.C3493s7;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.collections.u;
import kotlin.lf;
import l30.j0;
import l6.i;
import l6.s;
import l6.x;
import n2.g3;
import n2.v2;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import t2.y;
import v4.r1;
import x5.TextStyle;
import z30.a;
import z30.l;
import z30.p;
import z30.r;
import z4.c;

/* JADX INFO: renamed from: qd0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: APDBottomSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000f²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\f\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lda0/b;", "apdItem", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "Lkotlin/Function1;", "", "onClickUrl", "l", "(Lda0/b;Lz30/a;Lz30/l;Lz3/q;I)V", "", "showFullScreenVideo", "hideWebViewLoader", "Ll6/s;", "webViewSize", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2856l {

    /* JADX INFO: renamed from: qd0.l$a */
    /* JADX INFO: compiled from: APDBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"qd0/l$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "Ll30/j0;", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f62859a;

        a(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f62859a = interfaceC3848i2;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            C2856l.A(this.f62859a, true);
        }
    }

    /* JADX INFO: renamed from: qd0.l$b */
    /* JADX INFO: compiled from: APDBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"qd0/l$b", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "Ll30/j0;", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f62860a;

        b(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f62860a = interfaceC3848i2;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            C2856l.A(this.f62860a, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final long B(InterfaceC3848i2<s> interfaceC3848i2) {
        return interfaceC3848i2.getValue().getPackedValue();
    }

    private static final void C(InterfaceC3848i2<s> interfaceC3848i2, long j11) {
        interfaceC3848i2.setValue(s.b(j11));
    }

    public static final void l(final da0.b apdItem, z30.a<j0> aVar, final l<? super String, j0> onClickUrl, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        kotlin.jvm.internal.s.i(apdItem, "apdItem");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        kotlin.jvm.internal.s.i(onClickUrl, "onClickUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1020231983);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(apdItem) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onClickUrl) ? 256 : 128;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1020231983, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.APDBottomSheet (APDBottomSheet.kt:58)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new l() { // from class: qd0.a
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2856l.m((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3493s7 c3493s7T = C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                long j11 = 0;
                objE4 = C3886n5.e(s.b(s.c((j11 << 32) | (j11 & 4294967295L))), null, 2, null);
                interfaceC3901qJ.w(objE4);
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE4;
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, c3493s7T, d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, m.e(-1504651575, true, new r() { // from class: qd0.c
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2856l.n(apdItem, interfaceC3848i23, interfaceC3848i2, interfaceC3848i22, onClickUrl, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (c.f91912g << 6) | 24576, ((i13 << 12) & 458752) | 390, 6, 1010665);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2856l.w(apdItem, onDismiss, onClickUrl, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final j0 n(final da0.b bVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final l lVar, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        float f11;
        float f12;
        y yVar;
        int i13;
        int i14;
        String str;
        m.Companion companion;
        m.Companion companion2;
        int i15;
        float fJ;
        final da0.b bVar2;
        String sheetVideoUrl;
        int i16;
        Object objL;
        int i17;
        float fJ2;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        int i18 = (i11 & 6) == 0 ? i11 | (interfaceC3901q2.X(modifier) ? 4 : 2) : i11;
        if (interfaceC3901q2.q((i18 & 131) != 130, i18 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1504651575, i18, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.APDBottomSheet.<anonymous> (APDBottomSheet.kt:84)");
            }
            g3 g3VarD = v2.d(0, interfaceC3901q2, 0, 1);
            o4.m mVarF = da0.c.b(bVar) ? x3.f(modifier, 0.0f, 1, null) : x3.h(modifier, 0.0f, 1, null);
            Object objE = interfaceC3901q2.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = new l() { // from class: qd0.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2856l.o(interfaceC3848i2, (InterfaceC2371a0) obj);
                    }
                };
                interfaceC3901q2.w(objE);
            }
            o4.m mVarA = C2396g1.a(mVarF, (l) objE);
            e.Companion companion4 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion4.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = k.e(interfaceC3901q2, mVarA);
            g.Companion companion5 = g.INSTANCE;
            z30.a<g> aVarB = companion5.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion5.e());
            y yVar2 = y.f70889a;
            boolean zX = x(interfaceC3848i22);
            Object objE2 = interfaceC3901q2.E();
            if (objE2 == companion3.a()) {
                objE2 = new z30.a() { // from class: qd0.f
                    @Override // z30.a
                    public final Object invoke() {
                        return C2856l.p(interfaceC3848i22, interfaceC3848i23);
                    }
                };
                interfaceC3901q2.w(objE2);
            }
            d0.d.a(zX, (z30.a) objE2, interfaceC3901q2, 48, 0);
            if (bVar instanceof b.TextBottomSheetItem) {
                interfaceC3901q2.Y(-580719653);
                m.Companion companion6 = o4.m.INSTANCE;
                o4.m mVarH = x3.h(companion6, 0.0f, 1, null);
                float f13 = 16;
                o4.m mVarA2 = s4.a.a(e3.r(e3.p(mVarH, i.j(f13), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, i.j(f13), 7, null), x(interfaceC3848i22) ? 0.0f : 1.0f);
                j jVar = j.f70622a;
                InterfaceC2455v0 interfaceC2455v0A = f0.a(jVar.k(), companion4.k(), interfaceC3901q2, 0);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE2 = k.e(interfaceC3901q2, mVarA2);
                z30.a<g> aVarB2 = companion5.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB2);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion5.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
                C3970z5.g(interfaceC3901qC2, companion5.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
                t2.j0 j0Var = t2.j0.f70646a;
                b.TextBottomSheetItem textBottomSheetItem = (b.TextBottomSheetItem) bVar;
                String sheetTitle = textBottomSheetItem.getSheetTitle();
                if (sheetTitle == null) {
                    interfaceC3901q2.Y(1000728414);
                    interfaceC3901q2.R();
                    companion = companion6;
                    f11 = f13;
                    yVar = yVar2;
                    f12 = 0.0f;
                    i14 = 16;
                    i13 = 1;
                    str = null;
                } else {
                    interfaceC3901q2.Y(1000728415);
                    f11 = f13;
                    f12 = 0.0f;
                    yVar = yVar2;
                    i13 = 1;
                    i14 = 16;
                    str = null;
                    companion = companion6;
                    C3423nc.o(sheetTitle, null, ce0.a.u0(), null, x.g(24), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, x.g(30), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259882);
                    interfaceC3901q2 = interfaceC3901q;
                    j0 j0Var2 = j0.f45804a;
                    interfaceC3901q2.R();
                }
                if (g3VarD.c()) {
                    interfaceC3901q2.Y(1001217595);
                    companion2 = companion;
                    C3156t4.b(l0.o(e3.r(companion2, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), i.j(f11)), 0L, 0.0f, false, interfaceC3901q, 0, 14);
                    interfaceC3901q2 = interfaceC3901q;
                } else {
                    companion2 = companion;
                    interfaceC3901q2.Y(996455437);
                }
                interfaceC3901q2.R();
                o4.m mVarH2 = x3.h(companion2, f12, i13, str);
                if (g3VarD.c()) {
                    i15 = 0;
                    fJ = i.j(0);
                } else {
                    i15 = 0;
                    fJ = i.j(f11);
                }
                o4.m mVarI = v2.i(e3.r(mVarH2, 0.0f, fJ, 0.0f, 0.0f, 13, null), g3VarD, false, null, false, 14, null);
                InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), companion4.k(), interfaceC3901q2, i15);
                int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q2, i15));
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
                o4.m mVarE3 = k.e(interfaceC3901q2, mVarI);
                z30.a<g> aVarB3 = companion5.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB3);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion5.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion5.f());
                C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion5.c());
                C3970z5.g(interfaceC3901qC3, companion5.a());
                C3970z5.i(interfaceC3901qC3, mVarE3, companion5.e());
                interfaceC3901q2.Y(-1605127806);
                int i19 = i15;
                for (Object obj : textBottomSheetItem.d()) {
                    int i21 = i19 + 1;
                    if (i19 < 0) {
                        u.x();
                    }
                    APDGroup aPDGroup = (APDGroup) obj;
                    String title = aPDGroup.getTitle();
                    if (title == null || x60.r.q0(title)) {
                        i16 = 24;
                        interfaceC3901q2.Y(-1686623344);
                    } else {
                        interfaceC3901q2.Y(-1681063742);
                        String title2 = aPDGroup.getTitle();
                        m.Companion companion7 = o4.m.INSTANCE;
                        if (i19 == 0) {
                            fJ2 = i.j(i15);
                            i17 = 24;
                        } else {
                            i17 = 24;
                            fJ2 = i.j(24);
                        }
                        i16 = i17;
                        C3423nc.o(title2, e3.r(companion7, 0.0f, fJ2, 0.0f, 0.0f, 13, null), ce0.a.u0(), null, x.g(i17), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, x.g(30), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
                        interfaceC3901q2 = interfaceC3901q;
                    }
                    interfaceC3901q2.R();
                    interfaceC3901q2.Y(-1605104462);
                    int i22 = 0;
                    for (Object obj2 : aPDGroup.a()) {
                        int i23 = i22 + 1;
                        if (i22 < 0) {
                            u.x();
                        }
                        APDSubSection aPDSubSection = (APDSubSection) obj2;
                        String title3 = aPDSubSection.getTitle();
                        if (title3 == null || x60.r.q0(title3)) {
                            interfaceC3901q2.Y(1050398237);
                        } else {
                            interfaceC3901q2.Y(1056708566);
                            String title4 = aPDSubSection.getTitle();
                            interfaceC3901q2.Y(-1074281501);
                            o4.m mVarR = e3.r(o4.m.INSTANCE, 0.0f, i.j(i22 == 0 ? 8 : i16), 0.0f, 0.0f, 13, null);
                            final String url = aPDSubSection.getUrl();
                            if (url == null || x60.r.q0(url)) {
                                url = str;
                            }
                            if (url == null) {
                                interfaceC3901q2.Y(-111617707);
                                interfaceC3901q2.R();
                                objL = str;
                            } else {
                                interfaceC3901q2.Y(-111617706);
                                boolean zX2 = interfaceC3901q2.X(lVar) | interfaceC3901q2.X(url);
                                Object objE3 = interfaceC3901q2.E();
                                if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                                    objE3 = new z30.a() { // from class: qd0.g
                                        @Override // z30.a
                                        public final Object invoke() {
                                            return C2856l.q(lVar, url);
                                        }
                                    };
                                    interfaceC3901q2.w(objE3);
                                }
                                objL = l0.l(mVarR, (z30.a) objE3);
                                interfaceC3901q2.R();
                            }
                            if (objL != null) {
                                mVarR = objL;
                            }
                            interfaceC3901q2.R();
                            C3423nc.o(title4, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(i14), FontWeight.INSTANCE.b(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                            interfaceC3901q2 = interfaceC3901q;
                        }
                        interfaceC3901q2.R();
                        String content = aPDSubSection.getContent();
                        if (content == null) {
                            interfaceC3901q2.Y(1058052260);
                        } else {
                            interfaceC3901q2.Y(1058052261);
                            InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
                            lf.h(content, null, new TextStyle(ce0.a.u0(), x.g(i14), null, null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646108, null), false, interfaceC3901q3, 0, 10);
                            interfaceC3901q2 = interfaceC3901q3;
                            j0 j0Var3 = j0.f45804a;
                        }
                        interfaceC3901q2.R();
                        i22 = i23;
                    }
                    interfaceC3901q2.R();
                    i19 = i21;
                    i15 = 0;
                }
                interfaceC3901q2.R();
                String sheetVideoUrl2 = textBottomSheetItem.getSheetVideoUrl();
                if (sheetVideoUrl2 == null || x60.r.q0(sheetVideoUrl2)) {
                    bVar2 = bVar;
                    interfaceC3901q2.Y(1775152771);
                } else {
                    interfaceC3901q2.Y(1783606626);
                    float f14 = 250;
                    final float fO1 = ((l6.e) interfaceC3901q2.Q(c1.h())).O1(i.j(f14));
                    m.Companion companion8 = o4.m.INSTANCE;
                    o4.m mVarI2 = x3.i(x3.h(companion8, f12, 1, str), i.j(f14));
                    InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(e.INSTANCE.o(), false);
                    int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                    InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q2.t();
                    o4.m mVarE4 = k.e(interfaceC3901q2, mVarI2);
                    g.Companion companion9 = g.INSTANCE;
                    z30.a<g> aVarB4 = companion9.b();
                    if (interfaceC3901q2.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q2.J();
                    if (interfaceC3901q2.getInserting()) {
                        interfaceC3901q2.M(aVarB4);
                    } else {
                        interfaceC3901q2.u();
                    }
                    InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q2);
                    C3970z5.i(interfaceC3901qC4, interfaceC2455v0I2, companion9.d());
                    C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion9.f());
                    C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion9.c());
                    C3970z5.g(interfaceC3901qC4, companion9.a());
                    C3970z5.i(interfaceC3901qC4, mVarE4, companion9.e());
                    y yVar3 = y.f70889a;
                    Object objE4 = interfaceC3901q2.E();
                    InterfaceC3901q.Companion companion10 = InterfaceC3901q.INSTANCE;
                    if (objE4 == companion10.a()) {
                        objE4 = new l() { // from class: qd0.h
                            @Override // z30.l
                            public final Object invoke(Object obj3) {
                                return C2856l.r(interfaceC3848i23, (Context) obj3);
                            }
                        };
                        interfaceC3901q2.w(objE4);
                    }
                    l lVar2 = (l) objE4;
                    o4.m mVarF2 = x3.f(companion8, f12, 1, str);
                    boolean zC = interfaceC3901q2.c(fO1) | interfaceC3901q2.X(bVar);
                    Object objE5 = interfaceC3901q2.E();
                    if (zC || objE5 == companion10.a()) {
                        objE5 = new l() { // from class: qd0.i
                            @Override // z30.l
                            public final Object invoke(Object obj3) {
                                return C2856l.s(fO1, bVar, interfaceC3848i2, (WebView) obj3);
                            }
                        };
                        interfaceC3901q2.w(objE5);
                    }
                    androidx.compose.ui.viewinterop.e.a(lVar2, mVarF2, (l) objE5, interfaceC3901q2, 54, 0);
                    long jG = r1.INSTANCE.g();
                    o4.m mVarF3 = x3.f(companion8, f12, 1, str);
                    Object objE6 = interfaceC3901q2.E();
                    if (objE6 == companion10.a()) {
                        objE6 = new z30.a() { // from class: qd0.j
                            @Override // z30.a
                            public final Object invoke() {
                                return C2856l.t(interfaceC3848i22);
                            }
                        };
                        interfaceC3901q2.w(objE6);
                    }
                    bVar2 = bVar;
                    C3480r9.d((z30.a) objE6, mVarF3, false, null, jG, 0L, 0.0f, 0.0f, null, null, C2919z.f63047a.b(), interfaceC3901q, 24630, 6, ErrorCodes.PROTOCOL_EXCEPTION);
                    interfaceC3901q2 = interfaceC3901q;
                    interfaceC3901q2.y();
                }
                interfaceC3901q2.R();
                interfaceC3901q2.y();
                interfaceC3901q2.y();
                if (!x(interfaceC3848i22) || (sheetVideoUrl = textBottomSheetItem.getSheetVideoUrl()) == null || x60.r.q0(sheetVideoUrl)) {
                    interfaceC3901q2.Y(-584901057);
                } else {
                    interfaceC3901q2.Y(-573577098);
                    Object objE7 = interfaceC3901q2.E();
                    InterfaceC3901q.Companion companion11 = InterfaceC3901q.INSTANCE;
                    if (objE7 == companion11.a()) {
                        objE7 = new l() { // from class: qd0.k
                            @Override // z30.l
                            public final Object invoke(Object obj3) {
                                return C2856l.u(interfaceC3848i23, (Context) obj3);
                            }
                        };
                        interfaceC3901q2.w(objE7);
                    }
                    l lVar3 = (l) objE7;
                    m.Companion companion12 = o4.m.INSTANCE;
                    o4.m mVarH3 = x3.h(companion12, f12, 1, str);
                    e.Companion companion13 = e.INSTANCE;
                    y yVar4 = yVar;
                    o4.m mVarJ = yVar4.j(mVarH3, companion13.e());
                    boolean zX3 = interfaceC3901q2.X(bVar2);
                    Object objE8 = interfaceC3901q2.E();
                    if (zX3 || objE8 == companion11.a()) {
                        objE8 = new l() { // from class: qd0.b
                            @Override // z30.l
                            public final Object invoke(Object obj3) {
                                return C2856l.v(bVar2, interfaceC3848i2, (WebView) obj3);
                            }
                        };
                        interfaceC3901q2.w(objE8);
                    }
                    androidx.compose.ui.viewinterop.e.a(lVar3, mVarJ, (l) objE8, interfaceC3901q2, 6, 0);
                    if (z(interfaceC3848i23)) {
                        interfaceC3901q2.Y(-584901057);
                    } else {
                        interfaceC3901q2.Y(-571988131);
                        C3042h7.b(yVar4.j(companion12, companion13.e()), 0L, i.j(48), 0.0f, interfaceC3901q, 384, 10);
                        interfaceC3901q2 = interfaceC3901q;
                    }
                    interfaceC3901q2.R();
                }
                interfaceC3901q2.R();
                interfaceC3901q2.R();
            } else if (bVar instanceof b.BottomSheetItem) {
                interfaceC3901q2.Y(-571691461);
                float f15 = 16;
                o4.m mVarI3 = v2.i(e3.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), i.j(f15), 0.0f, 2, null), g3VarD, false, null, false, 14, null);
                InterfaceC2455v0 interfaceC2455v0A3 = f0.a(j.f70622a.r(i.j(f15)), companion4.k(), interfaceC3901q2, 6);
                int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q2.t();
                o4.m mVarE5 = k.e(interfaceC3901q2, mVarI3);
                z30.a<g> aVarB5 = companion5.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB5);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC5, interfaceC2455v0A3, companion5.d());
                C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion5.f());
                C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion5.c());
                C3970z5.g(interfaceC3901qC5, companion5.a());
                C3970z5.i(interfaceC3901qC5, mVarE5, companion5.e());
                t2.j0 j0Var4 = t2.j0.f70646a;
                b.BottomSheetItem bottomSheetItem = (b.BottomSheetItem) bVar;
                String sheetTitle2 = bottomSheetItem.getSheetTitle();
                if (sheetTitle2 == null) {
                    interfaceC3901q2.Y(-257958777);
                    interfaceC3901q2.R();
                    i12 = 0;
                } else {
                    interfaceC3901q2.Y(-257958776);
                    i12 = 0;
                    C3423nc.o(sheetTitle2, null, ce0.a.u0(), null, x.g(24), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, x.g(30), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259882);
                    interfaceC3901q2 = interfaceC3901q;
                    j0 j0Var5 = j0.f45804a;
                    interfaceC3901q2.R();
                }
                bottomSheetItem.d().invoke(interfaceC3901q2, Integer.valueOf(i12));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-570800707);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        C(interfaceC3848i2, s.c((((long) ((int) (it.b() >> 32))) << 32) | (((long) ((int) (it.b() & 4294967295L))) & 4294967295L)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        y(interfaceC3848i2, false);
        A(interfaceC3848i22, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(l lVar, String str) {
        lVar.invoke(str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView r(InterfaceC3848i2 interfaceC3848i2, Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        WebView webView = new WebView(context);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new a(interfaceC3848i2));
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setSupportZoom(true);
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(float f11, da0.b bVar, InterfaceC3848i2 interfaceC3848i2, WebView webView) {
        kotlin.jvm.internal.s.i(webView, "webView");
        webView.loadData("<html><body style=\"background-color: black\"><iframe height=\"" + ((int) f11) + "\" src=\"" + ((b.TextBottomSheetItem) bVar).getSheetVideoUrl() + "\" width=\"" + ((int) (B(interfaceC3848i2) >> 32)) + "\" frameborder=\"0\"></iframe></body></html>", "text/html; charset=UTF-8", null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(InterfaceC3848i2 interfaceC3848i2) {
        y(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView u(InterfaceC3848i2 interfaceC3848i2, Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        WebView webView = new WebView(context);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new b(interfaceC3848i2));
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setSupportZoom(true);
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(da0.b bVar, InterfaceC3848i2 interfaceC3848i2, WebView webView) {
        kotlin.jvm.internal.s.i(webView, "webView");
        webView.loadData("<html><body style=\"background-color: black\"><iframe height=\"" + ((int) (B(interfaceC3848i2) & 4294967295L)) + "\" src=\"" + ((b.TextBottomSheetItem) bVar).getSheetVideoUrl() + "\" width=\"" + ((int) (B(interfaceC3848i2) >> 32)) + "\" frameborder=\"0\"></iframe></body></html>", "text/html; charset=UTF-8", null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(da0.b bVar, z30.a aVar, l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l(bVar, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final boolean x(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void y(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean z(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }
}
