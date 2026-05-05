package app.cash.paykit.core.models.analytics;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: EventStream2Event.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJB\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lapp/cash/paykit/core/models/analytics/EventStream2Event;", "", "", "appName", "catalogName", "jsonData", "", "recordedAt", "uuid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)Lapp/cash/paykit/core/models/analytics/EventStream2Event;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "d", "J", "()J", "e", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class EventStream2Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String appName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String catalogName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String jsonData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final long recordedAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String uuid;

    public EventStream2Event(@e(name = "app_name") String appName, @e(name = "catalog_name") String catalogName, @e(name = "json_data") String jsonData, @e(name = "recorded_at_usec") long j11, @e(name = "uuid") String uuid) {
        s.i(appName, "appName");
        s.i(catalogName, "catalogName");
        s.i(jsonData, "jsonData");
        s.i(uuid, "uuid");
        this.appName = appName;
        this.catalogName = catalogName;
        this.jsonData = jsonData;
        this.recordedAt = j11;
        this.uuid = uuid;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCatalogName() {
        return this.catalogName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getJsonData() {
        return this.jsonData;
    }

    public final EventStream2Event copy(@e(name = "app_name") String appName, @e(name = "catalog_name") String catalogName, @e(name = "json_data") String jsonData, @e(name = "recorded_at_usec") long recordedAt, @e(name = "uuid") String uuid) {
        s.i(appName, "appName");
        s.i(catalogName, "catalogName");
        s.i(jsonData, "jsonData");
        s.i(uuid, "uuid");
        return new EventStream2Event(appName, catalogName, jsonData, recordedAt, uuid);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getRecordedAt() {
        return this.recordedAt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventStream2Event)) {
            return false;
        }
        EventStream2Event eventStream2Event = (EventStream2Event) other;
        return s.e(this.appName, eventStream2Event.appName) && s.e(this.catalogName, eventStream2Event.catalogName) && s.e(this.jsonData, eventStream2Event.jsonData) && this.recordedAt == eventStream2Event.recordedAt && s.e(this.uuid, eventStream2Event.uuid);
    }

    public int hashCode() {
        return (((((((this.appName.hashCode() * 31) + this.catalogName.hashCode()) * 31) + this.jsonData.hashCode()) * 31) + Long.hashCode(this.recordedAt)) * 31) + this.uuid.hashCode();
    }

    public String toString() {
        return "EventStream2Event(appName=" + this.appName + ", catalogName=" + this.catalogName + ", jsonData=" + this.jsonData + ", recordedAt=" + this.recordedAt + ", uuid=" + this.uuid + ")";
    }
}
