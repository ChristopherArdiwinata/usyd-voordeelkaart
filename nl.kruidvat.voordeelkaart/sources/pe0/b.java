package pe0;

import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.LogLevel;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTEventListener;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import f70.a0;
import f70.b2;
import f70.e1;
import f70.k;
import f70.l0;
import f70.o0;
import f70.w2;
import i70.b0;
import i70.g;
import i70.h;
import i70.i;
import i70.p0;
import java.util.Map;
import kj0.a;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: OneTrustManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0004J\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00152\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u0019\u0010%\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0004J\u0019\u0010.\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010-2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010-2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b4\u00103J!\u00105\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010-2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b5\u00103J!\u00106\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010-2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b6\u00103R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b@\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00100D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00100H8\u0006¢\u0006\f\n\u0004\b\u0011\u0010I\u001a\u0004\bJ\u0010KR$\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010S¨\u0006T"}, d2 = {"Lpe0/b;", "Lcom/onetrust/otpublishers/headless/Public/OTEventListener;", "Lkj0/a;", "<init>", "()V", "Lpe0/a;", "oneTrustConfig", "Ll30/j0;", "n", "(Lpe0/a;)V", "Lf70/b2;", "g", "()Lf70/b2;", "m", "Lpe0/c;", "sdkIdKey", "", "f", "(Lpe0/c;)Z", "Landroidx/appcompat/app/c;", "activity", "Lkotlin/Function1;", "callback", "j", "(Landroidx/appcompat/app/c;Lz30/l;)V", "onDone", "Lkotlin/Function0;", "onNotPresented", "k", "(Landroidx/appcompat/app/c;Lz30/l;Lz30/a;)V", "Lcom/onetrust/otpublishers/headless/Public/OTUIDisplayReason/OTUIDisplayReason;", "p0", "onShowBanner", "(Lcom/onetrust/otpublishers/headless/Public/OTUIDisplayReason/OTUIDisplayReason;)V", "onHideBanner", "onBannerClickedAcceptAll", "onBannerClickedRejectAll", "onShowPreferenceCenter", "onHidePreferenceCenter", "onPreferenceCenterAcceptAll", "onPreferenceCenterRejectAll", "onPreferenceCenterConfirmChoices", "onShowVendorList", "onHideVendorList", "onVendorConfirmChoices", "", "allSDKViewsDismissed", "(Ljava/lang/String;)V", "", "p1", "onVendorListVendorConsentChanged", "(Ljava/lang/String;I)V", "onVendorListVendorLegitimateInterestChanged", "onPreferenceCenterPurposeConsentChanged", "onPreferenceCenterPurposeLegitimateInterestChanged", "Lf70/a0;", "b", "Lf70/a0;", "job", "Lf70/o0;", "c", "Lf70/o0;", "coroutineScope", "Lle0/e;", "d", "Ll30/m;", "()Lle0/e;", "criteoUseCase", "Li70/b0;", "e", "Li70/b0;", "_isStarted", "Li70/p0;", "Li70/p0;", "i", "()Li70/p0;", "isStarted", "Lz30/l;", "oneTrustCallback", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "h", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "Lpe0/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends OTEventListener implements kj0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f61408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final a0 job;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final o0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final m criteoUseCase;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final b0<Boolean> _isStarted;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final p0<Boolean> isStarted;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static l<? super Boolean, j0> oneTrustCallback;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static OTPublishersHeadlessSDK otPublishersHeadlessSDK;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static OneTrustConfig oneTrustConfig;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f61417j;

    /* JADX INFO: compiled from: OneTrustManager.kt */
    @f(c = "nl.kruidvat.customer.onetrust.OneTrustManager$1", f = "OneTrustManager.kt", l = {76}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61418a;

        /* JADX INFO: renamed from: pe0.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OneTrustManager.kt */
        @f(c = "nl.kruidvat.customer.onetrust.OneTrustManager$1$2", f = "OneTrustManager.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Laa0/c;", "it", "Ll30/j0;", "<anonymous>", "(Laa0/c;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0944a extends kotlin.coroutines.jvm.internal.m implements p<aa0.c, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61419a;

            C0944a(Continuation<? super C0944a> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(aa0.c cVar, Continuation<? super j0> continuation) {
                return ((C0944a) create(cVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0944a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f61419a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                b bVar = b.f61408a;
                KVApp.Companion companion = KVApp.INSTANCE;
                b.otPublishersHeadlessSDK = new OTPublishersHeadlessSDK(companion.get());
                String str = (String) companion.get().E(aa0.a.OneTrustAppIdSecret);
                String str2 = (String) companion.get().E(aa0.a.OneTrustCDNLocation);
                Map map = (Map) companion.get().E(aa0.a.OneTrustLanguageCode);
                String str3 = map != null ? (String) map.get(nl.kruidvat.customer.app.core.b.c()) : null;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str3;
                Map mapI = (Map) companion.get().E(aa0.a.OneTrustSDKIds);
                if (mapI == null) {
                    mapI = r0.i();
                }
                Map map2 = mapI;
                Boolean bool = (Boolean) companion.get().E(aa0.a.OneTrustEnabled);
                OneTrustConfig oneTrustConfig = new OneTrustConfig(str, str2, str4, map2, bool != null ? bool.booleanValue() : false);
                b.f61408a.n(oneTrustConfig);
                b.oneTrustConfig = oneTrustConfig;
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: pe0.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0945b implements g<aa0.c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g f61420a;

            /* JADX INFO: renamed from: pe0.b$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0946a<T> implements h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h f61421a;

                /* JADX INFO: renamed from: pe0.b$a$b$a$a, reason: collision with other inner class name */
                @f(c = "nl.kruidvat.customer.onetrust.OneTrustManager$1$invokeSuspend$$inlined$filter$1$2", f = "OneTrustManager.kt", l = {50}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C0947a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f61422a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f61423b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f61424c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f61425d;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f61427f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f61428g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    int f61429h;

                    public C0947a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f61422a = obj;
                        this.f61423b |= Integer.MIN_VALUE;
                        return C0946a.this.emit(null, this);
                    }
                }

                public C0946a(h hVar) {
                    this.f61421a = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof pe0.b.a.C0945b.C0946a.C0947a
                        if (r0 == 0) goto L13
                        r0 = r7
                        pe0.b$a$b$a$a r0 = (pe0.b.a.C0945b.C0946a.C0947a) r0
                        int r1 = r0.f61423b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f61423b = r1
                        goto L18
                    L13:
                        pe0.b$a$b$a$a r0 = new pe0.b$a$b$a$a
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.f61422a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f61423b
                        r3 = 1
                        if (r2 == 0) goto L39
                        if (r2 != r3) goto L31
                        java.lang.Object r6 = r0.f61428g
                        i70.h r6 = (i70.h) r6
                        java.lang.Object r6 = r0.f61425d
                        pe0.b$a$b$a$a r6 = (pe0.b.a.C0945b.C0946a.C0947a) r6
                        l30.v.b(r7)
                        goto L69
                    L31:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L39:
                        l30.v.b(r7)
                        i70.h r7 = r5.f61421a
                        r2 = r6
                        aa0.c r2 = (aa0.c) r2
                        aa0.c r4 = aa0.c.LOADED
                        if (r2 != r4) goto L69
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f61424c = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                        r0.f61425d = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f61427f = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r7)
                        r0.f61428g = r2
                        r2 = 0
                        r0.f61429h = r2
                        r0.f61423b = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L69
                        return r1
                    L69:
                        l30.j0 r6 = l30.j0.f45804a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: pe0.b.a.C0945b.C0946a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0945b(g gVar) {
                this.f61420a = gVar;
            }

            @Override // i70.g
            public Object collect(h<? super aa0.c> hVar, Continuation continuation) {
                Object objCollect = this.f61420a.collect(new C0946a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f61418a;
            if (i11 == 0) {
                v.b(obj);
                g gVarQ = i.q(new C0945b(aa0.b.f1289a.a()));
                C0944a c0944a = new C0944a(null);
                this.f61418a = 1;
                if (i.j(gVarQ, c0944a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: pe0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OneTrustManager.kt */
    @f(c = "nl.kruidvat.customer.onetrust.OneTrustManager$initAdjust$1", f = "OneTrustManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0948b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61430a;

        C0948b(Continuation<? super C0948b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0948b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0948b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f61430a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            KVApp.Companion companion = KVApp.INSTANCE;
            AdjustConfig adjustConfig = new AdjustConfig(companion.get(), (String) companion.a(companion.get(), aa0.a.AdjustAppTokenKey), AdjustConfig.ENVIRONMENT_PRODUCTION);
            String str = (String) companion.a(companion.get(), aa0.a.AdjustMetaReferrerToken);
            if (str != null) {
                adjustConfig.setFbAppId(str);
            }
            adjustConfig.setLogLevel(LogLevel.VERBOSE);
            adjustConfig.setUrlStrategy(u.e("eu.adjust.com"), true, true);
            Adjust.initSdk(adjustConfig);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OneTrustManager.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"pe0/b$c", "Lcom/onetrust/otpublishers/headless/Public/OTCallback;", "Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;", "otSuccessResponse", "Ll30/j0;", "onSuccess", "(Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;)V", "otErrorResponse", "onFailure", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements OTCallback {
        c() {
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public void onFailure(OTResponse otErrorResponse) {
            s.i(otErrorResponse, "otErrorResponse");
            otErrorResponse.getResponseCode();
            s.h(otErrorResponse.getResponseMessage(), "getResponseMessage(...)");
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public void onSuccess(OTResponse otSuccessResponse) {
            s.i(otSuccessResponse, "otSuccessResponse");
            otSuccessResponse.getResponseData();
            b.f61408a.m();
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"pe0/b$d", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends p30.a implements l0 {
        public d(l0.Companion companion) {
            super(companion);
        }

        @Override // f70.l0
        public void handleException(p30.h context, Throwable exception) {
            lk0.a.INSTANCE.c(exception);
            ou.h.a(com.google.firebase.c.f18974a).e(exception);
        }
    }

    /* JADX INFO: compiled from: KoinComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.a<le0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kj0.a f61431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f61432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f61433c;

        public e(kj0.a aVar, uj0.a aVar2, z30.a aVar3) {
            this.f61431a = aVar;
            this.f61432b = aVar2;
            this.f61433c = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, le0.e] */
        @Override // z30.a
        public final le0.e invoke() {
            kj0.a aVar = this.f61431a;
            return (aVar instanceof kj0.b ? ((kj0.b) aVar).e() : aVar.h().getScopeRegistry().getRootScope()).b(kotlin.jvm.internal.o0.c(le0.e.class), this.f61432b, this.f61433c);
        }
    }

    static {
        b bVar = new b();
        f61408a = bVar;
        a0 a0VarB = w2.b(null, 1, null);
        job = a0VarB;
        o0 o0VarA = f70.p0.a(e1.a().plus(a0VarB).plus(new d(l0.INSTANCE)));
        coroutineScope = o0VarA;
        criteoUseCase = n.a(ck0.b.f13105a.b(), new e(bVar, null, null));
        b0<Boolean> b0VarA = i70.r0.a(Boolean.FALSE);
        _isStarted = b0VarA;
        isStarted = i.b(b0VarA);
        k.d(o0VarA, null, null, new a(null), 3, null);
        f61417j = 8;
    }

    private b() {
    }

    private final le0.e d() {
        return (le0.e) criteoUseCase.getValue();
    }

    private final b2 g() {
        return k.d(coroutineScope, e1.b(), null, new C0948b(null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(b bVar, androidx.appcompat.app.c cVar, l lVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        bVar.j(cVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(OneTrustConfig oneTrustConfig2) {
        Boolean value;
        if (oneTrustConfig2.getOneTrustEnabled()) {
            String oneTrustAppId = oneTrustConfig2.getOneTrustAppId();
            String oneTrustCDNLocation = oneTrustConfig2.getOneTrustCDNLocation();
            String oneTrustLanguageCode = oneTrustConfig2.getOneTrustLanguageCode();
            if (oneTrustAppId == null || oneTrustCDNLocation == null) {
                return;
            }
            OTUXParams oTUXParamsBuild = OTUXParams.OTUXParamsBuilder.newInstance().setOTSDKTheme(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR).build();
            s.h(oTUXParamsBuild, "build(...)");
            OTSdkParams oTSdkParamsBuild = OTSdkParams.SdkParamsBuilder.newInstance().setOTUXParams(oTUXParamsBuild).build();
            s.h(oTSdkParamsBuild, "build(...)");
            c cVar = new c();
            OTPublishersHeadlessSDK.enableOTSDKLog(-1);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = otPublishersHeadlessSDK;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.addEventListener(this);
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = otPublishersHeadlessSDK;
            if (oTPublishersHeadlessSDK2 != null) {
                oTPublishersHeadlessSDK2.startSDK(oneTrustCDNLocation, oneTrustAppId, oneTrustLanguageCode, oTSdkParamsBuild, cVar);
            }
            b0<Boolean> b0Var = _isStarted;
            do {
                value = b0Var.getValue();
                value.getClass();
            } while (!b0Var.d(value, Boolean.TRUE));
        }
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void allSDKViewsDismissed(String p02) {
        m();
        l<? super Boolean, j0> lVar = oneTrustCallback;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    public final boolean f(pe0.c sdkIdKey) {
        String str;
        Boolean boolValueOf;
        s.i(sdkIdKey, "sdkIdKey");
        OneTrustConfig oneTrustConfig2 = oneTrustConfig;
        if (oneTrustConfig2 != null && (str = oneTrustConfig2.e().get(sdkIdKey.getValue())) != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = otPublishersHeadlessSDK;
            if (oTPublishersHeadlessSDK != null) {
                boolValueOf = Boolean.valueOf(oTPublishersHeadlessSDK.getConsentStatusForSDKId(str) > 0);
            } else {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return true;
    }

    @Override // kj0.a
    public /* bridge */ jj0.a h() {
        return a.C0639a.a(this);
    }

    public final p0<Boolean> i() {
        return isStarted;
    }

    public final void j(androidx.appcompat.app.c activity, l<? super Boolean, j0> callback) {
        s.i(activity, "activity");
        OneTrustConfig oneTrustConfig2 = oneTrustConfig;
        if (oneTrustConfig2 == null || !oneTrustConfig2.getOneTrustEnabled()) {
            if (callback != null) {
                callback.invoke(Boolean.FALSE);
            }
        } else {
            oneTrustCallback = callback;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = otPublishersHeadlessSDK;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.showBannerUI(activity);
            }
        }
    }

    public final void k(androidx.appcompat.app.c activity, l<? super Boolean, j0> onDone, z30.a<j0> onNotPresented) {
        s.i(activity, "activity");
        OneTrustConfig oneTrustConfig2 = oneTrustConfig;
        if (oneTrustConfig2 == null || !oneTrustConfig2.getOneTrustEnabled()) {
            if (onNotPresented != null) {
                onNotPresented.invoke();
                return;
            }
            return;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = otPublishersHeadlessSDK;
        if (oTPublishersHeadlessSDK != null && oTPublishersHeadlessSDK.shouldShowBanner()) {
            j(activity, onDone);
        } else if (onNotPresented != null) {
            onNotPresented.invoke();
        }
    }

    public final void m() {
        e90.a.f25306a.d(f(pe0.c.Firebase), false, f(pe0.c.Criteo));
        hw.h.a(com.google.firebase.c.f18974a).f(f(pe0.c.FirebasePerformance));
        d().k();
        if (f(pe0.c.Adjust)) {
            g();
        }
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onPreferenceCenterPurposeConsentChanged(String p02, int p12) {
        lk0.a.INSTANCE.h("OneTrustManager").a("onPreferenceCenterPurposeConsentChanged", new Object[0]);
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onBannerClickedAcceptAll() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onBannerClickedRejectAll() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onHideBanner() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onHidePreferenceCenter() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onHideVendorList() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onPreferenceCenterAcceptAll() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onPreferenceCenterConfirmChoices() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onPreferenceCenterRejectAll() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onShowVendorList() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onVendorConfirmChoices() {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onShowBanner(OTUIDisplayReason p02) {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onShowPreferenceCenter(OTUIDisplayReason p02) {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onPreferenceCenterPurposeLegitimateInterestChanged(String p02, int p12) {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onVendorListVendorConsentChanged(String p02, int p12) {
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTEventListener
    public void onVendorListVendorLegitimateInterestChanged(String p02, int p12) {
    }
}
