package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.f2;
import com.google.android.gms.measurement.internal.w6;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kq.q;
import mr.p;
import mr.z;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile AppMeasurement f15855b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f15856a;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @NonNull
        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @NonNull
        @Keep
        public String mExpiredEventName;

        @NonNull
        @Keep
        public Bundle mExpiredEventParams;

        @NonNull
        @Keep
        public String mName;

        @NonNull
        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @NonNull
        @Keep
        public String mTimedOutEventName;

        @NonNull
        @Keep
        public Bundle mTimedOutEventParams;

        @NonNull
        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @NonNull
        @Keep
        public String mTriggeredEventName;

        @NonNull
        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @NonNull
        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        ConditionalUserProperty(@NonNull Bundle bundle) {
            q.l(bundle);
            this.mAppId = (String) p.b(bundle, "app_id", String.class, null);
            this.mOrigin = (String) p.b(bundle, "origin", String.class, null);
            this.mName = (String) p.b(bundle, "name", String.class, null);
            this.mValue = p.b(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) p.b(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) p.b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) p.b(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) p.b(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) p.b(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) p.b(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) p.b(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) p.b(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) p.b(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) p.b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) p.b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) p.b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(w6 w6Var) {
        this.f15856a = new a(w6Var);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @NonNull
    @Keep
    @Deprecated
    public static AppMeasurement getInstance(@NonNull Context context) {
        if (f15855b == null) {
            synchronized (AppMeasurement.class) {
                if (f15855b == null) {
                    z zVar = (z) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (zVar != null) {
                        f15855b = new AppMeasurement(zVar);
                    } else {
                        f15855b = new AppMeasurement(w6.O(context, new f2(0L, 0L, true, null, null), null));
                    }
                }
            }
        }
        return f15855b;
    }

    @Keep
    public void beginAdUnitExposure(@NonNull String str) {
        this.f15856a.f(str);
    }

    @Keep
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.f15856a.i(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(@NonNull String str) {
        this.f15856a.e(str);
    }

    @Keep
    public long generateEventId() {
        return this.f15856a.m();
    }

    @NonNull
    @Keep
    public String getAppInstanceId() {
        return this.f15856a.j();
    }

    @NonNull
    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(@NonNull String str, @NonNull String str2) {
        List listK = this.f15856a.k(str, str2);
        ArrayList arrayList = new ArrayList(listK == null ? 0 : listK.size());
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    @NonNull
    @Keep
    public String getCurrentScreenClass() {
        return this.f15856a.c();
    }

    @NonNull
    @Keep
    public String getCurrentScreenName() {
        return this.f15856a.d();
    }

    @NonNull
    @Keep
    public String getGmpAppId() {
        return this.f15856a.v();
    }

    @Keep
    public int getMaxUserProperties(@NonNull String str) {
        return this.f15856a.g(str);
    }

    @NonNull
    @Keep
    protected Map<String, Object> getUserProperties(@NonNull String str, @NonNull String str2, boolean z11) {
        return this.f15856a.h(str, str2, z11);
    }

    @Keep
    public void logEventInternal(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.f15856a.a(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        q.l(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            p.a(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        c cVar = this.f15856a;
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        cVar.b(bundle);
    }

    public AppMeasurement(z zVar) {
        this.f15856a = new b(zVar);
    }
}
