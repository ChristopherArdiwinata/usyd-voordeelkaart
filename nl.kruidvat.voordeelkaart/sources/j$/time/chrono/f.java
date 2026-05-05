package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements j$.time.temporal.n, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f40535e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f40536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40539d;

    static {
        j$.time.b.c(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public f(j jVar, int i11, int i12, int i13) {
        this.f40536a = jVar;
        this.f40537b = i11;
        this.f40538c = i12;
        this.f40539d = i13;
    }

    public final String toString() {
        if (this.f40537b == 0 && this.f40538c == 0 && this.f40539d == 0) {
            return this.f40536a.toString() + " P0D";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f40536a.toString());
        sb2.append(" P");
        int i11 = this.f40537b;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('Y');
        }
        int i12 = this.f40538c;
        if (i12 != 0) {
            sb2.append(i12);
            sb2.append('M');
        }
        int i13 = this.f40539d;
        if (i13 != 0) {
            sb2.append(i13);
            sb2.append('D');
        }
        return sb2.toString();
    }

    @Override // j$.time.temporal.n
    public final Temporal y(ChronoLocalDate chronoLocalDate) {
        Temporal temporalB;
        j jVar = (j) chronoLocalDate.e(j$.time.temporal.p.f40745b);
        if (jVar == null || this.f40536a.equals(jVar)) {
            if (this.f40538c != 0) {
                j$.time.temporal.r rVarB = this.f40536a.B(j$.time.temporal.a.MONTH_OF_YEAR);
                long j11 = (rVarB.f40751a == rVarB.f40752b && rVarB.f40753c == rVarB.f40754d && rVarB.d()) ? (rVarB.f40754d - rVarB.f40751a) + 1 : -1L;
                if (j11 > 0) {
                    temporalB = chronoLocalDate.b((((long) this.f40537b) * j11) + ((long) this.f40538c), (TemporalUnit) ChronoUnit.MONTHS);
                } else {
                    int i11 = this.f40537b;
                    ChronoLocalDate chronoLocalDateB = chronoLocalDate;
                    if (i11 != 0) {
                        chronoLocalDateB = chronoLocalDate.b(i11, (TemporalUnit) ChronoUnit.YEARS);
                    }
                    temporalB = chronoLocalDateB.b(this.f40538c, (TemporalUnit) ChronoUnit.MONTHS);
                }
            } else {
                int i12 = this.f40537b;
                temporalB = chronoLocalDate;
                if (i12 != 0) {
                    temporalB = chronoLocalDate.b(i12, (TemporalUnit) ChronoUnit.YEARS);
                }
            }
            int i13 = this.f40539d;
            return i13 != 0 ? temporalB.b(i13, ChronoUnit.DAYS) : temporalB;
        }
        throw new DateTimeException("Chronology mismatch, expected: " + this.f40536a.r() + ", actual: " + jVar.r());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f40537b == fVar.f40537b && this.f40538c == fVar.f40538c && this.f40539d == fVar.f40539d && this.f40536a.equals(fVar.f40536a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Integer.rotateLeft(this.f40539d, 16) + (Integer.rotateLeft(this.f40538c, 8) + this.f40537b)) ^ this.f40536a.hashCode();
    }

    public Object writeReplace() {
        return new c0((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
