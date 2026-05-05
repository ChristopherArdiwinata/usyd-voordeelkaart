package j$.time;

import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class Duration implements j$.time.temporal.n, Comparable<Duration>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Duration f40489c = new Duration(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f40490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40491b;

    @Override // java.lang.Comparable
    public final int compareTo(Duration duration) {
        Duration duration2 = duration;
        int iCompare = Long.compare(this.f40490a, duration2.f40490a);
        return iCompare != 0 ? iCompare : this.f40491b - duration2.f40491b;
    }

    static {
        BigInteger.valueOf(1000000000L);
    }

    public static Duration I(long j11) {
        long j12 = j11 / 1000000000;
        int i11 = (int) (j11 % 1000000000);
        if (i11 < 0) {
            i11 = (int) (((long) i11) + 1000000000);
            j12--;
        }
        return D(j12, i11);
    }

    public static Duration between(Temporal temporal, Temporal temporal2) {
        try {
            return I(temporal.until(temporal2, ChronoUnit.NANOS));
        } catch (DateTimeException | ArithmeticException unused) {
            long jUntil = temporal.until(temporal2, ChronoUnit.SECONDS);
            long j11 = 0;
            try {
                j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
                long j12 = temporal2.j(aVar) - temporal.j(aVar);
                if (jUntil > 0 && j12 < 0) {
                    jUntil++;
                } else if (jUntil < 0 && j12 > 0) {
                    jUntil--;
                }
                j11 = j12;
            } catch (DateTimeException unused2) {
            }
            return D(Math.addExact(jUntil, Math.floorDiv(j11, 1000000000L)), (int) Math.floorMod(j11, 1000000000L));
        }
    }

    public static Duration D(long j11, int i11) {
        if ((((long) i11) | j11) == 0) {
            return f40489c;
        }
        return new Duration(j11, i11);
    }

    public Duration(long j11, int i11) {
        this.f40490a = j11;
        this.f40491b = i11;
    }

    public boolean isNegative() {
        return this.f40490a < 0;
    }

    public long getSeconds() {
        return this.f40490a;
    }

    @Override // j$.time.temporal.n
    public final Temporal y(ChronoLocalDate chronoLocalDate) {
        long j11 = this.f40490a;
        ChronoLocalDate chronoLocalDateB = chronoLocalDate;
        if (j11 != 0) {
            chronoLocalDateB = chronoLocalDate.b(j11, (TemporalUnit) ChronoUnit.SECONDS);
        }
        int i11 = this.f40491b;
        return i11 != 0 ? chronoLocalDateB.b(i11, (TemporalUnit) ChronoUnit.NANOS) : chronoLocalDateB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Duration) {
            Duration duration = (Duration) obj;
            if (this.f40490a == duration.f40490a && this.f40491b == duration.f40491b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f40490a;
        return (this.f40491b * 51) + ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        if (this == f40489c) {
            return "PT0S";
        }
        long j11 = this.f40490a;
        if (j11 < 0 && this.f40491b > 0) {
            j11++;
        }
        long j12 = j11 / 3600;
        int i11 = (int) ((j11 % 3600) / 60);
        int i12 = (int) (j11 % 60);
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("PT");
        if (j12 != 0) {
            sb2.append(j12);
            sb2.append('H');
        }
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('M');
        }
        if (i12 == 0 && this.f40491b == 0 && sb2.length() > 2) {
            return sb2.toString();
        }
        if (this.f40490a < 0 && this.f40491b > 0 && i12 == 0) {
            sb2.append("-0");
        } else {
            sb2.append(i12);
        }
        if (this.f40491b > 0) {
            int length = sb2.length();
            if (this.f40490a < 0) {
                sb2.append(2000000000 - ((long) this.f40491b));
            } else {
                sb2.append(((long) this.f40491b) + 1000000000);
            }
            while (sb2.charAt(sb2.length() - 1) == '0') {
                sb2.setLength(sb2.length() - 1);
            }
            sb2.setCharAt(length, com.modiface.mfecommon.utils.h.f20778d);
        }
        sb2.append('S');
        return sb2.toString();
    }

    private Object writeReplace() {
        return new r((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
