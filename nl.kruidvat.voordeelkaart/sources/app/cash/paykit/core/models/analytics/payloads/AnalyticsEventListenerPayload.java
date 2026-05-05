package app.cash.paykit.core.models.analytics.payloads;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import mb.a;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: AnalyticsEventListenerPayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014BC\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012¨\u0006\u0015"}, d2 = {"Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsEventListenerPayload;", "Lmb/a;", "", "sdkVersion", "clientUserAgent", "requestPlatform", "clientId", "environment", "", "isAdded", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "g", "Z", "()Z", "h", "a", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AnalyticsEventListenerPayload extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String environment;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean isAdded;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEventListenerPayload(@e(name = "mobile_cap_pk_event_listener_sdk_version") String sdkVersion, @e(name = "mobile_cap_pk_event_listener_client_ua") String clientUserAgent, @e(name = "mobile_cap_pk_event_listener_platform") String requestPlatform, @e(name = "mobile_cap_pk_event_listener_client_id") String clientId, @e(name = "mobile_cap_pk_event_listener_environment") String environment, @e(name = "mobile_cap_pk_event_listener_is_added") boolean z11) {
        super(sdkVersion, clientUserAgent, requestPlatform, clientId, environment);
        s.i(sdkVersion, "sdkVersion");
        s.i(clientUserAgent, "clientUserAgent");
        s.i(requestPlatform, "requestPlatform");
        s.i(clientId, "clientId");
        s.i(environment, "environment");
        this.environment = environment;
        this.isAdded = z11;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsAdded() {
        return this.isAdded;
    }
}
