package y60;

import com.adyen.threeds2.R;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0016B\u0019\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, d2 = {"Ly60/i;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "epochSeconds", "", "nanosecondsOfSecond", "<init>", "(JI)V", "other", "c", "(Ly60/i;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "d", "()J", "b", "I", "h", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i implements Comparable<i>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final i f90074d = new i(-31557014167219200L, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final i f90075e = new i(31556889864403199L, 999999999);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long epochSeconds;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int nanosecondsOfSecond;

    /* JADX INFO: renamed from: y60.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Ly60/i$a;", "", "<init>", "()V", "", "epochSeconds", "nanosecondAdjustment", "Ly60/i;", "b", "(JJ)Ly60/i;", "", "a", "(JI)Ly60/i;", "", "input", "e", "(Ljava/lang/CharSequence;)Ly60/i;", "MIN", "Ly60/i;", "d", "()Ly60/i;", "MAX", "c", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a(long epochSeconds, int nanosecondAdjustment) {
            return b(epochSeconds, nanosecondAdjustment);
        }

        public final i b(long epochSeconds, long nanosecondAdjustment) {
            long j11 = nanosecondAdjustment / 1000000000;
            if ((nanosecondAdjustment ^ 1000000000) < 0 && j11 * 1000000000 != nanosecondAdjustment) {
                j11--;
            }
            long j12 = epochSeconds + j11;
            if ((epochSeconds ^ j12) < 0 && (j11 ^ epochSeconds) >= 0) {
                return epochSeconds > 0 ? i.INSTANCE.c() : i.INSTANCE.d();
            }
            if (j12 < -31557014167219200L) {
                return d();
            }
            if (j12 > 31556889864403199L) {
                return c();
            }
            long j13 = nanosecondAdjustment % 1000000000;
            return new i(j12, (int) (j13 + ((((j13 ^ 1000000000) & ((-j13) | j13)) >> 63) & 1000000000)));
        }

        public final i c() {
            return i.f90075e;
        }

        public final i d() {
            return i.f90074d;
        }

        public final i e(CharSequence input) {
            kotlin.jvm.internal.s.i(input, "input");
            return q.n(input).toInstant();
        }

        private Companion() {
        }
    }

    public i(long j11, int i11) {
        this.epochSeconds = j11;
        this.nanosecondsOfSecond = i11;
        if (-31557014167219200L > j11 || j11 >= 31556889864403200L) {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(i other) {
        kotlin.jvm.internal.s.i(other, "other");
        int iL = kotlin.jvm.internal.s.l(this.epochSeconds, other.epochSeconds);
        return iL != 0 ? iL : kotlin.jvm.internal.s.k(this.nanosecondsOfSecond, other.nanosecondsOfSecond);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof i)) {
            return false;
        }
        i iVar = (i) other;
        return this.epochSeconds == iVar.epochSeconds && this.nanosecondsOfSecond == iVar.nanosecondsOfSecond;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    public int hashCode() {
        return Long.hashCode(this.epochSeconds) + (this.nanosecondsOfSecond * 51);
    }

    public String toString() {
        return q.j(this);
    }
}
