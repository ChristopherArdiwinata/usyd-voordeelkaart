package app.cash.paykit.core.models.analytics.payloads;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import mb.a;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: AnalyticsInitializationPayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsInitializationPayload;", "Lmb/a;", "", "sdkVersion", "clientUserAgent", "requestPlatform", "clientId", "environment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "f", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "g", "a", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AnalyticsInitializationPayload extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String environment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsInitializationPayload(@e(name = "mobile_cap_pk_initialization_sdk_version") String sdkVersion, @e(name = "mobile_cap_pk_initialization_client_ua") String clientUserAgent, @e(name = "mobile_cap_pk_initialization_platform") String requestPlatform, @e(name = "mobile_cap_pk_initialization_client_id") String clientId, @e(name = "mobile_cap_pk_initialization_environment") String environment) {
        super(sdkVersion, clientUserAgent, requestPlatform, clientId, environment);
        s.i(sdkVersion, "sdkVersion");
        s.i(clientUserAgent, "clientUserAgent");
        s.i(requestPlatform, "requestPlatform");
        s.i(clientId, "clientId");
        s.i(environment, "environment");
        this.environment = environment;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getEnvironment() {
        return this.environment;
    }
}
