package f10;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: f10.a, reason: from toString */
/* JADX INFO: compiled from: WaitingRoomConfiguration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, d2 = {"Lf10/a;", "", "", "apiBaseUrl", "webBaseUrl", "siteID", "language", "", "delay", "userAgent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "e", "c", "d", "J", "()J", "f", "getUserAgent", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class WaitingRoomConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String apiBaseUrl;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String webBaseUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String siteID;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String language;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final long delay;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String userAgent;

    public WaitingRoomConfiguration(String str, String str2, String str3, String str4, long j11, String userAgent) {
        s.i(userAgent, "userAgent");
        this.apiBaseUrl = str;
        this.webBaseUrl = str2;
        this.siteID = str3;
        this.language = str4;
        this.delay = j11;
        this.userAgent = userAgent;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getApiBaseUrl() {
        return this.apiBaseUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getDelay() {
        return this.delay;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSiteID() {
        return this.siteID;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getWebBaseUrl() {
        return this.webBaseUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitingRoomConfiguration)) {
            return false;
        }
        WaitingRoomConfiguration waitingRoomConfiguration = (WaitingRoomConfiguration) other;
        return s.e(this.apiBaseUrl, waitingRoomConfiguration.apiBaseUrl) && s.e(this.webBaseUrl, waitingRoomConfiguration.webBaseUrl) && s.e(this.siteID, waitingRoomConfiguration.siteID) && s.e(this.language, waitingRoomConfiguration.language) && this.delay == waitingRoomConfiguration.delay && s.e(this.userAgent, waitingRoomConfiguration.userAgent);
    }

    public int hashCode() {
        String str = this.apiBaseUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.webBaseUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.siteID;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.language;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Long.hashCode(this.delay)) * 31) + this.userAgent.hashCode();
    }

    public String toString() {
        return "WaitingRoomConfiguration(apiBaseUrl=" + this.apiBaseUrl + ", webBaseUrl=" + this.webBaseUrl + ", siteID=" + this.siteID + ", language=" + this.language + ", delay=" + this.delay + ", userAgent=" + this.userAgent + ")";
    }
}
