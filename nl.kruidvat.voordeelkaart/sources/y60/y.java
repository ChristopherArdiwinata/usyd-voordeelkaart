package y60;

import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u000fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0019"}, d2 = {"Ly60/y;", "", "", "year", "month", "day", "hour", "minute", "second", "nanosecond", "<init>", "(IIIIIII)V", "", "toString", "()Ljava/lang/String;", "a", "I", "g", "()I", "b", "d", "c", "e", "f", "h", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class y {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int year;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int month;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int day;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int hour;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int minute;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int second;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int nanosecond;

    /* JADX INFO: renamed from: y60.y$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ly60/y$a;", "", "<init>", "()V", "Ly60/i;", "instant", "Ly60/y;", "a", "(Ly60/i;)Ly60/y;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final y a(i instant) {
            long j11;
            long j12;
            kotlin.jvm.internal.s.i(instant, "instant");
            long epochSeconds = instant.getEpochSeconds();
            long j13 = epochSeconds / 86400;
            if ((epochSeconds ^ 86400) < 0 && j13 * 86400 != epochSeconds) {
                j13--;
            }
            long j14 = epochSeconds % 86400;
            int i11 = (int) (j14 + (86400 & (((j14 ^ 86400) & ((-j14) | j14)) >> 63)));
            long j15 = (j13 + ((long) 719528)) - ((long) 60);
            if (j15 < 0) {
                j11 = -1;
                long j16 = 146097;
                long j17 = ((j15 + 1) / j16) - 1;
                j12 = ((long) Constants.MINIMAL_ERROR_STATUS_CODE) * j17;
                j15 += (-j17) * j16;
            } else {
                j11 = -1;
                j12 = 0;
            }
            long j18 = Constants.MINIMAL_ERROR_STATUS_CODE;
            long j19 = ((j18 * j15) + ((long) 591)) / ((long) 146097);
            long j21 = 365;
            long j22 = 4;
            long j23 = 100;
            long j24 = j15 - ((((j21 * j19) + (j19 / j22)) - (j19 / j23)) + (j19 / j18));
            if (j24 < 0) {
                j19 += j11;
                j24 = j15 - ((((j21 * j19) + (j19 / j22)) - (j19 / j23)) + (j19 / j18));
            }
            int i12 = (int) j24;
            int i13 = ((i12 * 5) + 2) / 153;
            int i14 = i11 / 3600;
            int i15 = i11 - (i14 * 3600);
            int i16 = i15 / 60;
            return new y((int) (j19 + j12 + ((long) (i13 / 10))), ((i13 + 2) % 12) + 1, (i12 - (((i13 * 306) + 5) / 10)) + 1, i14, i16, i15 - (i16 * 60), instant.getNanosecondsOfSecond());
        }

        private Companion() {
        }
    }

    public y(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.year = i11;
        this.month = i12;
        this.day = i13;
        this.hour = i14;
        this.minute = i15;
        this.second = i16;
        this.nanosecond = i17;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getHour() {
        return this.hour;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMinute() {
        return this.minute;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getNanosecond() {
        return this.nanosecond;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getSecond() {
        return this.second;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    public String toString() {
        return "UnboundLocalDateTime(" + this.year + '-' + this.month + '-' + this.day + ' ' + this.hour + ':' + this.minute + ':' + this.second + com.modiface.mfecommon.utils.h.f20778d + this.nanosecond + ')';
    }
}
