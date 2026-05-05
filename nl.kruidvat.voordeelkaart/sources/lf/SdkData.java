package lf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lf.c, reason: from toString */
/* JADX INFO: compiled from: SdkData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0080\b\u0018\u0000 +2\u00020\u0001:\u0001\u000fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Llf/c;", "", "", "schemaVersion", "Llf/a;", "analytics", "Llf/b;", "authentication", "", "createdAt", "", "supportNativeRedirect", "<init>", "(ILlf/a;Llf/b;Ljava/lang/Long;Ljava/lang/Boolean;)V", "Lorg/json/JSONObject;", "a", "()Lorg/json/JSONObject;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getSchemaVersion", "b", "Llf/a;", "getAnalytics", "()Llf/a;", "c", "Llf/b;", "getAuthentication", "()Llf/b;", "d", "Ljava/lang/Long;", "getCreatedAt", "()Ljava/lang/Long;", "e", "Ljava/lang/Boolean;", "getSupportNativeRedirect", "()Ljava/lang/Boolean;", "f", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SdkData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int schemaVersion;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Analytics analytics;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Authentication authentication;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long createdAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean supportNativeRedirect;

    public SdkData(int i11, Analytics analytics, Authentication authentication, Long l11, Boolean bool) {
        this.schemaVersion = i11;
        this.analytics = analytics;
        this.authentication = authentication;
        this.createdAt = l11;
        this.supportNativeRedirect = bool;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("schemaVersion", Integer.valueOf(this.schemaVersion));
        Analytics analytics = this.analytics;
        jSONObject.putOpt("analytics", analytics != null ? analytics.a() : null);
        Authentication authentication = this.authentication;
        jSONObject.putOpt("authentication", authentication != null ? authentication.a() : null);
        jSONObject.putOpt("createdAt", this.createdAt);
        jSONObject.putOpt("supportNativeRedirect", this.supportNativeRedirect);
        return jSONObject;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SdkData)) {
            return false;
        }
        SdkData sdkData = (SdkData) other;
        return this.schemaVersion == sdkData.schemaVersion && s.e(this.analytics, sdkData.analytics) && s.e(this.authentication, sdkData.authentication) && s.e(this.createdAt, sdkData.createdAt) && s.e(this.supportNativeRedirect, sdkData.supportNativeRedirect);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.schemaVersion) * 31;
        Analytics analytics = this.analytics;
        int iHashCode2 = (iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31;
        Authentication authentication = this.authentication;
        int iHashCode3 = (iHashCode2 + (authentication == null ? 0 : authentication.hashCode())) * 31;
        Long l11 = this.createdAt;
        int iHashCode4 = (iHashCode3 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Boolean bool = this.supportNativeRedirect;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SdkData(schemaVersion=" + this.schemaVersion + ", analytics=" + this.analytics + ", authentication=" + this.authentication + ", createdAt=" + this.createdAt + ", supportNativeRedirect=" + this.supportNativeRedirect + ")";
    }
}
