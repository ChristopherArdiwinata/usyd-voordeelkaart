package cz;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import bz.GandalfUICMessage;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import n2.j;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.q3;
import t2.t3;
import t2.u3;
import v4.e4;
import v4.r1;
import v4.t1;
import v4.x3;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: GandalfUIMessagesComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ao\u0010\u0011\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aa\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\u000e\u0010 \u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"La70/c;", "Lbz/b;", "messages", "Lbz/e;", "where", "", "isVisible", "hasRoundedCorners", "showCloseButton", "Lcz/a;", "configuration", "Lkotlin/Function1;", "", "Ll30/j0;", "onLinkClicked", "Lkotlin/Function0;", "onCloseClicked", "h", "(La70/c;Lbz/e;ZZZLcz/a;Lz30/l;Lz30/a;Lz3/q;II)V", "htmlContent", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "n", "(Ljava/lang/String;JJZLcz/a;ZLz30/a;Lz30/l;Lz3/q;I)V", "t", "(Ljava/lang/String;)Lv4/r1;", "Landroid/content/Context;", "context", "message", "s", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcz/a;)Ljava/lang/String;", "bannerDismissedInThisSession", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: compiled from: GandalfUIMessagesComponent.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"cz/i$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l<String, j0> f22926a;

        /* JADX WARN: Multi-variable type inference failed */
        a(l<? super String, j0> lVar) {
            this.f22926a = lVar;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            this.f22926a.invoke(String.valueOf(request != null ? request.getUrl() : null));
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final a70.c<bz.GandalfUICMessage> r23, final bz.e r24, final boolean r25, boolean r26, boolean r27, final cz.GandalfUIMessageConfiguration r28, final z30.l<? super java.lang.String, l30.j0> r29, z30.a<l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cz.i.h(a70.c, bz.e, boolean, boolean, boolean, cz.a, z30.l, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(a70.c cVar, bz.e eVar, boolean z11, boolean z12, boolean z13, GandalfUIMessageConfiguration gandalfUIMessageConfiguration, l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(cVar, eVar, z11, z12, z13, gandalfUIMessageConfiguration, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final boolean j(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void k(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(GandalfUICMessage gandalfUICMessage, z30.a aVar, dz.e eVar, bz.e eVar2, InterfaceC3848i2 interfaceC3848i2) {
        String id2 = gandalfUICMessage.getId();
        if (id2 != null) {
            eVar.b(id2, eVar2);
        }
        k(interfaceC3848i2, true);
        if (aVar != null) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(a70.c cVar, bz.e eVar, boolean z11, boolean z12, boolean z13, GandalfUIMessageConfiguration gandalfUIMessageConfiguration, l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(cVar, eVar, z11, z12, z13, gandalfUIMessageConfiguration, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void n(final String str, final long j11, final long j12, final boolean z11, final GandalfUIMessageConfiguration gandalfUIMessageConfiguration, final boolean z12, final z30.a<j0> aVar, final l<? super String, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        GandalfUIMessageConfiguration gandalfUIMessageConfiguration2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-531130420);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(str) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.e(j12) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            gandalfUIMessageConfiguration2 = gandalfUIMessageConfiguration;
            i12 |= interfaceC3901qJ.X(gandalfUIMessageConfiguration2) ? 16384 : 8192;
        } else {
            gandalfUIMessageConfiguration2 = gandalfUIMessageConfiguration;
        }
        if ((i11 & 196608) == 0) {
            i12 |= interfaceC3901qJ.b(z12) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= interfaceC3901qJ.G(lVar) ? 8388608 : 4194304;
        }
        if (interfaceC3901qJ.q((i12 & 4793491) != 4793490, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-531130420, i12, -1, "com.ovolab.aswgandalf.ui.core.communicationMessages.ui.GandalfUIMessageBannerView (GandalfUIMessagesComponent.kt:135)");
            }
            e4 e4VarB = z11 ? b3.g.b(b3.c.b(gandalfUIMessageConfiguration2.getCornerRadius())) : x3.a();
            float outerPadding = z11 ? gandalfUIMessageConfiguration2.getOuterPadding() : l6.i.j(0);
            m.Companion companion = m.INSTANCE;
            int i13 = i12;
            m mVarC = j.c(t2.x3.b(t2.x3.A(e3.n(companion, outerPadding), null, false, 3, null), 0.0f, gandalfUIMessageConfiguration2.getMinHeight(), 1, null), j12, e4VarB);
            e.Companion companion2 = o4.e.INSTANCE;
            e.c cVarI = companion2.i();
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), cVarI, interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarC);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            m mVarE2 = t3.e(u3.f70811a, t2.x3.A(e3.r(companion, l6.i.j(gandalfUIMessageConfiguration2.getContentPadding() / 2), 0.0f, 0.0f, 0.0f, 14, null), null, false, 3, null), 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE3 = k.e(interfaceC3901qJ, mVarE2);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE3, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m mVarN = e3.n(t2.x3.A(t2.x3.h(companion, 0.0f, 1, null), null, false, 3, null), gandalfUIMessageConfiguration2.getContentPadding());
            boolean z13 = (i13 & 29360128) == 8388608;
            Object objE = interfaceC3901qJ.E();
            if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: cz.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i.o(lVar, (Context) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            l lVar2 = (l) objE;
            boolean z14 = (i13 & 14) == 4;
            Object objE2 = interfaceC3901qJ.E();
            if (z14 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new l() { // from class: cz.f
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i.p(str, (WebView) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            androidx.compose.ui.viewinterop.e.a(lVar2, mVarN, (l) objE2, interfaceC3901qJ, 0, 0);
            interfaceC3901qJ.y();
            if (z12) {
                interfaceC3901qJ.Y(-1093424464);
                m mVarE4 = t2.x3.E(t2.x3.A(companion, null, false, 3, null), null, false, 3, null);
                InterfaceC2455v0 interfaceC2455v0B2 = q3.b(jVar.j(), companion2.l(), interfaceC3901qJ, 0);
                int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
                m mVarE5 = k.e(interfaceC3901qJ, mVarE4);
                z30.a<n5.g> aVarB3 = companion3.b();
                if (interfaceC3901qJ.l() == null) {
                    C3873m.d();
                }
                interfaceC3901qJ.J();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(aVarB3);
                } else {
                    interfaceC3901qJ.u();
                }
                InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0B2, companion3.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
                C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
                C3970z5.g(interfaceC3901qC3, companion3.a());
                C3970z5.i(interfaceC3901qC3, mVarE5, companion3.e());
                a5.d closeIcon = gandalfUIMessageConfiguration.getCloseIcon();
                m mVarN2 = e3.n(companion, gandalfUIMessageConfiguration.getContentPadding());
                boolean z15 = (i13 & 3670016) == 1048576;
                Object objE3 = interfaceC3901qJ.E();
                if (z15 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: cz.g
                        @Override // z30.a
                        public final Object invoke() {
                            return i.q(aVar);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                C3559x2.d(closeIcon, "Close", n2.f0.p(mVarN2, false, null, null, null, (z30.a) objE3, 15, null), j11, interfaceC3901qJ, ((i13 << 6) & 7168) | 48, 0);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.y();
            } else {
                interfaceC3901qJ.Y(-1101051270);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: cz.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.r(str, j11, j12, z11, gandalfUIMessageConfiguration, z12, aVar, lVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView o(l lVar, Context context) {
        s.i(context, "context");
        WebView webView = new WebView(context);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new a(lVar));
        webView.setBackgroundColor(0);
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(String str, WebView webView) {
        s.i(webView, "webView");
        Log.d("GandalfMessage", "HTML: " + str);
        webView.loadDataWithBaseURL("file:///android_asset/", str, "text/html", Constants.ENCODING, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(String str, long j11, long j12, boolean z11, GandalfUIMessageConfiguration gandalfUIMessageConfiguration, boolean z12, z30.a aVar, l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        n(str, j11, j12, z11, gandalfUIMessageConfiguration, z12, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final String s(Context context, String str, String str2, GandalfUIMessageConfiguration gandalfUIMessageConfiguration) {
        dz.f fVar = dz.f.f24610a;
        String fontFamily = gandalfUIMessageConfiguration.getFontFamily();
        String fontName = gandalfUIMessageConfiguration.getFontName();
        return fVar.b(context, str, str2, fontFamily, gandalfUIMessageConfiguration.getFontSize() + "px", gandalfUIMessageConfiguration.getFontRes(), fontName);
    }

    private static final r1 t(String str) {
        Object objB;
        if (str == null) {
            return null;
        }
        if (r.q0(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            u.Companion companion = u.INSTANCE;
            objB = u.b(r1.j(t1.b(Color.parseColor(str))));
        } catch (Throwable th2) {
            u.Companion companion2 = u.INSTANCE;
            objB = u.b(v.a(th2));
        }
        return (r1) (u.g(objB) ? null : objB);
    }
}
