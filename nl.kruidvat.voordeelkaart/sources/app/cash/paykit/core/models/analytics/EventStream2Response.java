package app.cash.paykit.core.models.analytics;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: EventStream2Response.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lapp/cash/paykit/core/models/analytics/EventStream2Response;", "", "", "failureCount", "invalidCount", "successCount", "<init>", "(III)V", "copy", "(III)Lapp/cash/paykit/core/models/analytics/EventStream2Response;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "c", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class EventStream2Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int failureCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int invalidCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int successCount;

    public EventStream2Response(@e(name = "failure_count") int i11, @e(name = "invalid_count") int i12, @e(name = "success_count") int i13) {
        this.failureCount = i11;
        this.invalidCount = i12;
        this.successCount = i13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getFailureCount() {
        return this.failureCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getInvalidCount() {
        return this.invalidCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSuccessCount() {
        return this.successCount;
    }

    public final EventStream2Response copy(@e(name = "failure_count") int failureCount, @e(name = "invalid_count") int invalidCount, @e(name = "success_count") int successCount) {
        return new EventStream2Response(failureCount, invalidCount, successCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventStream2Response)) {
            return false;
        }
        EventStream2Response eventStream2Response = (EventStream2Response) other;
        return this.failureCount == eventStream2Response.failureCount && this.invalidCount == eventStream2Response.invalidCount && this.successCount == eventStream2Response.successCount;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.failureCount) * 31) + Integer.hashCode(this.invalidCount)) * 31) + Integer.hashCode(this.successCount);
    }

    public String toString() {
        return "EventStream2Response(failureCount=" + this.failureCount + ", invalidCount=" + this.invalidCount + ", successCount=" + this.successCount + ")";
    }
}
