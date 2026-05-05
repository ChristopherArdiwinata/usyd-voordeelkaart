package ec0;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedHashMap;
import kotlin.C3042h7;
import kotlin.C3238b7;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;
import v4.r1;

/* JADX INFO: compiled from: EnagagementWebScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo4/m;", "modifier", "", "url", "Lec0/q;", "uiState", "Lkotlin/Function1;", "Ll30/j0;", "onMessageReceived", "Lkotlin/Function0;", "onClose", "h", "(Lo4/m;Ljava/lang/String;Lec0/q;Lz30/l;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: compiled from: EnagagementWebScreen.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"ec0/k$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri url;
            String string;
            Uri url2;
            if (request == null || (url = request.getUrl()) == null || (string = url.toString()) == null) {
                return true;
            }
            String string2 = null;
            if (x60.r.b0(string, "opt-in", false, 2, null) || view == null) {
                return true;
            }
            if (request != null && (url2 = request.getUrl()) != null) {
                string2 = url2.toString();
            }
            if (string2 == null) {
                string2 = "";
            }
            view.loadUrl(string2);
            return true;
        }
    }

    public static final void h(o4.m mVar, final String url, final EngagementUiState uiState, final z30.l<? super String, j0> onMessageReceived, final z30.a<j0> onClose, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(url, "url");
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onMessageReceived, "onMessageReceived");
        kotlin.jvm.internal.s.i(onClose, "onClose");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1757265270);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(url) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(uiState) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onMessageReceived) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onClose) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1757265270, i13, -1, "nl.kruidvat.customer.app.ui.engagement.EngagementWebScreen (EnagagementWebScreen.kt:29)");
            }
            boolean z11 = (57344 & i13) == 16384;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ec0.d
                    @Override // z30.a
                    public final Object invoke() {
                        return k.i(onClose);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            d0.d.a(false, (z30.a) objE, interfaceC3901qJ, 0, 1);
            o4.m mVar5 = mVar4;
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(x3.f(mVar4, 0.0f, 1, null), h4.m.e(-721284538, true, new z30.p() { // from class: ec0.e
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k.j(onClose, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(220323291, true, new z30.q() { // from class: ec0.f
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return k.k(uiState, onMessageReceived, url, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 805306416, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ec0.g
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k.o(mVar3, url, uiState, onMessageReceived, onClose, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-721284538, i11, -1, "nl.kruidvat.customer.app.ui.engagement.EngagementWebScreen.<anonymous> (EnagagementWebScreen.kt:36)");
            }
            p.c(x3.h(o4.m.INSTANCE, 0.0f, 1, null), aVar, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(final EngagementUiState engagementUiState, final z30.l lVar, final String str, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(220323291, i12, -1, "nl.kruidvat.customer.app.ui.engagement.EngagementWebScreen.<anonymous> (EnagagementWebScreen.kt:41)");
            }
            final Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
            if (engagementUiState.getIsLoading()) {
                interfaceC3901q.Y(941253183);
                m.Companion companion = o4.m.INSTANCE;
                Object objE = interfaceC3901q.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: ec0.h
                        @Override // z30.a
                        public final Object invoke() {
                            return k.l();
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                C3042h7.b(n2.j.d(x3.f(de0.q.K(companion, (z30.a) objE), 0.0f, 1, null), r1.n(r1.INSTANCE.i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0L, l6.i.j(40), 0.0f, interfaceC3901q, 384, 10);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(941636901);
                o4.m mVarL = e3.l(o4.m.INSTANCE, innerPadding);
                boolean zG = interfaceC3901q.G(context) | interfaceC3901q.X(lVar);
                Object objE2 = interfaceC3901q.E();
                if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.l() { // from class: ec0.i
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return k.m(context, lVar, (Context) obj);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                z30.l lVar2 = (z30.l) objE2;
                boolean zX = interfaceC3901q.X(engagementUiState) | interfaceC3901q.X(str);
                Object objE3 = interfaceC3901q.E();
                if (zX || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.l() { // from class: ec0.j
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return k.n(engagementUiState, str, (WebView) obj);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                androidx.compose.ui.viewinterop.e.a(lVar2, mVarL, (z30.l) objE3, interfaceC3901q, 0, 0);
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
    public static final j0 l() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView m(Context context, z30.l lVar, Context it) {
        kotlin.jvm.internal.s.i(it, "it");
        WebView webView = new WebView(it);
        webView.clearCache(true);
        webView.clearHistory();
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.addJavascriptInterface(new w(context, lVar), "appInterface");
        webView.getSettings().setCacheMode(2);
        webView.setWebViewClient(new a());
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(EngagementUiState engagementUiState, String str, WebView it) {
        kotlin.jvm.internal.s.i(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String authToken = engagementUiState.getAuthToken();
        if (authToken == null) {
            authToken = "";
        }
        linkedHashMap.put("auth-token", authToken);
        it.loadUrl(str, linkedHashMap);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(o4.m mVar, String str, EngagementUiState engagementUiState, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, str, engagementUiState, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
