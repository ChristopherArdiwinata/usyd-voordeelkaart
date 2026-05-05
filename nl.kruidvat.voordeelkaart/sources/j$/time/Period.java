package j$.time;

import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class Period implements j$.time.temporal.n, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Period f40507d = new Period(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40510c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        b.c(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public static Period between(LocalDate localDate, LocalDate localDate2) {
        localDate.getClass();
        LocalDate localDateFrom = LocalDate.from(localDate2);
        long jZ = localDateFrom.Z() - localDate.Z();
        int iC0 = localDateFrom.f40499c - localDate.f40499c;
        if (jZ > 0 && iC0 < 0) {
            jZ--;
            iC0 = (int) (localDateFrom.M() - localDate.plusMonths(jZ).M());
        } else if (jZ < 0 && iC0 > 0) {
            jZ++;
            iC0 -= localDateFrom.c0();
        }
        return a(Math.toIntExact(jZ / 12), (int) (jZ % 12), iC0);
    }

    public static Period a(int i11, int i12, int i13) {
        if ((i11 | i12 | i13) == 0) {
            return f40507d;
        }
        return new Period(i11, i12, i13);
    }

    public Period(int i11, int i12, int i13) {
        this.f40508a = i11;
        this.f40509b = i12;
        this.f40510c = i13;
    }

    public int getYears() {
        return this.f40508a;
    }

    @Override // j$.time.temporal.n
    public final Temporal y(ChronoLocalDate chronoLocalDate) {
        ChronoLocalDate chronoLocalDateB;
        j$.time.chrono.j jVar = (j$.time.chrono.j) chronoLocalDate.e(j$.time.temporal.p.f40745b);
        if (jVar == null || j$.time.chrono.q.f40565c.equals(jVar)) {
            int i11 = this.f40509b;
            if (i11 != 0) {
                long j11 = (((long) this.f40508a) * 12) + ((long) i11);
                chronoLocalDateB = chronoLocalDate;
                if (j11 != 0) {
                    chronoLocalDateB = chronoLocalDate.b(j11, (TemporalUnit) ChronoUnit.MONTHS);
                }
            } else {
                int i12 = this.f40508a;
                chronoLocalDateB = chronoLocalDate;
                if (i12 != 0) {
                    chronoLocalDateB = chronoLocalDate.b(i12, (TemporalUnit) ChronoUnit.YEARS);
                }
            }
            int i13 = this.f40510c;
            return i13 != 0 ? chronoLocalDateB.b(i13, (TemporalUnit) ChronoUnit.DAYS) : chronoLocalDateB;
        }
        throw new DateTimeException("Chronology mismatch, expected: ISO, actual: " + jVar.r());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Period) {
            Period period = (Period) obj;
            if (this.f40508a == period.f40508a && this.f40509b == period.f40509b && this.f40510c == period.f40510c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f40510c, 16) + Integer.rotateLeft(this.f40509b, 8) + this.f40508a;
    }

    public final String toString() {
        if (this == f40507d) {
            return "P0D";
        }
        StringBuilder sb2 = new StringBuilder(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m);
        int i11 = this.f40508a;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('Y');
        }
        int i12 = this.f40509b;
        if (i12 != 0) {
            sb2.append(i12);
            sb2.append('M');
        }
        int i13 = this.f40510c;
        if (i13 != 0) {
            sb2.append(i13);
            sb2.append('D');
        }
        return sb2.toString();
    }

    private Object writeReplace() {
        return new r((byte) 14, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
