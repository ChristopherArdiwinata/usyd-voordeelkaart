package nl.kruidvat.customer.app.core;

import aa0.o2;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import androidx.appcompat.app.AppCompatDelegate;
import bd0.TitleWithRollUpComponent;
import com.adyen.threeds2.R;
import com.google.gson.TypeAdapterFactory;
import com.ovolab.asw.consumer2.app.ConsumerApp;
import com.ovolab.asw.consumer2.app.ConsumerAppCompanion;
import com.ovolab.asw.consumer2.lang.locale.SupportedEnvironment;
import com.ovolab.asw.consumer2.network.model.page.Component;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.CustomRuntimeTypeAdapterFactory;
import com.ovolab.aswgandalf.model.GandalfCMSImageComponent;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import com.ovolab.aswgandalf.model.GandalfCMSSuperDealComponent;
import com.ovolab.aswgandalf.model.GandalfCMSSuperDealContainerComponent;
import com.ovolab.aswgandalf.model.GandalfCollapsingTextComponent;
import com.ovolab.aswgandalf.model.GandalfGeneralContainerComponent;
import com.ovolab.aswgandalf.model.GandalfNestedBannerComponent;
import com.ovolab.aswgandalf.model.GandalfNestedTabComponent;
import com.ovolab.aswgandalf.model.GandalfOfferContainerComponent;
import com.ovolab.aswgandalf.model.GandalfPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfTitleComponent;
import f70.a0;
import f70.e1;
import f70.l0;
import f70.o0;
import f70.w2;
import i70.b0;
import i70.p0;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.C2469a;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.v;
import l30.z;
import mj0.KoinDefinition;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.core.a;
import nl.kruidvat.customer.app.model.modiface.ModiFaceMediaComponent;
import tj0.DefinitionParameters;
import vj0.d;
import wb.d0;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: KVApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u000fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010\u000fJ\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\u000fJ\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u000bJ\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000bJ\u001b\u0010(\u001a\u00020'2\n\u0010&\u001a\u00060$j\u0002`%H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00104\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u000bR\u001a\u00107\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u0010\u000bR\u001a\u0010;\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u000fR\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\t0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\t0@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR*\u0010K\u001a\u00020\t2\u0006\u0010F\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00102\u001a\u0004\bH\u0010\u000b\"\u0004\bI\u0010JR\u0017\u0010Q\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010>R\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\t0T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001b\u0010c\u001a\u00020^8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u000bR\u0014\u0010g\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010\u000fR\u0014\u0010k\u001a\u00020h8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u000fR2\u0010t\u001a \u0012\u0004\u0012\u00020o\u0012\u0006\u0012\u0004\u0018\u00010p\u0012\u0006\u0012\u0004\u0018\u00010q\u0012\u0004\u0012\u00020\u0005\u0018\u00010n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u0014\u0010v\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\u000bR\u001c\u0010{\u001a\n\u0012\u0004\u0012\u00020x\u0018\u00010w8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0014\u0010}\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010\u000fRI\u0010\u0082\u0001\u001a5\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u007f0~\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010sRI\u0010\u0084\u0001\u001a5\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u007f0~\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010sR\u001d\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010w8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010z¨\u0006\u0089\u0001"}, d2 = {"Lnl/kruidvat/customer/app/core/KVApp;", "Lcom/ovolab/asw/consumer2/app/ConsumerApp;", "Lwb/d0$a;", "<init>", "()V", "Ll30/j0;", "y", "z", "onCreate", "", "getSandbox", "()Z", m20.a.f49005b, "", "getConfigPrefixKey", "()Ljava/lang/String;", "T", "Laa0/a;", "configKey", "E", "(Laa0/a;)Ljava/lang/Object;", "onConfigurationLoadCompleted", "key", "treeName", m20.a.f49006c, "(Ljava/lang/String;Laa0/a;)Ljava/lang/String;", "J", "(Laa0/a;)Ljava/lang/String;", "Lnl/kruidvat/customer/app/core/a;", "F", "()Lnl/kruidvat/customer/app/core/a;", "I", "G", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "M", "N", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lwb/s;", "a", "(Landroid/content/Context;)Lwb/s;", "Lf70/a0;", "Lf70/a0;", "job", "Lf70/o0;", "b", "Lf70/o0;", "coroutineScope", "c", "Z", "getLoggingEnabled", "loggingEnabled", "d", "getEnableAppCheck", "enableAppCheck", "e", "Ljava/lang/String;", "getUserAgent", "userAgent", "Li70/b0;", "f", "Li70/b0;", "_isPortraitLocked", "Li70/p0;", "g", "Li70/p0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()Li70/p0;", "isPortraitLocked", "value", "h", "getAppIsInBackground", "R", "(Z)V", "appIsInBackground", "Lre0/e;", "i", "Lre0/e;", "getStoreManager", "()Lre0/e;", "storeManager", "j", "_isMaintenance", "Li70/g;", "k", "Li70/g;", "O", "()Li70/g;", "isMaintenance", "Lqj0/a;", "l", "Lqj0/a;", "appModule", "Lnl/kruidvat/customer/utils/o0;", "m", "Ll30/m;", "K", "()Lnl/kruidvat/customer/utils/o0;", "waitingRoomCoordinator", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "isAkamaiEnabled", "getEncryptedKey", "encryptedKey", "", "getBuildVersion", "()I", "buildVersion", "getBuildName", "buildName", "Lkotlin/Function3;", "Lve0/b0;", "Lve0/d0;", "", "getOnApiCallError", "()Lz30/q;", "onApiCallError", "getUseLang", "useLang", "", "Lcom/google/gson/TypeAdapterFactory;", "getApplicationTypeAdapters", "()Ljava/util/List;", "applicationTypeAdapters", "getLocalConfigPath", "localConfigPath", "Lkotlin/coroutines/Continuation;", "", "", "getRequestOAuthAppHeaders", "requestOAuthAppHeaders", "getRequestApiAppHeaders", "requestApiAppHeaders", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "getSupportedLanguage", "supportedLanguage", "n", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class KVApp extends ConsumerApp implements d0.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f52840o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static KVApp f52841p;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a0 job;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean loggingEnabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean enableAppCheck;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String userAgent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b0<Boolean> _isPortraitLocked;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p0<Boolean> isPortraitLocked;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean appIsInBackground;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final re0.e storeManager;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<Boolean> _isMaintenance;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.g<Boolean> isMaintenance;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final qj0.a appModule;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final m waitingRoomCoordinator;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.core.KVApp$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KVApp.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00028\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnl/kruidvat/customer/app/core/KVApp$a;", "Lcom/ovolab/asw/consumer2/app/ConsumerAppCompanion;", "Lnl/kruidvat/customer/app/core/KVApp;", "<init>", "()V", "Landroid/content/Context;", "context", "d", "(Landroid/content/Context;)Lnl/kruidvat/customer/app/core/KVApp;", "T", "Laa0/a;", "configKey", "a", "(Landroid/content/Context;Laa0/a;)Ljava/lang/Object;", "", "b", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;", "value", "instance", "Lnl/kruidvat/customer/app/core/KVApp;", "c", "()Lnl/kruidvat/customer/app/core/KVApp;", "TAG", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion extends ConsumerAppCompanion<KVApp> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> T a(Context context, aa0.a configKey) {
            s.i(configKey, "configKey");
            return (T) b(context, configKey.name());
        }

        public final <T> T b(Context context, String configKey) {
            s.i(configKey, "configKey");
            KVApp kVAppD = d(context);
            if (kVAppD != null) {
                return (T) kVAppD.getConfigurationValue(configKey);
            }
            return null;
        }

        public final KVApp c() {
            KVApp kVApp = KVApp.f52841p;
            if (kVApp != null) {
                return kVApp;
            }
            s.y("instance");
            return null;
        }

        public final KVApp d(Context context) {
            if (context == null ? true : context instanceof KVApp) {
                return (KVApp) context;
            }
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if (applicationContext != null ? applicationContext instanceof KVApp : true) {
                return (KVApp) (context != null ? context.getApplicationContext() : null);
            }
            return null;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FactoryOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements p<xj0.a, DefinitionParameters, gz.a> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final gz.a invoke(xj0.a factory, DefinitionParameters it) {
            s.i(factory, "$this$factory");
            s.i(it, "it");
            return new gz.a((com.ovolab.aswgandalf.repository.e) factory.b(kotlin.jvm.internal.o0.c(com.ovolab.aswgandalf.repository.e.class), null, null));
        }
    }

    /* JADX INFO: compiled from: KVApp.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.core.KVApp$isMaintenance$1$1", f = "KVApp.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Laa0/c;", "it", "", "<anonymous>", "(Laa0/c;)Z"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<aa0.c, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f52856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f52857c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f52857c = z11;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(aa0.c cVar, Continuation<? super Boolean> continuation) {
            return ((c) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f52857c, continuation);
            cVar.f52856b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            aa0.c cVar = (aa0.c) this.f52856b;
            q30.b.f();
            if (this.f52855a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(this.f52857c && cVar == aa0.c.LOADED);
        }
    }

    /* JADX INFO: compiled from: KVApp.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.core.KVApp$requestApiAppHeaders$1", f = "KVApp.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "", "<unused var>"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.m implements q<String, String, Continuation<? super Map<String, String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52859a;

        e(Continuation<? super e> continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, String str2, Continuation<? super Map<String, String>> continuation) {
            return KVApp.this.new e(continuation).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f52859a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Map mapM = r0.m(z.a("User-Agent", KVUtils.e()));
            if (KVApp.this.L()) {
                mapM.put("x-acf-sensor-data", xm.a.b());
            }
            return mapM;
        }
    }

    /* JADX INFO: compiled from: KVApp.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.core.KVApp$requestOAuthAppHeaders$1", f = "KVApp.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "", "<unused var>"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.m implements q<String, String, Continuation<? super Map<String, String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52861a;

        f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, String str2, Continuation<? super Map<String, String>> continuation) {
            return KVApp.this.new f(continuation).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f52861a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Map mapM = r0.m(z.a("User-Agent", KVUtils.e()));
            if (KVApp.this.L()) {
                mapM.put("x-acf-sensor-data", xm.a.b());
            }
            return mapM;
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"nl/kruidvat/customer/app/core/KVApp$g", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g extends p30.a implements l0 {
        public g(l0.Companion companion) {
            super(companion);
        }

        @Override // f70.l0
        public void handleException(p30.h context, Throwable exception) {
            lk0.a.INSTANCE.c(exception);
            ou.h.a(com.google.firebase.c.f18974a).e(exception);
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.core.KVApp$special$$inlined$flatMapLatest$1", f = "KVApp.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class h extends kotlin.coroutines.jvm.internal.m implements q<i70.h<? super Boolean>, Boolean, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f52864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f52865c;

        public h(Continuation continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super Boolean> hVar, Boolean bool, Continuation<? super j0> continuation) {
            h hVar2 = new h(continuation);
            hVar2.f52864b = hVar;
            hVar2.f52865c = bool;
            return hVar2.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f52863a;
            if (i11 == 0) {
                v.b(obj);
                i70.h hVar = (i70.h) this.f52864b;
                Object obj2 = this.f52865c;
                i70.g gVarL = i70.i.L(aa0.b.f1289a.a(), new c(((Boolean) obj2).booleanValue(), null));
                this.f52864b = l.a(hVar);
                this.f52865c = l.a(obj2);
                this.f52863a = 1;
                if (i70.i.w(hVar, gVarL, this) == objF) {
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

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<nl.kruidvat.customer.utils.o0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f52866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f52867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f52868c;

        public i(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f52866a = componentCallbacks;
            this.f52867b = aVar;
            this.f52868c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.utils.o0] */
        @Override // z30.a
        public final nl.kruidvat.customer.utils.o0 invoke() {
            ComponentCallbacks componentCallbacks = this.f52866a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.o0.class), this.f52867b, this.f52868c);
        }
    }

    public KVApp() {
        a0 a0VarB = w2.b(null, 1, null);
        this.job = a0VarB;
        this.coroutineScope = f70.p0.a(e1.a().plus(a0VarB).plus(new g(l0.INSTANCE)));
        this.enableAppCheck = true;
        this.userAgent = KVUtils.e();
        Boolean bool = Boolean.FALSE;
        b0<Boolean> b0VarA = i70.r0.a(bool);
        this._isPortraitLocked = b0VarA;
        this.isPortraitLocked = i70.i.b(b0VarA);
        this.appIsInBackground = true;
        this.storeManager = new re0.e();
        b0<Boolean> b0VarA2 = i70.r0.a(bool);
        this._isMaintenance = b0VarA2;
        this.isMaintenance = i70.i.Y(b0VarA2, new h(null));
        this.appModule = zj0.b.b(false, new z30.l() { // from class: aa0.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return KVApp.A(this.f1299a, (qj0.a) obj);
            }
        }, 1, null);
        this.waitingRoomCoordinator = n.a(l30.q.SYNCHRONIZED, new i(this, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(final KVApp kVApp, qj0.a module) {
        s.i(module, "$this$module");
        b bVar = new b();
        d.Companion companion = vj0.d.INSTANCE;
        uj0.c cVarA = companion.a();
        mj0.d dVar = mj0.d.Factory;
        oj0.b<?> aVar = new oj0.a<>(new mj0.b(cVarA, kotlin.jvm.internal.o0.c(gz.a.class), null, bVar, dVar, u.n()));
        module.f(aVar);
        rj0.a.b(new KoinDefinition(module, aVar), null);
        p pVar = new p() { // from class: aa0.l
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return KVApp.B(this.f1301a, (xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.b<?> aVar2 = new oj0.a<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ApiManager.class), null, pVar, dVar, u.n()));
        module.f(aVar2);
        new KoinDefinition(module, aVar2);
        p pVar2 = new p() { // from class: aa0.m
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return KVApp.C((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.o0.class), null, pVar2, mj0.d.Singleton, u.n()));
        module.f(hVar);
        if (module.get_createdAtStart()) {
            module.h(hVar);
        }
        new KoinDefinition(module, hVar);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiManager B(KVApp kVApp, xj0.a factory, DefinitionParameters it) {
        s.i(factory, "$this$factory");
        s.i(it, "it");
        return kVApp.getApiServices();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.utils.o0 C(xj0.a single, DefinitionParameters it) {
        s.i(single, "$this$single");
        s.i(it, "it");
        return new nl.kruidvat.customer.utils.o0((Context) single.b(kotlin.jvm.internal.o0.c(Context.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q(KVApp kVApp, jj0.b startKoin) {
        s.i(startKoin, "$this$startKoin");
        fj0.d.i(startKoin, null, 1, null);
        fj0.d.d(startKoin, kVApp);
        startKoin.d(u.P0(u.q(kVApp.appModule, o2.F0(), o2.H0(), o2.K0(), o2.I0(), o2.G0(), o2.D0(), o2.E0(), o2.J0()), g10.c.f30845a.c()));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(KVApp kVApp, ve0.b0 request, ve0.d0 d0Var, Throwable th2) {
        s.i(request, "request");
        b0<Boolean> b0Var = kVApp._isMaintenance;
        boolean z11 = false;
        if (d0Var != null && d0Var.getCode() == 503) {
            z11 = true;
        }
        b0Var.setValue(Boolean.valueOf(z11));
        q<ve0.b0, ve0.d0, Throwable, j0> onApiCallError = super.getOnApiCallError();
        if (onApiCallError != null) {
            onApiCallError.invoke(request, d0Var, th2);
        }
        return j0.f45804a;
    }

    public final String D(String key, aa0.a treeName) {
        s.i(key, "key");
        s.i(treeName, "treeName");
        return getConfigurationStringFromTree(key, treeName.name());
    }

    public final <T> T E(aa0.a configKey) {
        s.i(configKey, "configKey");
        return (T) getConfigurationValue(configKey.name());
    }

    public final a F() {
        a.Companion companion = a.INSTANCE;
        SupportedEnvironment currentEnvironment = getCurrentEnvironment();
        if (currentEnvironment == null) {
            currentEnvironment = (SupportedEnvironment) u.s0(getSupportedLanguage());
        }
        a aVarA = companion.a(currentEnvironment);
        return aVarA == null ? a.NL : aVarA;
    }

    public final String G() {
        String code = F().getSupportedEnvironment().getCode();
        return code == null ? "" : code;
    }

    public final String H() {
        String country = F().getSupportedEnvironment().getCountry();
        return country == null ? "" : country;
    }

    public final String I() {
        return F().getSupportedEnvironment().getLang();
    }

    public final String J(aa0.a treeName) {
        s.i(treeName, "treeName");
        return getConfigurationStringFromTree(I(), treeName.name());
    }

    public final nl.kruidvat.customer.utils.o0 K() {
        return (nl.kruidvat.customer.utils.o0) this.waitingRoomCoordinator.getValue();
    }

    public final boolean M() {
        return s.e(I(), "nl");
    }

    public final boolean N() {
        return s.e(I(), "fr");
    }

    public final i70.g<Boolean> O() {
        return this.isMaintenance;
    }

    public final p0<Boolean> P() {
        return this.isPortraitLocked;
    }

    public final void R(boolean z11) {
        if (this.appIsInBackground != z11) {
            if (z11) {
                y();
            } else {
                z();
            }
        }
        this.appIsInBackground = z11;
    }

    public final boolean S() {
        Boolean bool = (Boolean) E(aa0.a.ShouldCreateCartOnBadRequest);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // wb.d0.a
    public wb.s a(Context context) {
        s.i(context, "context");
        return mz.a.a(this, KVUtils.e());
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    protected List<TypeAdapterFactory> getApplicationTypeAdapters() {
        return u.e(CustomRuntimeTypeAdapterFactory.INSTANCE.of(Component.class, "typeCode", true).registerSubtype(TitleWithRollUpComponent.class, "TitleWithRollUpComponent").registerSubtype(ModiFaceMediaComponent.class, "ModifaceMediaContainerComponent").registerSubtype(GandalfGeneralContainerComponent.class, "GeneralContainerComponent").registerSubtype(GandalfPersonalOffersComponent.class, "OfferCategoryComponent").registerSubtype(GandalfOfferContainerComponent.class, "OfferContainerComponent").registerSubtype(GandalfCMSParagraphComponent.class, "CMSParagraphComponent").registerSubtype(GandalfTitleComponent.class, "TitleComponent").registerSubtype(GandalfCollapsingTextComponent.class, "CollapsingTextComponent").registerSubtype(GandalfCMSImageComponent.class, "CMSImageComponent").registerSubtype(GandalfNestedTabComponent.class, "NestedTabComponent").registerSubtype(GandalfNestedBannerComponent.class, "NestedBannerComponent").registerSubtype(GandalfCMSSuperDealContainerComponent.class, "SuperdealComponentContainer").registerSubtype(GandalfCMSSuperDealComponent.class, "SuperdealComponent"));
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public String getBuildName() {
        return "6.7.0";
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public int getBuildVersion() {
        return 670039;
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public String getConfigPrefixKey() {
        String str = "".length() <= 0 ? null : "";
        return str == null ? super.getConfigPrefixKey() : str;
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public boolean getEnableAppCheck() {
        return this.enableAppCheck;
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public String getEncryptedKey() {
        return "KVN_0v0_p4ss4K3y";
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public String getLocalConfigPath() {
        return "RemoteConfig.json";
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public boolean getLoggingEnabled() {
        return this.loggingEnabled;
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public q<ve0.b0, ve0.d0, Throwable, j0> getOnApiCallError() {
        return new q() { // from class: aa0.k
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return KVApp.v(this.f1300a, (ve0.b0) obj, (ve0.d0) obj2, (Throwable) obj3);
            }
        };
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public q<String, String, Continuation<? super Map<String, String>>, Object> getRequestApiAppHeaders() {
        return new e(null);
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public q<String, String, Continuation<? super Map<String, String>>, Object> getRequestOAuthAppHeaders() {
        return new f(null);
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public boolean getSandbox() {
        return false;
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public List<SupportedEnvironment> getSupportedLanguage() {
        return aa0.h.b(aa0.f.f1293a.a());
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public boolean getUseLang() {
        return false;
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public String getUserAgent() {
        return this.userAgent;
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp
    public void onConfigurationLoadCompleted() {
        super.onConfigurationLoadCompleted();
        b0<aa0.c> b0VarB = aa0.b.f1289a.b();
        while (!b0VarB.d(b0VarB.getValue(), aa0.c.LOADED)) {
        }
        this._isPortraitLocked.setValue(Boolean.valueOf(s.e(E(aa0.a.ShouldLockPortrait), Boolean.TRUE)));
        String strD = KVUtils.d(this, aa0.a.AdobeApiKey);
        if (strD.length() > 0) {
            qy.b bVarC = qy.b.c();
            bVarC.n(strD);
            bVarC.o(KVUtils.d(this, aa0.a.AdobeMarketingHost));
            bVarC.p(KVUtils.d(this, aa0.a.AdobeTrackingHost));
        }
    }

    @Override // com.ovolab.asw.consumer2.app.ConsumerApp, android.app.Application
    public void onCreate() {
        if (L()) {
            xm.a.a();
            xm.a.c(this, "https://app.kruidvat.nl");
        }
        super.onCreate();
        f52841p = this;
        AppCompatDelegate.M(-1);
        C2469a.a(new z30.l() { // from class: aa0.i
            @Override // z30.l
            public final Object invoke(Object obj) {
                return KVApp.Q(this.f1298a, (jj0.b) obj);
            }
        });
        aa0.e eVarA = aa0.f.f1293a.a();
        if (eVarA != null) {
            Locale locale = Locale.getDefault();
            s.f(locale);
            setCurrentEnvironment(aa0.h.a(eVarA, locale).getSupportedEnvironment());
        }
        com.google.firebase.f.q(this);
        ou.h.a(com.google.firebase.c.f18974a).f(true);
        registerComponentCallbacks(new d());
    }

    /* JADX INFO: compiled from: KVApp.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"nl/kruidvat/customer/app/core/KVApp$d", "Landroid/content/ComponentCallbacks2;", "Ll30/j0;", "onLowMemory", "()V", "Landroid/content/res/Configuration;", "p0", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "level", "onTrimMemory", "(I)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements ComponentCallbacks2 {
        d() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration p02) {
            s.i(p02, "p0");
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            if (level == 20) {
                KVApp.this.R(true);
            }
        }

        @Override // android.content.ComponentCallbacks
        @l30.e
        public void onLowMemory() {
        }
    }

    private final void y() {
    }

    private final void z() {
    }
}
