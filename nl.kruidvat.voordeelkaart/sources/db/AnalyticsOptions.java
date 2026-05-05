package db;

import android.util.Log;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import y60.b;

/* JADX INFO: renamed from: db.b, reason: from toString */
/* JADX INFO: compiled from: AnalyticsOptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BX\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010\u0013R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b\f\u0010#R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b\u0017\u0010\u0013\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, d2 = {"Ldb/b;", "", "Ly60/b;", "delay", "interval", "", "maxEntryCountPerProcess", "batchSize", "", "databaseName", "logLevel", "", "isLoggerDisabled", "applicationVersionCode", "<init>", "(JJIILjava/lang/String;IZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "d", "()J", "b", "e", "c", "I", "g", "Ljava/lang/String;", "f", "Z", "()Z", "h", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AnalyticsOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long delay;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long interval;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int maxEntryCountPerProcess;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int batchSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String databaseName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final int logLevel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoggerDisabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final int applicationVersionCode;

    public /* synthetic */ AnalyticsOptions(long j11, long j12, int i11, int i12, String str, int i13, boolean z11, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, i11, i12, str, i13, z11, i14);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getApplicationVersionCode() {
        return this.applicationVersionCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBatchSize() {
        return this.batchSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDatabaseName() {
        return this.databaseName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getDelay() {
        return this.delay;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getInterval() {
        return this.interval;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsOptions)) {
            return false;
        }
        AnalyticsOptions analyticsOptions = (AnalyticsOptions) other;
        return y60.b.q(this.delay, analyticsOptions.delay) && y60.b.q(this.interval, analyticsOptions.interval) && this.maxEntryCountPerProcess == analyticsOptions.maxEntryCountPerProcess && this.batchSize == analyticsOptions.batchSize && s.e(this.databaseName, analyticsOptions.databaseName) && this.logLevel == analyticsOptions.logLevel && this.isLoggerDisabled == analyticsOptions.isLoggerDisabled && this.applicationVersionCode == analyticsOptions.applicationVersionCode;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getLogLevel() {
        return this.logLevel;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getMaxEntryCountPerProcess() {
        return this.maxEntryCountPerProcess;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        int iG = ((((((((((y60.b.G(this.delay) * 31) + y60.b.G(this.interval)) * 31) + Integer.hashCode(this.maxEntryCountPerProcess)) * 31) + Integer.hashCode(this.batchSize)) * 31) + this.databaseName.hashCode()) * 31) + Integer.hashCode(this.logLevel)) * 31;
        boolean z11 = this.isLoggerDisabled;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((iG + r12) * 31) + Integer.hashCode(this.applicationVersionCode);
    }

    public String toString() {
        return "AnalyticsOptions(delay=" + y60.b.S(this.delay) + ", interval=" + y60.b.S(this.interval) + ", maxEntryCountPerProcess=" + this.maxEntryCountPerProcess + ", batchSize=" + this.batchSize + ", databaseName=" + this.databaseName + ", logLevel=" + this.logLevel + ", isLoggerDisabled=" + this.isLoggerDisabled + ", applicationVersionCode=" + this.applicationVersionCode + ")";
    }

    private AnalyticsOptions(long j11, long j12, int i11, int i12, String databaseName, int i13, boolean z11, int i14) {
        s.i(databaseName, "databaseName");
        this.delay = j11;
        this.interval = j12;
        this.maxEntryCountPerProcess = i11;
        this.batchSize = i12;
        this.databaseName = databaseName;
        this.logLevel = i13;
        this.isLoggerDisabled = z11;
        this.applicationVersionCode = i14;
        if (!y60.b.N(j12)) {
            Log.e("PayKit", "Options interval must be > 0");
        }
        if (y60.b.M(j11)) {
            Log.e("PayKit", "Options delay must be >= 0");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnalyticsOptions(long j11, long j12, int i11, int i12, String str, int i13, boolean z11, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        long jC;
        long jC2;
        if ((i15 & 1) != 0) {
            b.Companion companion = y60.b.INSTANCE;
            jC = y60.d.C(0, y60.e.SECONDS);
        } else {
            jC = j11;
        }
        if ((i15 & 2) != 0) {
            b.Companion companion2 = y60.b.INSTANCE;
            jC2 = y60.d.C(30, y60.e.SECONDS);
        } else {
            jC2 = j12;
        }
        this(jC, jC2, (i15 & 4) != 0 ? 30 : i11, (i15 & 8) != 0 ? 10 : i12, str, (i15 & 32) != 0 ? 6 : i13, (i15 & 64) != 0 ? false : z11, (i15 & 128) != 0 ? 0 : i14, null);
    }
}
