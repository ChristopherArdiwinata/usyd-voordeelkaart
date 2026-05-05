package e10;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.C3342i6;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n5.g;
import t2.x3;
import t2.y;
import z30.p;

/* JADX INFO: compiled from: waitingRoom.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001aE\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001am\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u000eH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c²\u0006\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "waitingRoomUrl", "waitingRoomToken", "Lkotlin/Function0;", "Ll30/j0;", "onQueuePassed", "onVisible", "l", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz30/a;Lz30/a;Lz3/q;II)V", "waitingRoomHtml", "Le10/b;", "waitingRoomJSInterface", "Lkotlin/Function1;", "Landroid/webkit/WebView;", "onWebViewCreated", "onExternalLinkClicked", "", "onLoadingStateChanged", "w", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Le10/b;Lz30/l;Lz30/l;Lz30/l;Lz3/q;II)V", "", "expirationTimeMin", m20.a.f49006c, "(Ljava/lang/String;Ljava/lang/String;I)V", "webView", "isLoading", "waiting-room_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: compiled from: waitingRoom.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.waiting_room.composable.WaitingRoomKt$WaitingRoom$1$1", f = "waitingRoom.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f24672b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z30.a<j0> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24672b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f24672b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f24671a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f24672b.invoke();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"e10/n$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f24673a;

        public b(InterfaceC3848i2 interfaceC3848i2) {
            this.f24673a = interfaceC3848i2;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            WebView webViewM = n.m(this.f24673a);
            if (webViewM != null) {
                webViewM.destroy();
            }
        }
    }

    /* JADX INFO: compiled from: waitingRoom.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"e10/n$c", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "Landroid/graphics/Bitmap;", "favicon", "Ll30/j0;", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e10.b f24675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<String, j0> f24676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, j0> f24677d;

        /* JADX WARN: Multi-variable type inference failed */
        c(String str, e10.b bVar, z30.l<? super String, j0> lVar, z30.l<? super Boolean, j0> lVar2) {
            this.f24674a = str;
            this.f24675b = bVar;
            this.f24676c = lVar;
            this.f24677d = lVar2;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            this.f24677d.invoke(Boolean.FALSE);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            this.f24677d.invoke(Boolean.TRUE);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Log.d("CLICKED URL", "URL: " + url + ", waitingRoomUrl: " + this.f24674a);
            if (this.f24675b.getQueuePassed()) {
                return true;
            }
            if (url == null || s.e(url, this.f24674a)) {
                return false;
            }
            this.f24676c.invoke(url);
            return true;
        }
    }

    /* JADX INFO: compiled from: waitingRoom.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"e10/n$d", "Landroid/webkit/WebChromeClient;", "Landroid/graphics/Bitmap;", "getDefaultVideoPoster", "()Landroid/graphics/Bitmap;", "Landroid/webkit/ConsoleMessage;", "consoleMessage", "", "onConsoleMessage", "(Landroid/webkit/ConsoleMessage;)Z", "Landroid/webkit/WebView;", "view", "", "newProgress", "Ll30/j0;", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends WebChromeClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, j0> f24678a;

        /* JADX WARN: Multi-variable type inference failed */
        d(z30.l<? super Boolean, j0> lVar) {
            this.f24678a = lVar;
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            this.f24678a.invoke(Boolean.valueOf(newProgress < 100));
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"e10/n$e", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f24679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1415v f24680b;

        public e(LifecycleOwner lifecycleOwner, InterfaceC1415v interfaceC1415v) {
            this.f24679a = lifecycleOwner;
            this.f24680b = interfaceC1415v;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f24679a.getLifecycle().d(this.f24680b);
        }
    }

    /* JADX INFO: compiled from: waitingRoom.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24681a;

        static {
            int[] iArr = new int[Lifecycle.a.values().length];
            try {
                iArr[Lifecycle.a.ON_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24681a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(String str, String str2, WebView webView) {
        s.i(webView, "webView");
        E(str, str2, 0, 4, null);
        webView.loadUrl(str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(o4.m mVar, String str, String str2, e10.b bVar, z30.l lVar, z30.l lVar2, z30.l lVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        w(mVar, str, str2, bVar, lVar, lVar2, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void D(String str, String str2, int i11) {
        CookieManager cookieManager = CookieManager.getInstance();
        Date date = new Date();
        date.setTime(date.getTime() + ((long) (i11 * 60000)));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
        cookieManager.setCookie(str, "X-Waiting-Room-Token=" + str2 + "; expires=" + simpleDateFormat.format(date) + "; path=/; domain=" + Uri.parse(str).getHost() + "; secure; SameSite=None");
        cookieManager.flush();
    }

    static /* synthetic */ void E(String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 60;
        }
        D(str, str2, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(o4.m mVar, final String waitingRoomUrl, final String waitingRoomToken, final z30.a<j0> onQueuePassed, final z30.a<j0> onVisible, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        o4.m mVar4;
        boolean z11;
        int i14;
        final InterfaceC3848i2 interfaceC3848i2;
        s.i(waitingRoomUrl, "waitingRoomUrl");
        s.i(waitingRoomToken, "waitingRoomToken");
        s.i(onQueuePassed, "onQueuePassed");
        s.i(onVisible, "onVisible");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-247800349);
        int i15 = i12 & 1;
        if (i15 != 0) {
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
            i13 |= interfaceC3901qJ.X(waitingRoomUrl) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(waitingRoomToken) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onQueuePassed) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onVisible) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar5 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-247800349, i13, -1, "com.ovolab.waiting_room.composable.WaitingRoom (waitingRoom.kt:42)");
            }
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.TRUE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = new e10.b(onQueuePassed);
                interfaceC3901qJ.w(objE3);
            }
            e10.b bVar = (e10.b) objE3;
            j0 j0Var = j0.f45804a;
            boolean z12 = (i13 & 57344) == 16384;
            Object objE4 = interfaceC3901qJ.E();
            if (z12 || objE4 == companion.a()) {
                objE4 = new a(onVisible, null);
                interfaceC3901qJ.w(objE4);
            }
            C3833g1.f(j0Var, (p) objE4, interfaceC3901qJ, 6);
            o4.m mVarF = x3.f(mVar5, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.e(), false);
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarF);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            p<n5.g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            o4.m mVarF2 = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = new z30.l() { // from class: e10.c
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.s(interfaceC3848i22, (WebView) obj);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            z30.l lVar = (z30.l) objE5;
            boolean zG = interfaceC3901qJ.G(context);
            Object objE6 = interfaceC3901qJ.E();
            if (zG || objE6 == companion.a()) {
                objE6 = new z30.l() { // from class: e10.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.t(context, (String) obj);
                    }
                };
                interfaceC3901qJ.w(objE6);
            }
            z30.l lVar2 = (z30.l) objE6;
            Object objE7 = interfaceC3901qJ.E();
            if (objE7 == companion.a()) {
                objE7 = new z30.l() { // from class: e10.f
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.u(interfaceC3848i23, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901qJ.w(objE7);
            }
            w(mVarF2, waitingRoomUrl, waitingRoomToken, bVar, lVar, lVar2, (z30.l) objE7, interfaceC3901qJ, (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 1597446 | (i13 & 896), 0);
            if (q(interfaceC3848i23)) {
                interfaceC3901qJ.Y(352262578);
                mVar4 = mVar5;
                i14 = 0;
                z11 = true;
                C3342i6.l(null, 0L, 0.0f, 0L, 0, interfaceC3901qJ, 0, 31);
            } else {
                mVar4 = mVar5;
                z11 = true;
                i14 = 0;
                interfaceC3901qJ.Y(349617317);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            WebView webViewM = m(interfaceC3848i22);
            boolean z13 = (webViewM == null || webViewM.canGoBack() != z11) ? i14 : z11;
            Object objE8 = interfaceC3901qJ.E();
            if (objE8 == companion.a()) {
                interfaceC3848i2 = interfaceC3848i22;
                objE8 = new z30.a() { // from class: e10.g
                    @Override // z30.a
                    public final Object invoke() {
                        return n.v(interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE8);
            } else {
                interfaceC3848i2 = interfaceC3848i22;
            }
            d0.d.a(z13, (z30.a) objE8, interfaceC3901qJ, 48, i14);
            Object objE9 = interfaceC3901qJ.E();
            if (objE9 == companion.a()) {
                objE9 = new z30.l() { // from class: e10.h
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.n(interfaceC3848i2, (C3812d1) obj);
                    }
                };
                interfaceC3901qJ.w(objE9);
            }
            C3833g1.c(j0Var, (z30.l) objE9, interfaceC3901qJ, 54);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: e10.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n.o(mVar3, waitingRoomUrl, waitingRoomToken, onQueuePassed, onVisible, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView m(InterfaceC3848i2<WebView> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 n(InterfaceC3848i2 interfaceC3848i2, C3812d1 DisposableEffect) {
        s.i(DisposableEffect, "$this$DisposableEffect");
        return new b(interfaceC3848i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(o4.m mVar, String str, String str2, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, str, str2, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void p(InterfaceC3848i2<WebView> interfaceC3848i2, WebView webView) {
        interfaceC3848i2.setValue(webView);
    }

    private static final boolean q(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void r(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(InterfaceC3848i2 interfaceC3848i2, WebView createdWebView) {
        s.i(createdWebView, "createdWebView");
        p(interfaceC3848i2, createdWebView);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(Context context, String url) {
        s.i(url, "url");
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        r(interfaceC3848i2, z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(InterfaceC3848i2 interfaceC3848i2) {
        WebView webViewM = m(interfaceC3848i2);
        if (webViewM != null) {
            webViewM.goBack();
        }
        return j0.f45804a;
    }

    private static final void w(o4.m mVar, final String str, final String str2, final e10.b bVar, final z30.l<? super WebView, j0> lVar, final z30.l<? super String, j0> lVar2, final z30.l<? super Boolean, j0> lVar3, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        z30.l<? super WebView, j0> lVar4;
        z30.l<? super String, j0> lVar5;
        z30.l<? super Boolean, j0> lVar6;
        final String str3;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        int i14;
        boolean z11;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1705397249);
        int i15 = i12 & 1;
        if (i15 != 0) {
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(bVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            lVar4 = lVar;
            i13 |= interfaceC3901qJ.G(lVar4) ? 16384 : 8192;
        } else {
            lVar4 = lVar;
        }
        if ((196608 & i11) == 0) {
            lVar5 = lVar2;
            i13 |= interfaceC3901qJ.G(lVar5) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        } else {
            lVar5 = lVar2;
        }
        if ((1572864 & i11) == 0) {
            lVar6 = lVar3;
            i13 |= interfaceC3901qJ.G(lVar6) ? 1048576 : 524288;
        } else {
            lVar6 = lVar3;
        }
        if (interfaceC3901qJ.q((i13 & 599187) != 599186, i13 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1705397249, i13, -1, "com.ovolab.waiting_room.composable.WaitingRoomWebView (waitingRoom.kt:99)");
            }
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) interfaceC3901qJ.Q(v8.c.c());
            int i16 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            int i17 = i13 & 896;
            boolean zG = (i16 == 32) | (i17 == 256) | interfaceC3901qJ.G(lifecycleOwner);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: e10.j
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.x(lifecycleOwner, str, str2, (C3812d1) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3833g1.c(lifecycleOwner, (z30.l) objE, interfaceC3901qJ, 0);
            boolean zG2 = interfaceC3901qJ.G(context) | ((57344 & i13) == 16384) | interfaceC3901qJ.G(bVar) | (i16 == 32) | ((458752 & i13) == 131072) | ((3670016 & i13) == 1048576);
            Object objE2 = interfaceC3901qJ.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                i14 = i13;
                final z30.l<? super WebView, j0> lVar7 = lVar4;
                final z30.l<? super String, j0> lVar8 = lVar5;
                final z30.l<? super Boolean, j0> lVar9 = lVar6;
                z11 = false;
                z30.l lVar10 = new z30.l() { // from class: e10.k
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.z(context, lVar7, bVar, str, lVar8, lVar9, (Context) obj);
                    }
                };
                str3 = str;
                interfaceC3901qJ.w(lVar10);
                objE2 = lVar10;
            } else {
                str3 = str;
                i14 = i13;
                z11 = false;
            }
            z30.l lVar11 = (z30.l) objE2;
            boolean z12 = (i16 == 32 ? true : z11) | (i17 != 256 ? z11 : true);
            Object objE3 = interfaceC3901qJ.E();
            if (z12 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.l() { // from class: e10.l
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.A(str3, str2, (WebView) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            o4.m mVar5 = mVar4;
            androidx.compose.ui.viewinterop.e.a(lVar11, mVar5, (z30.l) objE3, interfaceC3901qJ, (i14 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            str3 = str;
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final String str4 = str3;
            interfaceC3878m4M.a(new p() { // from class: e10.m
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n.B(mVar3, str4, str2, bVar, lVar, lVar2, lVar3, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 x(LifecycleOwner lifecycleOwner, final String str, final String str2, C3812d1 DisposableEffect) {
        s.i(DisposableEffect, "$this$DisposableEffect");
        InterfaceC1415v interfaceC1415v = new InterfaceC1415v() { // from class: e10.d
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner2, Lifecycle.a aVar) {
                n.y(str, str2, lifecycleOwner2, aVar);
            }
        };
        lifecycleOwner.getLifecycle().a(interfaceC1415v);
        return new e(lifecycleOwner, interfaceC1415v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(String str, String str2, LifecycleOwner lifecycleOwner, Lifecycle.a event) {
        s.i(lifecycleOwner, "<unused var>");
        s.i(event, "event");
        int i11 = f.f24681a[event.ordinal()];
        if (i11 == 1) {
            CookieManager.getInstance().flush();
        } else {
            if (i11 != 2) {
                return;
            }
            E(str, str2, 0, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView z(Context context, z30.l lVar, e10.b bVar, String str, z30.l lVar2, z30.l lVar3, Context it) {
        s.i(it, "it");
        WebView webView = new WebView(context);
        CookieManager.getInstance().setAcceptCookie(true);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        lVar.invoke(webView);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setGeolocationEnabled(true);
        settings.setAllowContentAccess(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        webView.addJavascriptInterface(bVar, "appInterface");
        webView.setWebViewClient(new c(str, bVar, lVar2, lVar3));
        webView.setWebChromeClient(new d(lVar3));
        return webView;
    }
}
