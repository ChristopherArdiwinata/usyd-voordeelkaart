package ge0;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C2571l2;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.rg;
import kotlin.ug;
import l30.j0;
import nl.kruidvat.customer.app.core.KVApp;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;

/* JADX INFO: compiled from: WebScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\u001a\u009f\u0001\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001ac\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aI\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010 \u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b$\u0010%\u001a#\u0010(\u001a\u00020\u0002*\u00020\u00022\u0006\u0010&\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010)\u001a\u001d\u0010+\u001a\u00020\u000e*\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0015\u0010-\u001a\u00020\u000e*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b-\u0010%\u001a\u000f\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/\u001a)\u00101\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u00100\u001a\u00020\u0002H\u0002¢\u0006\u0004\b1\u00102¨\u00067²\u0006\u000e\u00103\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00105\u001a\u0004\u0018\u00010\u00028\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00106\u001a\u0004\u0018\u00010\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "url", OTUXParamsKeys.OT_UX_TITLE, "Lv4/r1;", "titleColor", "Lkotlin/Function0;", "Ll30/j0;", "customToolbar", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "onBack", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "onShouldOverrideUrlLoading", "Lkotlin/Function1;", "onShouldInterceptRequest", "showNavigator", "Lna0/h;", "cartState", "Q", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;JLz30/p;JLz30/a;Lz30/p;Lz30/l;ZLna0/h;Lz3/q;III)V", "n", "(Lo4/m;Ljava/lang/String;ZLz30/p;Lz30/l;Lna0/h;Lz3/q;II)V", "canGoBack", "canGoForward", "onNext", "M", "(Lo4/m;ZZLz30/a;Lz30/a;Lz3/q;II)V", "Landroid/webkit/WebView;", "webView", "r0", "(Lna0/h;Landroid/webkit/WebView;)V", "l0", "(Ljava/lang/String;)Ljava/lang/String;", "o0", "(Ljava/lang/String;)Z", "name", "value", "k0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "baseUrl", "p0", "(Ljava/lang/String;Ljava/lang/String;)Z", "n0", "m0", "()Ljava/lang/String;", "originUrl", "q0", "(Landroid/webkit/WebView;Lna0/h;Ljava/lang/String;)V", "lastLoadedUrl", "lastStableUrl", "lastRequestedUrl", "lastHandledNativeUrl", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f32270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f32271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f32272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32273e;

        /* JADX INFO: renamed from: ge0.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0449a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f32274b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f32275c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f32276d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0449a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f32274b = c2512z;
                this.f32275c = list;
                this.f32276d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f32274b.h(aVar, this.f32275c, this.f32276d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        public a(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f32269a = interfaceC3848i2;
            this.f32270b = c2512z;
            this.f32271c = c2502p;
            this.f32272d = i11;
            this.f32273e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f32269a.getValue();
            long jI = this.f32270b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f32271c, list, linkedHashMap, this.f32272d);
            this.f32273e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new C0449a(this.f32270b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f32278c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f32277b = interfaceC3848i2;
            this.f32278c = c2502p;
        }

        public final void a() {
            this.f32277b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f32278c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<u5.i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f32279b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2512z c2512z) {
            super(1);
            this.f32279b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f32279b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f32281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f32282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ o4.m f32283e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC2607u2 f32284f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f32285g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ na0.h f32286h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32287i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Handler f32288j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.p f32289k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32290l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32291m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ n0 f32292n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32293o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32294p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f32295q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f32296r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.l f32297x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, o4.m mVar, InterfaceC2607u2 interfaceC2607u2, boolean z11, na0.h hVar, InterfaceC3848i2 interfaceC3848i22, Handler handler, z30.p pVar, InterfaceC3848i2 interfaceC3848i23, InterfaceC3848i2 interfaceC3848i24, n0 n0Var, InterfaceC3848i2 interfaceC3848i25, InterfaceC3848i2 interfaceC3848i26, InterfaceC3848i2 interfaceC3848i27, String str, z30.l lVar) {
            super(2);
            this.f32280b = interfaceC3848i2;
            this.f32281c = c2498l;
            this.f32282d = aVar;
            this.f32283e = mVar;
            this.f32284f = interfaceC2607u2;
            this.f32285g = z11;
            this.f32286h = hVar;
            this.f32287i = interfaceC3848i22;
            this.f32288j = handler;
            this.f32289k = pVar;
            this.f32290l = interfaceC3848i23;
            this.f32291m = interfaceC3848i24;
            this.f32292n = n0Var;
            this.f32293o = interfaceC3848i25;
            this.f32294p = interfaceC3848i26;
            this.f32295q = interfaceC3848i27;
            this.f32296r = str;
            this.f32297x = lVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if ((i11 & 3) == 2 && interfaceC3901q2.k()) {
                interfaceC3901q2.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f32280b.setValue(j0.f45804a);
            int helpersHashCode = this.f32281c.getHelpersHashCode();
            this.f32281c.d();
            C2498l c2498l = this.f32281c;
            interfaceC3901q2.Y(-1368734307);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            o4.m mVarM = C2571l2.m(this.f32283e, this.f32284f, EnumC2622y1.Vertical, false, false, null, null, 60, null);
            boolean zB = interfaceC3901q2.b(this.f32285g) | interfaceC3901q2.X(c2491fB);
            Object objE = interfaceC3901q2.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new e(this.f32285g, c2491fB);
                interfaceC3901q2.w(objE);
            }
            androidx.compose.ui.viewinterop.e.a(new f(this.f32286h, this.f32287i, this.f32288j, this.f32289k, this.f32290l, this.f32291m, this.f32292n, this.f32293o, this.f32294p, this.f32295q, this.f32296r, this.f32297x), c2498l.e(mVarM, c2491fA, (z30.l) objE), new g(this.f32292n, this.f32291m, this.f32295q), interfaceC3901q2, 0, 0);
            if (this.f32285g) {
                interfaceC3901q2.Y(-1358925381);
                m.Companion companion = o4.m.INSTANCE;
                Object objE2 = interfaceC3901q2.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = h.f32338a;
                    interfaceC3901q2.w(objE2);
                }
                q.M(c2498l.e(companion, c2491fB, (z30.l) objE2), q.t(this.f32294p), q.v(this.f32293o), new i(this.f32292n, this.f32294p), new j(this.f32292n, this.f32293o), interfaceC3901q, 0, 0);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(-1382033215);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.R();
            if (this.f32281c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f32282d, interfaceC3901q2, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WebScaffold.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f32298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f32299b;

        e(boolean z11, C2491f c2491f) {
            this.f32298a = z11;
            this.f32299b = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            if (this.f32298a) {
                InterfaceC2509w.b(constrainAs.getBottom(), this.f32299b.getTop(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WebScaffold.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<Context, ge0.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ na0.h f32300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f32301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Handler f32302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<Uri, Boolean, Boolean> f32303d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f32304e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f32305f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ n0<ge0.b> f32306g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f32307h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f32308i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f32309j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f32310k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.l<Uri, Boolean> f32311l;

        /* JADX INFO: compiled from: WebScaffold.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<String, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Handler f32312a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.p<Uri, Boolean, Boolean> f32313b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<String> f32314c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<String> f32315d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<String> f32316e;

            /* JADX INFO: renamed from: ge0.q$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WebScaffold.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class RunnableC0450a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ String f32317a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ z30.p<Uri, Boolean, Boolean> f32318b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<String> f32319c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<String> f32320d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<String> f32321e;

                /* JADX WARN: Multi-variable type inference failed */
                RunnableC0450a(String str, z30.p<? super Uri, ? super Boolean, Boolean> pVar, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<String> interfaceC3848i22, InterfaceC3848i2<String> interfaceC3848i23) {
                    this.f32317a = str;
                    this.f32318b = pVar;
                    this.f32319c = interfaceC3848i2;
                    this.f32320d = interfaceC3848i22;
                    this.f32321e = interfaceC3848i23;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    q.L(this.f32318b, this.f32319c, this.f32320d, this.f32321e, this.f32317a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Handler handler, z30.p<? super Uri, ? super Boolean, Boolean> pVar, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<String> interfaceC3848i22, InterfaceC3848i2<String> interfaceC3848i23) {
                this.f32312a = handler;
                this.f32313b = pVar;
                this.f32314c = interfaceC3848i2;
                this.f32315d = interfaceC3848i22;
                this.f32316e = interfaceC3848i23;
            }

            public final void a(String newUrl) {
                kotlin.jvm.internal.s.i(newUrl, "newUrl");
                this.f32312a.post(new RunnableC0450a(newUrl, this.f32313b, this.f32314c, this.f32315d, this.f32316e));
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(String str) {
                a(str);
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: WebScaffold.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b implements View.OnTouchListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ge0.b f32322a;

            b(ge0.b bVar) {
                this.f32322a = bVar;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                this.f32322a.performClick();
                int action = motionEvent.getAction();
                if (action == 0) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (action == 1 || action == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        }

        /* JADX INFO: compiled from: WebScaffold.kt */
        @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"ge0/q$f$c", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "", "isReload", "Ll30/j0;", "doUpdateVisitedHistory", "(Landroid/webkit/WebView;Ljava/lang/String;Z)V", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceRequest;", "request", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c extends WebViewClient {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.p<Uri, Boolean, Boolean> f32323a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<String> f32324b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<String> f32325c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<String> f32326d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ n0<ge0.b> f32327e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<Boolean> f32328f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<Boolean> f32329g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f32330h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ na0.h f32331i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<String> f32332j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ String f32333k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ z30.l<Uri, Boolean> f32334l;

            /* JADX WARN: Multi-variable type inference failed */
            c(z30.p<? super Uri, ? super Boolean, Boolean> pVar, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<String> interfaceC3848i22, InterfaceC3848i2<String> interfaceC3848i23, n0<ge0.b> n0Var, InterfaceC3848i2<Boolean> interfaceC3848i24, InterfaceC3848i2<Boolean> interfaceC3848i25, boolean z11, na0.h hVar, InterfaceC3848i2<String> interfaceC3848i26, String str, z30.l<? super Uri, Boolean> lVar) {
                this.f32323a = pVar;
                this.f32324b = interfaceC3848i2;
                this.f32325c = interfaceC3848i22;
                this.f32326d = interfaceC3848i23;
                this.f32327e = n0Var;
                this.f32328f = interfaceC3848i24;
                this.f32329g = interfaceC3848i25;
                this.f32330h = z11;
                this.f32331i = hVar;
                this.f32332j = interfaceC3848i26;
                this.f32333k = str;
                this.f32334l = lVar;
            }

            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
                super.doUpdateVisitedHistory(view, url, isReload);
                q.L(this.f32323a, this.f32324b, this.f32325c, this.f32326d, url);
                q.K(this.f32327e, this.f32328f, this.f32329g, view);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                q.L(this.f32323a, this.f32324b, this.f32325c, this.f32326d, url);
                String strH = q.H(url);
                if (strH != null && !x60.r.q0(strH) && q.o0(strH) && view != null) {
                    view.evaluateJavascript(this.f32333k, null);
                }
                q.K(this.f32327e, this.f32328f, this.f32329g, view);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                if (url == null) {
                    return;
                }
                String strL0 = q.l0(url);
                if (!kotlin.jvm.internal.s.e(strL0, url)) {
                    q.p(this.f32332j, strL0);
                    if (view != null) {
                        view.loadUrl(strL0);
                        return;
                    }
                    return;
                }
                q.L(this.f32323a, this.f32324b, this.f32325c, this.f32326d, strL0);
                if (this.f32330h && q.o0(strL0)) {
                    q.r0(this.f32331i, view);
                }
                q.K(this.f32327e, this.f32328f, this.f32329g, view);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                Uri url;
                if (request == null || (url = request.getUrl()) == null) {
                    return super.shouldInterceptRequest(view, request);
                }
                if (this.f32334l.invoke(url).booleanValue()) {
                    return null;
                }
                return super.shouldInterceptRequest(view, request);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri url;
                if (request != null && (url = request.getUrl()) != null) {
                    if (this.f32323a.invoke(url, Boolean.valueOf(request.isRedirect())).booleanValue()) {
                        String string = url.toString();
                        kotlin.jvm.internal.s.h(string, "toString(...)");
                        q.s(this.f32324b, q.l0(string));
                        q.I(this.f32326d, this.f32325c, view);
                        return true;
                    }
                    if (!request.isForMainFrame()) {
                        return false;
                    }
                    String string2 = url.toString();
                    kotlin.jvm.internal.s.h(string2, "toString(...)");
                    String strL0 = q.l0(string2);
                    if (!kotlin.jvm.internal.s.e(strL0, string2)) {
                        q.p(this.f32332j, strL0);
                        if (view != null) {
                            view.loadUrl(strL0);
                        }
                        return true;
                    }
                    q.L(this.f32323a, this.f32324b, this.f32325c, this.f32326d, strL0);
                }
                return false;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        f(na0.h hVar, InterfaceC3848i2<String> interfaceC3848i2, Handler handler, z30.p<? super Uri, ? super Boolean, Boolean> pVar, InterfaceC3848i2<String> interfaceC3848i22, InterfaceC3848i2<String> interfaceC3848i23, n0<ge0.b> n0Var, InterfaceC3848i2<Boolean> interfaceC3848i24, InterfaceC3848i2<Boolean> interfaceC3848i25, InterfaceC3848i2<String> interfaceC3848i26, String str, z30.l<? super Uri, Boolean> lVar) {
            this.f32300a = hVar;
            this.f32301b = interfaceC3848i2;
            this.f32302c = handler;
            this.f32303d = pVar;
            this.f32304e = interfaceC3848i22;
            this.f32305f = interfaceC3848i23;
            this.f32306g = n0Var;
            this.f32307h = interfaceC3848i24;
            this.f32308i = interfaceC3848i25;
            this.f32309j = interfaceC3848i26;
            this.f32310k = str;
            this.f32311l = lVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ge0.b invoke(Context context) {
            kotlin.jvm.internal.s.i(context, "context");
            ge0.b bVar = new ge0.b(context);
            na0.h hVar = this.f32300a;
            InterfaceC3848i2<String> interfaceC3848i2 = this.f32301b;
            Handler handler = this.f32302c;
            z30.p<Uri, Boolean, Boolean> pVar = this.f32303d;
            InterfaceC3848i2<String> interfaceC3848i22 = this.f32304e;
            InterfaceC3848i2<String> interfaceC3848i23 = this.f32305f;
            n0<ge0.b> n0Var = this.f32306g;
            InterfaceC3848i2<Boolean> interfaceC3848i24 = this.f32307h;
            InterfaceC3848i2<Boolean> interfaceC3848i25 = this.f32308i;
            InterfaceC3848i2<String> interfaceC3848i26 = this.f32309j;
            String str = this.f32310k;
            z30.l<Uri, Boolean> lVar = this.f32311l;
            boolean zE = kotlin.jvm.internal.s.e(KVApp.INSTANCE.get().E(aa0.a.ShouldEnableSpartacusWebViewLocalStorage), Boolean.TRUE);
            if (!zE && q.o0(q.B(interfaceC3848i2))) {
                q.q0(bVar, hVar, q.B(interfaceC3848i2));
            }
            bVar.getSettings().setJavaScriptEnabled(true);
            bVar.getSettings().setDomStorageEnabled(true);
            bVar.getSettings().setSupportZoom(true);
            bVar.getSettings().setLoadWithOverviewMode(true);
            bVar.getSettings().setUseWideViewPort(true);
            bVar.addJavascriptInterface(new ge0.a(context), "AnalyticsWebInterface");
            bVar.addJavascriptInterface(new i0(new a(handler, pVar, interfaceC3848i22, interfaceC3848i2, interfaceC3848i23)), "WebViewNavigationInterface");
            bVar.setNestedScrollingEnabled(true);
            bVar.setOnTouchListener(new b(bVar));
            bVar.setWebViewClient(new c(pVar, interfaceC3848i22, interfaceC3848i2, interfaceC3848i23, n0Var, interfaceC3848i24, interfaceC3848i25, zE, hVar, interfaceC3848i26, str, lVar));
            bVar.setWebChromeClient(new WebChromeClient());
            return bVar;
        }
    }

    /* JADX INFO: compiled from: WebScaffold.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<ge0.b, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0<ge0.b> f32335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f32336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f32337c;

        g(n0<ge0.b> n0Var, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<String> interfaceC3848i22) {
            this.f32335a = n0Var;
            this.f32336b = interfaceC3848i2;
            this.f32337c = interfaceC3848i22;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(ge0.b webView) {
            kotlin.jvm.internal.s.i(webView, "webView");
            this.f32335a.f45123a = webView;
            String strL0 = q.l0(q.E(this.f32336b));
            String url = webView.getUrl();
            if (url == null || x60.r.q0(url) || !(kotlin.jvm.internal.s.e(url, strL0) || kotlin.jvm.internal.s.e(q.o(this.f32337c), strL0))) {
                q.p(this.f32337c, strL0);
                webView.loadUrl(strL0);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ge0.b bVar) {
            a(bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WebScaffold.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f32338a = new h();

        h() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WebScaffold.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0<ge0.b> f32339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f32340b;

        i(n0<ge0.b> n0Var, InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f32339a = n0Var;
            this.f32340b = interfaceC3848i2;
        }

        public final void a() {
            ge0.b bVar;
            if (!q.t(this.f32340b) || (bVar = this.f32339a.f45123a) == null) {
                return;
            }
            bVar.goBack();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WebScaffold.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0<ge0.b> f32341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f32342b;

        j(n0<ge0.b> n0Var, InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f32341a = n0Var;
            this.f32342b = interfaceC3848i2;
        }

        public final void a() {
            ge0.b bVar;
            if (!q.v(this.f32342b) || (bVar = this.f32341a.f45123a) == null) {
                return;
            }
            bVar.goForward();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ge0/q$k", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f32343a;

        public k(n0 n0Var) {
            this.f32343a = n0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.InterfaceC3805c1
        public void d() {
            ge0.b bVar = (ge0.b) this.f32343a.f45123a;
            if (bVar != null) {
                bVar.stopLoading();
            }
            ge0.b bVar2 = (ge0.b) this.f32343a.f45123a;
            if (bVar2 != null) {
                bVar2.destroy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 A(String str) {
        return C3886n5.e(str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String B(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void C(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 D(String str) {
        return C3886n5.e(str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String E(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void F(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 G() {
        return C3886n5.e(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String H(String str) {
        if (str == null || x60.r.q0(str)) {
            return null;
        }
        return l0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void I(kotlin.InterfaceC3848i2<java.lang.String> r1, kotlin.InterfaceC3848i2<java.lang.String> r2, android.webkit.WebView r3) {
        /*
            if (r3 == 0) goto L19
            java.lang.String r3 = r3.getUrl()
            if (r3 == 0) goto L19
            boolean r0 = n0(r3)
            if (r0 != 0) goto Lf
            goto L10
        Lf:
            r3 = 0
        L10:
            if (r3 == 0) goto L19
            java.lang.String r3 = l0(r3)
            if (r3 == 0) goto L19
            goto L1d
        L19:
            java.lang.String r3 = E(r1)
        L1d:
            C(r2, r3)
            F(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ge0.q.I(z3.i2, z3.i2, android.webkit.WebView):void");
    }

    private static final boolean J(z30.p<? super Uri, ? super Boolean, Boolean> pVar, InterfaceC3848i2<String> interfaceC3848i2, String str) {
        String strH = H(str);
        if (strH == null || n0(strH) || !o0(strH)) {
            return false;
        }
        if (kotlin.jvm.internal.s.e(r(interfaceC3848i2), strH)) {
            return true;
        }
        boolean zBooleanValue = pVar.invoke(Uri.parse(strH), Boolean.FALSE).booleanValue();
        if (zBooleanValue) {
            s(interfaceC3848i2, strH);
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void K(n0<ge0.b> n0Var, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<Boolean> interfaceC3848i22, WebView webView) {
        boolean z11 = false;
        w(interfaceC3848i2, webView != null && webView.canGoForward());
        if (webView != null && webView.canGoBack()) {
            z11 = true;
        }
        u(interfaceC3848i22, z11);
        n0Var.f45123a = webView instanceof ge0.b ? (ge0.b) webView : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(z30.p<? super Uri, ? super Boolean, Boolean> pVar, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<String> interfaceC3848i22, InterfaceC3848i2<String> interfaceC3848i23, String str) {
        String strH = H(str);
        if (strH == null || n0(strH) || J(pVar, interfaceC3848i2, strH)) {
            return;
        }
        s(interfaceC3848i2, null);
        C(interfaceC3848i22, strH);
        F(interfaceC3848i23, strH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void M(o4.m r22, boolean r23, boolean r24, final z30.a<l30.j0> r25, final z30.a<l30.j0> r26, kotlin.InterfaceC3901q r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ge0.q.M(o4.m, boolean, boolean, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(o4.m mVar, boolean z11, boolean z12, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        M(mVar, z11, z12, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Q(o4.m r31, final java.lang.String r32, final java.lang.String r33, final long r34, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r36, long r37, final z30.a<l30.j0> r39, final z30.p<? super android.net.Uri, ? super java.lang.Boolean, java.lang.Boolean> r40, final z30.l<? super android.net.Uri, java.lang.Boolean> r41, boolean r42, final na0.h r43, kotlin.InterfaceC3901q r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ge0.q.Q(o4.m, java.lang.String, java.lang.String, long, z30.p, long, z30.a, z30.p, z30.l, boolean, na0.h, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(z30.p pVar, String str, long j11, long j12, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-328924943, i11, -1, "nl.kruidvat.customer.app.ui.web.WebScaffold.<anonymous> (WebScaffold.kt:102)");
            }
            if (pVar != null) {
                interfaceC3901q.Y(2112455770);
                pVar.invoke(interfaceC3901q, 0);
                interfaceC3901q.R();
            } else if (str != null) {
                interfaceC3901q.Y(2112582281);
                ug.c(n2.j.d(x3.h(o4.m.INSTANCE, 0.0f, 1, null), j11, null, 2, null), str, null, null, null, null, false, j11, j11, l6.i.j(0), l6.i.j(16), null, false, null, j12, null, false, aVar, null, interfaceC3901q, 805306368, 6, 374908);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(2113187308);
                rg.h(n2.j.d(x3.h(o4.m.INSTANCE, 0.0f, 1, null), j11, null, 2, null), j11, false, null, null, null, null, 0L, null, false, null, aVar, interfaceC3901q, 0, 0, 2044);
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
    public static final j0 S(String str, boolean z11, z30.p pVar, z30.l lVar, na0.h hVar, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(764212988, i12, -1, "nl.kruidvat.customer.app.ui.web.WebScaffold.<anonymous> (WebScaffold.kt:135)");
            }
            n(x3.f(e3.q(o4.m.INSTANCE, e3.k(it, (l6.u) interfaceC3901q.Q(c1.n())), it.getTop(), e3.j(it, (l6.u) interfaceC3901q.Q(c1.n())), l6.i.j(0)), 0.0f, 1, null), str, z11, pVar, lVar, hVar, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T(o4.m mVar, String str, String str2, long j11, z30.p pVar, long j12, z30.a aVar, z30.p pVar2, z30.l lVar, boolean z11, na0.h hVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        Q(mVar, str, str2, j11, pVar, j12, aVar, pVar2, lVar, z11, hVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    private static final String k0(String str, String str2, String str3) {
        if (!o0(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str4 : uri.getQueryParameterNames()) {
            if (!kotlin.jvm.internal.s.e(str4, str2)) {
                List<String> queryParameters = uri.getQueryParameters(str4);
                kotlin.jvm.internal.s.h(queryParameters, "getQueryParameters(...)");
                Iterator<T> it = queryParameters.iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str4, (String) it.next());
                }
            }
        }
        builderClearQuery.appendQueryParameter(str2, str3);
        String string = builderClearQuery.build().toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l0(String str) {
        return k0(str, "isMobileView", "true");
    }

    private static final String m0() {
        return "(function() {\n    function notifyUrlChanged() {\n        try {\n            window.WebViewNavigationInterface.onUrlChanged(window.location.href);\n        } catch (e) {}\n    }\n\n    if (window.__kvHistoryObserverInstalled__) {\n        notifyUrlChanged();\n        return;\n    }\n\n    window.__kvHistoryObserverInstalled__ = true;\n\n    var originalPushState = history.pushState;\n    var originalReplaceState = history.replaceState;\n\n    history.pushState = function() {\n        var result = originalPushState.apply(history, arguments);\n        notifyUrlChanged();\n        return result;\n    };\n\n    history.replaceState = function() {\n        var result = originalReplaceState.apply(history, arguments);\n        notifyUrlChanged();\n        return result;\n    };\n\n    window.addEventListener('popstate', notifyUrlChanged);\n    window.addEventListener('hashchange', notifyUrlChanged);\n\n    notifyUrlChanged();\n})();";
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Type inference failed for: r10v16, types: [T, ge0.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r29, final java.lang.String r30, boolean r31, final z30.p<? super android.net.Uri, ? super java.lang.Boolean, java.lang.Boolean> r32, final z30.l<? super android.net.Uri, java.lang.Boolean> r33, final na0.h r34, kotlin.InterfaceC3901q r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ge0.q.n(o4.m, java.lang.String, boolean, z30.p, z30.l, na0.h, z3.q, int, int):void");
    }

    private static final boolean n0(String str) {
        return x60.r.H(str, "about:blank", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o0(String str) {
        return str != null && p0(str, (String) KVApp.INSTANCE.get().E(aa0.a.WebViewBaseURL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    private static final boolean p0(String str, String str2) {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        if (str2 != null && !x60.r.q0(str2)) {
            Uri uri = Uri.parse(str);
            Uri uri2 = Uri.parse(str2);
            String scheme = uri.getScheme();
            String lowerCase4 = null;
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String scheme2 = uri2.getScheme();
            if (scheme2 != null) {
                lowerCase2 = scheme2.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(lowerCase2, "toLowerCase(...)");
            } else {
                lowerCase2 = null;
            }
            String host = uri.getHost();
            if (host != null) {
                lowerCase3 = host.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(lowerCase3, "toLowerCase(...)");
            } else {
                lowerCase3 = null;
            }
            String host2 = uri2.getHost();
            if (host2 != null) {
                lowerCase4 = host2.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(lowerCase4, "toLowerCase(...)");
            }
            if (lowerCase != null && lowerCase2 != null && lowerCase3 != null && lowerCase4 != null && kotlin.jvm.internal.s.e(lowerCase, lowerCase2) && kotlin.jvm.internal.s.e(lowerCase3, lowerCase4)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 q() {
        return C3886n5.e(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q0(android.webkit.WebView r8, na0.h r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ge0.q.q0(android.webkit.WebView, na0.h, java.lang.String):void");
    }

    private static final String r(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(na0.h hVar, WebView webView) {
        String strN;
        Cart cart;
        KVApp.Companion companion = KVApp.INSTANCE;
        Token storedToken = OAuthManagerExtKt.getStoredToken(companion.getOauth());
        String accessToken = storedToken != null ? storedToken.getAccessToken() : null;
        boolean z11 = companion.getUser() != null;
        String str = (String) companion.get().E(aa0.a.BaseSiteId);
        String guid = (hVar == null || (cart = hVar.getCart()) == null) ? null : cart.getGuid();
        if (z11) {
            strN = x60.r.n("\n        (function() {\n            window.localStorage.setItem(\n                'spartacus⚿⚿auth',\n                '{\"token\":{\"access_token\":\"" + accessToken + "\"},\"userId\":\"current\"}'\n            );\n        })();\n        ");
        } else {
            strN = x60.r.n("\n        (function() {\n            window.localStorage.setItem(\n                'spartacus⚿⚿auth',\n                '{\"token\":{},\"userId\":\"anonymous\"}'\n            );\n            window.localStorage.setItem(\n                'spartacus⚿" + str + "⚿cart',\n                '{\"active\":\"" + guid + "\"}'\n            );\n        })();\n        ");
        }
        if (webView != null) {
            webView.evaluateJavascript(strN, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void u(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void w(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 x(n0 n0Var, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        return new k(n0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float y(n0 n0Var, float f11) {
        ge0.b bVar = (ge0.b) n0Var.f45123a;
        if (bVar == null) {
            return 0.0f;
        }
        bVar.scrollTo(0, b40.a.e(f40.k.m(bVar.getScrollY() - f11, 0.0f, bVar.getVerticalScrollRange())));
        return r1 - bVar.getScrollY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(o4.m mVar, String str, boolean z11, z30.p pVar, z30.l lVar, na0.h hVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(mVar, str, z11, pVar, lVar, hVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
