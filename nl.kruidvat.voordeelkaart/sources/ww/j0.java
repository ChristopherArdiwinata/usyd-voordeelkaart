package ww;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.Metadata;
import xw.c;

/* JADX INFO: compiled from: SessionEvents.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJO\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lww/j0;", "", "<init>", "()V", "Lxw/c;", "subscriber", "Lww/d;", "d", "(Lxw/c;)Lww/d;", "Lcom/google/firebase/f;", "firebaseApp", "Lww/h0;", "sessionDetails", "Lzw/j;", "sessionsSettings", "", "Lxw/c$a;", "subscribers", "", "firebaseInstallationId", "firebaseAuthenticationToken", "Lww/i0;", "a", "(Lcom/google/firebase/f;Lww/h0;Lzw/j;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lww/i0;", "Lww/b;", "b", "(Lcom/google/firebase/f;)Lww/b;", "Lgv/a;", "Lgv/a;", "c", "()Lgv/a;", "SESSION_EVENT_ENCODER", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f84797a = new j0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final gv.a SESSION_EVENT_ENCODER;

    static {
        gv.a aVarI = new iv.d().j(c.f84734a).k(true).i();
        kotlin.jvm.internal.s.h(aVarI, "build(...)");
        SESSION_EVENT_ENCODER = aVarI;
    }

    private j0() {
    }

    private final d d(xw.c subscriber) {
        return subscriber == null ? d.COLLECTION_SDK_NOT_INSTALLED : subscriber.b() ? d.COLLECTION_ENABLED : d.COLLECTION_DISABLED;
    }

    public final SessionEvent a(com.google.firebase.f firebaseApp, SessionDetails sessionDetails, zw.j sessionsSettings, Map<c.a, ? extends xw.c> subscribers, String firebaseInstallationId, String firebaseAuthenticationToken) {
        kotlin.jvm.internal.s.i(firebaseApp, "firebaseApp");
        kotlin.jvm.internal.s.i(sessionDetails, "sessionDetails");
        kotlin.jvm.internal.s.i(sessionsSettings, "sessionsSettings");
        kotlin.jvm.internal.s.i(subscribers, "subscribers");
        kotlin.jvm.internal.s.i(firebaseInstallationId, "firebaseInstallationId");
        kotlin.jvm.internal.s.i(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new SessionEvent(j.SESSION_START, new SessionInfo(sessionDetails.getSessionId(), sessionDetails.getFirstSessionId(), sessionDetails.getSessionIndex(), sessionDetails.getSessionStartTimestampUs(), new DataCollectionStatus(d(subscribers.get(c.a.PERFORMANCE)), d(subscribers.get(c.a.CRASHLYTICS)), sessionsSettings.a()), firebaseInstallationId, firebaseAuthenticationToken), b(firebaseApp));
    }

    public final ApplicationInfo b(com.google.firebase.f firebaseApp) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.s.i(firebaseApp, "firebaseApp");
        Context contextK = firebaseApp.k();
        kotlin.jvm.internal.s.h(contextK, "getApplicationContext(...)");
        String packageName = contextK.getPackageName();
        PackageInfo packageInfo = contextK.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        String strC = firebaseApp.n().c();
        kotlin.jvm.internal.s.h(strC, "getApplicationId(...)");
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.s.h(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        kotlin.jvm.internal.s.h(RELEASE, "RELEASE");
        u uVar = u.LOG_ENVIRONMENT_PROD;
        kotlin.jvm.internal.s.f(packageName);
        String str = packageInfo.versionName;
        String str2 = str == null ? strValueOf : str;
        String MANUFACTURER = Build.MANUFACTURER;
        kotlin.jvm.internal.s.h(MANUFACTURER, "MANUFACTURER");
        d0 d0Var = d0.f84774a;
        Context contextK2 = firebaseApp.k();
        kotlin.jvm.internal.s.h(contextK2, "getApplicationContext(...)");
        ProcessDetails processDetailsB = d0Var.b(contextK2);
        Context contextK3 = firebaseApp.k();
        kotlin.jvm.internal.s.h(contextK3, "getApplicationContext(...)");
        return new ApplicationInfo(strC, MODEL, "3.0.4", RELEASE, uVar, new AndroidApplicationInfo(packageName, str2, strValueOf, MANUFACTURER, processDetailsB, d0Var.a(contextK3)));
    }

    public final gv.a c() {
        return SESSION_EVENT_ENCODER;
    }
}
