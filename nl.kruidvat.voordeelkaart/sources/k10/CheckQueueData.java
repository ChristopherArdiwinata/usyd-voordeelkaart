package k10;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: k10.a, reason: from toString */
/* JADX INFO: compiled from: CheckQueueData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R\u001c\u0010\"\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001bR\u001c\u0010%\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010\u0017R\u001c\u0010(\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0015\u001a\u0004\b'\u0010\u0017R\u001c\u0010+\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0015\u001a\u0004\b*\u0010\u0017R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u0012\u001a\u0004\b\r\u0010\u0004¨\u0006."}, d2 = {"Lk10/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lk10/b;", "a", "Lk10/b;", "b", "()Lk10/b;", "status", "Ljava/lang/String;", "c", "token", "Ljava/lang/Integer;", "getTokenTtlMin", "()Ljava/lang/Integer;", "tokenTtlMin", "d", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "wrEnabled", "e", "getEstimatedWaitTimeSec", "estimatedWaitTimeSec", "f", "getQueuePaused", "queuePaused", "g", "getWaitingProgress", "waitingProgress", "h", "getQueueNum", "queueNum", "i", "getNumOfCustomersAhead", "numOfCustomersAhead", "j", "lobbyPageURL", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CheckQueueData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("status")
    private final b status;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("token")
    private final String token;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("tokenTtlMin")
    private final Integer tokenTtlMin;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("wrEnabled")
    private final Boolean wrEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("estimatedWaitTimeSec")
    private final Integer estimatedWaitTimeSec;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("queuePaused")
    private final Boolean queuePaused;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("waitingProgress")
    private final Integer waitingProgress;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("queueNum")
    private final Integer queueNum;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("numOfCustomersAhead")
    private final Integer numOfCustomersAhead;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("lobbyPageURL")
    private final String lobbyPageURL;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLobbyPageURL() {
        return this.lobbyPageURL;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getWrEnabled() {
        return this.wrEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckQueueData)) {
            return false;
        }
        CheckQueueData checkQueueData = (CheckQueueData) other;
        return this.status == checkQueueData.status && s.e(this.token, checkQueueData.token) && s.e(this.tokenTtlMin, checkQueueData.tokenTtlMin) && s.e(this.wrEnabled, checkQueueData.wrEnabled) && s.e(this.estimatedWaitTimeSec, checkQueueData.estimatedWaitTimeSec) && s.e(this.queuePaused, checkQueueData.queuePaused) && s.e(this.waitingProgress, checkQueueData.waitingProgress) && s.e(this.queueNum, checkQueueData.queueNum) && s.e(this.numOfCustomersAhead, checkQueueData.numOfCustomersAhead) && s.e(this.lobbyPageURL, checkQueueData.lobbyPageURL);
    }

    public int hashCode() {
        b bVar = this.status;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        String str = this.token;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.tokenTtlMin;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.wrEnabled;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.estimatedWaitTimeSec;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.queuePaused;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.waitingProgress;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.queueNum;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.numOfCustomersAhead;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str2 = this.lobbyPageURL;
        return iHashCode9 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CheckQueueData(status=" + this.status + ", token=" + this.token + ", tokenTtlMin=" + this.tokenTtlMin + ", wrEnabled=" + this.wrEnabled + ", estimatedWaitTimeSec=" + this.estimatedWaitTimeSec + ", queuePaused=" + this.queuePaused + ", waitingProgress=" + this.waitingProgress + ", queueNum=" + this.queueNum + ", numOfCustomersAhead=" + this.numOfCustomersAhead + ", lobbyPageURL=" + this.lobbyPageURL + ")";
    }
}
