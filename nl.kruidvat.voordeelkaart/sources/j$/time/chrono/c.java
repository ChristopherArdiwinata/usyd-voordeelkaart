package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements ChronoLocalDate, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public abstract ChronoLocalDate I(long j11);

    public abstract ChronoLocalDate K(long j11);

    public abstract ChronoLocalDate S(long j11);

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public /* bridge */ /* synthetic */ Temporal a(long j11, j$.time.temporal.o oVar) {
        return a(j11, oVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public /* bridge */ /* synthetic */ Temporal c(long j11, TemporalUnit temporalUnit) {
        return c(j11, temporalUnit);
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ Temporal m(LocalDate localDate) {
        return m(localDate);
    }

    public static ChronoLocalDate y(j jVar, Temporal temporal) {
        ChronoLocalDate chronoLocalDate = (ChronoLocalDate) temporal;
        if (jVar.equals(chronoLocalDate.g())) {
            return chronoLocalDate;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + jVar.r() + ", actual: " + chronoLocalDate.g().r());
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public ChronoLocalDate b(long j11, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return super.b(j11, temporalUnit);
        }
        switch (b.f40526a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return I(j11);
            case 2:
                return I(Math.multiplyExact(j11, 7));
            case 3:
                return K(j11);
            case 4:
                return S(j11);
            case 5:
                return S(Math.multiplyExact(j11, 10));
            case 6:
                return S(Math.multiplyExact(j11, 100));
            case 7:
                return S(Math.multiplyExact(j11, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(j(aVar), j11), (j$.time.temporal.o) aVar);
            default:
                throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDate chronoLocalDateJ = g().J(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            Objects.requireNonNull(temporalUnit, "unit");
            return temporalUnit.between(this, chronoLocalDateJ);
        }
        switch (b.f40526a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return chronoLocalDateJ.M() - M();
            case 2:
                return (chronoLocalDateJ.M() - M()) / 7;
            case 3:
                return D(chronoLocalDateJ);
            case 4:
                return D(chronoLocalDateJ) / 12;
            case 5:
                return D(chronoLocalDateJ) / 120;
            case 6:
                return D(chronoLocalDateJ) / 1200;
            case 7:
                return D(chronoLocalDateJ) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return chronoLocalDateJ.j(aVar) - j(aVar);
            default:
                throw new j$.time.temporal.q("Unsupported unit: " + temporalUnit);
        }
    }

    public final long D(ChronoLocalDate chronoLocalDate) {
        if (g().B(j$.time.temporal.a.MONTH_OF_YEAR).f40754d != 12) {
            throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        long j11 = j(aVar) * 32;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_MONTH;
        return (((chronoLocalDate.j(aVar) * 32) + ((long) chronoLocalDate.h(aVar2))) - (j11 + ((long) h(aVar2)))) / 32;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDate) && compareTo((ChronoLocalDate) obj) == 0;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        long jM = M();
        return ((int) (jM ^ (jM >>> 32))) ^ g().hashCode();
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final String toString() {
        long j11 = j(j$.time.temporal.a.YEAR_OF_ERA);
        long j12 = j(j$.time.temporal.a.MONTH_OF_YEAR);
        long j13 = j(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append(g().toString());
        sb2.append(" ");
        sb2.append(Q());
        sb2.append(" ");
        sb2.append(j11);
        sb2.append(j12 < 10 ? "-0" : "-");
        sb2.append(j12);
        sb2.append(j13 < 10 ? "-0" : "-");
        sb2.append(j13);
        return sb2.toString();
    }
}
