package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.h2;
import com.google.android.gms.internal.measurement.u3;
import com.google.firebase.installations.c;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kq.q;
import mr.z;
import sr.m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile FirebaseAnalytics f18953b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u3 f18954a;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
    public enum a {
        GRANTED,
        DENIED
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
    public enum b {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    public FirebaseAnalytics(u3 u3Var) {
        q.l(u3Var);
        this.f18954a = u3Var;
    }

    @NonNull
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f18953b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f18953b == null) {
                        f18953b = new FirebaseAnalytics(u3.p(context, null));
                    }
                } finally {
                }
            }
        }
        return f18953b;
    }

    @Keep
    public static z getScionFrontendApiImplementation(Context context, Bundle bundle) {
        u3 u3VarP = u3.p(context, bundle);
        if (u3VarP == null) {
            return null;
        }
        return new com.google.firebase.analytics.a(u3VarP);
    }

    public void a(@NonNull String str, Bundle bundle) {
        this.f18954a.t(str, bundle);
    }

    public void b(boolean z11) {
        this.f18954a.B(Boolean.valueOf(z11));
    }

    public void c(@NonNull Map<b, a> map) {
        Bundle bundle = new Bundle();
        a aVar = map.get(b.AD_STORAGE);
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        a aVar2 = map.get(b.ANALYTICS_STORAGE);
        if (aVar2 != null) {
            int iOrdinal2 = aVar2.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        a aVar3 = map.get(b.AD_USER_DATA);
        if (aVar3 != null) {
            int iOrdinal3 = aVar3.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        a aVar4 = map.get(b.AD_PERSONALIZATION);
        if (aVar4 != null) {
            int iOrdinal4 = aVar4.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        this.f18954a.C(bundle);
    }

    public void d(String str) {
        this.f18954a.z(str);
    }

    public void e(@NonNull String str, String str2) {
        this.f18954a.v(null, str, str2, false);
    }

    @NonNull
    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) m.b(c.p().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e11) {
            throw new IllegalStateException(e11);
        } catch (ExecutionException e12) {
            throw new IllegalStateException(e12.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(@NonNull Activity activity, String str, String str2) {
        this.f18954a.A(h2.f(activity), str, str2);
    }
}
