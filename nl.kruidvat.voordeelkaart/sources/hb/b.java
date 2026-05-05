package hb;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.adjust.sdk.AdjustConfig;
import com.adyen.threeds2.R;
import db.AnalyticsOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import lb.i;
import ve0.z;
import y60.b;

/* JADX INFO: compiled from: CashAppPay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010#R\u0014\u0010'\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010#R\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010#R\u0014\u0010+\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010#R\u0014\u0010-\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010#R\u0014\u0010/\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010#R#\u00104\u001a\u0002008\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\"\u00103\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00065"}, d2 = {"Lhb/b;", "", "<init>", "()V", "", "isSandbox", "Lub/b;", "cashAppLogger", "Ldb/d;", "a", "(ZLub/b;)Ldb/d;", "", "f", "()Ljava/lang/String;", "clientId", "Lhb/g;", "networkManager", "eventsManager", "environment", "Lib/b;", "b", "(Ljava/lang/String;Lhb/g;Ldb/d;Ljava/lang/String;)Lib/b;", "Lhb/a;", "c", "(Ljava/lang/String;)Lhb/a;", "d", "Lhb/d;", "Lhb/d;", "cashAppPayLifecycleObserver", "Lve0/z;", "Lve0/z;", "defaultOkHttpClient", "Lub/b;", "cashAppPayLogger", "e", "Ljava/lang/String;", "BASE_URL_SANDBOX", "BASE_URL_PRODUCTION", "g", "ANALYTICS_BASE_URL", "h", "ANALYTICS_DB_NAME_PROD", "i", "ANALYTICS_DB_NAME_SANDBOX", "j", "ANALYTICS_PROD_ENVIRONMENT", "k", "ANALYTICS_SANDBOX_ENVIRONMENT", "Ly60/b;", "l", "J", "()J", "TOKEN_REFRESH_WINDOW", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f34793a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final d cashAppPayLifecycleObserver = new lb.h(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final z defaultOkHttpClient = rb.b.f65329a.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final ub.b cashAppPayLogger = new ub.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final String BASE_URL_SANDBOX = "https://sandbox.api.cash.app/customer-request/v1/";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final String BASE_URL_PRODUCTION = "https://api.cash.app/customer-request/v1/";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final String ANALYTICS_BASE_URL = "https://api.squareup.com/";

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final String ANALYTICS_DB_NAME_PROD = "paykit-events.db";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final String ANALYTICS_DB_NAME_SANDBOX = "paykit-events-sandbox.db";

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final String ANALYTICS_PROD_ENVIRONMENT = AdjustConfig.ENVIRONMENT_PRODUCTION;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final String ANALYTICS_SANDBOX_ENVIRONMENT = AdjustConfig.ENVIRONMENT_SANDBOX;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final long TOKEN_REFRESH_WINDOW;

    static {
        b.Companion companion = y60.b.INSTANCE;
        TOKEN_REFRESH_WINDOW = y60.d.C(10, y60.e.SECONDS);
    }

    private b() {
    }

    private final db.d a(boolean isSandbox, ub.b cashAppLogger) throws PackageManager.NameNotFoundException {
        jb.a aVar = jb.a.f41680a;
        Context contextA = aVar.a();
        PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
        Number numberValueOf = null;
        if (Build.VERSION.SDK_INT >= 28) {
            if (packageInfo != null) {
                numberValueOf = Long.valueOf(packageInfo.getLongVersionCode());
            }
        } else if (packageInfo != null) {
            numberValueOf = Integer.valueOf(packageInfo.versionCode);
        }
        String str = isSandbox ? ANALYTICS_DB_NAME_SANDBOX : ANALYTICS_DB_NAME_PROD;
        Context contextA2 = aVar.a();
        b.Companion companion = y60.b.INSTANCE;
        long jC = y60.d.C(10, y60.e.SECONDS);
        s.f(numberValueOf);
        return new db.d(contextA2, new AnalyticsOptions(jC, 0L, 0, 0, str, 5, true, numberValueOf.intValue(), 14, null), cashAppLogger, null, null, null, new eb.b[0], 56, null);
    }

    private final ib.b b(String clientId, g networkManager, db.d eventsManager, String environment) {
        String string = jb.a.f41680a.a().getString(h.f34816a);
        s.h(string, "ApplicationContextHolder…ing(R.string.cap_version)");
        return new ib.c(string, clientId, f(), environment, eventsManager, networkManager, null, null, null, 448, null);
    }

    private final String f() {
        return tb.g.f71474a.a(jb.a.f41680a.a());
    }

    public final a c(String clientId) {
        s.i(clientId, "clientId");
        i iVar = new i(BASE_URL_PRODUCTION, ANALYTICS_BASE_URL, f(), defaultOkHttpClient, null, 16, null);
        ub.b bVar = cashAppPayLogger;
        ib.b bVarB = b(clientId, iVar, a(false, bVar), ANALYTICS_PROD_ENVIRONMENT);
        iVar.g(bVarB);
        return new lb.d(clientId, iVar, bVarB, cashAppPayLifecycleObserver, false, bVar, null, null, null, 448, null);
    }

    public final a d(String clientId) {
        s.i(clientId, "clientId");
        i iVar = new i(BASE_URL_SANDBOX, ANALYTICS_BASE_URL, f(), defaultOkHttpClient, null, 16, null);
        ub.b bVar = cashAppPayLogger;
        ib.b bVarB = b(clientId, iVar, a(true, bVar), ANALYTICS_SANDBOX_ENVIRONMENT);
        iVar.g(bVarB);
        return new lb.d(clientId, iVar, bVarB, cashAppPayLifecycleObserver, true, bVar, null, null, null, 448, null);
    }

    public final long e() {
        return TOKEN_REFRESH_WINDOW;
    }
}
