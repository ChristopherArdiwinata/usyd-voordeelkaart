package nl.kruidvat.customer.utils;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: nl.kruidvat.customer.utils.m, reason: from toString */
/* JADX INFO: compiled from: ConnectivityHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnl/kruidvat/customer/utils/m;", "", "", "connectionState", "", "timestamp", "<init>", "(Ljava/lang/String;J)V", "a", "(Ljava/lang/String;J)Lnl/kruidvat/customer/utils/m;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "J", "getTimestamp", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ConnectionUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String connectionState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    public ConnectionUiState() {
        this(null, 0L, 3, null);
    }

    public final ConnectionUiState a(String connectionState, long timestamp) {
        kotlin.jvm.internal.s.i(connectionState, "connectionState");
        return new ConnectionUiState(connectionState, timestamp);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getConnectionState() {
        return this.connectionState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionUiState)) {
            return false;
        }
        ConnectionUiState connectionUiState = (ConnectionUiState) other;
        return kotlin.jvm.internal.s.e(this.connectionState, connectionUiState.connectionState) && this.timestamp == connectionUiState.timestamp;
    }

    public int hashCode() {
        return (this.connectionState.hashCode() * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "ConnectionUiState(connectionState=" + this.connectionState + ", timestamp=" + this.timestamp + ")";
    }

    public ConnectionUiState(String connectionState, long j11) {
        kotlin.jvm.internal.s.i(connectionState, "connectionState");
        this.connectionState = connectionState;
        this.timestamp = j11;
    }

    public /* synthetic */ ConnectionUiState(String str, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "UNKNOWN" : str, (i11 & 2) != 0 ? System.currentTimeMillis() : j11);
    }
}
