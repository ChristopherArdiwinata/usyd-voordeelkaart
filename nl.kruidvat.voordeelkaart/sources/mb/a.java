package mb;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AnalyticsBasePayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lmb/a;", "", "", "sdkVersion", "clientUserAgent", "requestPlatform", "clientId", "environment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "c", "e", "getEnvironment", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String sdkVersion;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String clientUserAgent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String requestPlatform;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String clientId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String environment;

    public a(String sdkVersion, String clientUserAgent, String requestPlatform, String clientId, String environment) {
        s.i(sdkVersion, "sdkVersion");
        s.i(clientUserAgent, "clientUserAgent");
        s.i(requestPlatform, "requestPlatform");
        s.i(clientId, "clientId");
        s.i(environment, "environment");
        this.sdkVersion = sdkVersion;
        this.clientUserAgent = clientUserAgent;
        this.requestPlatform = requestPlatform;
        this.clientId = clientId;
        this.environment = environment;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getClientUserAgent() {
        return this.clientUserAgent;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getRequestPlatform() {
        return this.requestPlatform;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getSdkVersion() {
        return this.sdkVersion;
    }
}
