package pe0;

import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: pe0.a, reason: from toString */
/* JADX INFO: compiled from: OneTrustConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d¨\u0006\u001e"}, d2 = {"Lpe0/a;", "", "", "oneTrustAppId", "oneTrustCDNLocation", "oneTrustLanguageCode", "", "oneTrustSKDIds", "", "oneTrustEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "d", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "Z", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OneTrustConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String oneTrustAppId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String oneTrustCDNLocation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String oneTrustLanguageCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, String> oneTrustSKDIds;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean oneTrustEnabled;

    public OneTrustConfig(String str, String str2, String oneTrustLanguageCode, Map<String, String> oneTrustSKDIds, boolean z11) {
        s.i(oneTrustLanguageCode, "oneTrustLanguageCode");
        s.i(oneTrustSKDIds, "oneTrustSKDIds");
        this.oneTrustAppId = str;
        this.oneTrustCDNLocation = str2;
        this.oneTrustLanguageCode = oneTrustLanguageCode;
        this.oneTrustSKDIds = oneTrustSKDIds;
        this.oneTrustEnabled = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOneTrustAppId() {
        return this.oneTrustAppId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOneTrustCDNLocation() {
        return this.oneTrustCDNLocation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getOneTrustEnabled() {
        return this.oneTrustEnabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOneTrustLanguageCode() {
        return this.oneTrustLanguageCode;
    }

    public final Map<String, String> e() {
        return this.oneTrustSKDIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneTrustConfig)) {
            return false;
        }
        OneTrustConfig oneTrustConfig = (OneTrustConfig) other;
        return s.e(this.oneTrustAppId, oneTrustConfig.oneTrustAppId) && s.e(this.oneTrustCDNLocation, oneTrustConfig.oneTrustCDNLocation) && s.e(this.oneTrustLanguageCode, oneTrustConfig.oneTrustLanguageCode) && s.e(this.oneTrustSKDIds, oneTrustConfig.oneTrustSKDIds) && this.oneTrustEnabled == oneTrustConfig.oneTrustEnabled;
    }

    public int hashCode() {
        String str = this.oneTrustAppId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.oneTrustCDNLocation;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.oneTrustLanguageCode.hashCode()) * 31) + this.oneTrustSKDIds.hashCode()) * 31) + Boolean.hashCode(this.oneTrustEnabled);
    }

    public String toString() {
        return "OneTrustConfig(oneTrustAppId=" + this.oneTrustAppId + ", oneTrustCDNLocation=" + this.oneTrustCDNLocation + ", oneTrustLanguageCode=" + this.oneTrustLanguageCode + ", oneTrustSKDIds=" + this.oneTrustSKDIds + ", oneTrustEnabled=" + this.oneTrustEnabled + ")";
    }
}
