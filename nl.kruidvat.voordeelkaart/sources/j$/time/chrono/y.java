package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.format.ResolverStyle;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f40580c = new y();
    private static final long serialVersionUID = 1039765215346859963L;

    @Override // j$.time.chrono.j
    public final String r() {
        return "Minguo";
    }

    @Override // j$.time.chrono.j
    public final k E(int i11) {
        if (i11 == 0) {
            return b0.BEFORE_ROC;
        }
        if (i11 == 1) {
            return b0.ROC;
        }
        throw new DateTimeException("Invalid era: " + i11);
    }

    @Override // j$.time.chrono.j
    public final String u() {
        return "roc";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate T(int i11, int i12, int i13) {
        return new a0(LocalDate.g0(i11 + 1911, i12, i13));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate w(int i11, int i12) {
        return new a0(LocalDate.i0(i11 + 1911, i12));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate q(long j11) {
        return new a0(LocalDate.h0(j11));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate O() {
        return new a0(LocalDate.from(LocalDate.f0(j$.time.b.e())));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate J(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof a0) {
            return (a0) temporalAccessor;
        }
        return new a0(LocalDate.from(temporalAccessor));
    }

    @Override // j$.time.chrono.j
    public final boolean a0(long j11) {
        return q.f40565c.a0(j11 + 1911);
    }

    @Override // j$.time.chrono.j
    public final int F(k kVar, int i11) {
        if (kVar instanceof b0) {
            return kVar == b0.ROC ? i11 : 1 - i11;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.j
    public final List C() {
        return j$.time.b.c(b0.values());
    }

    @Override // j$.time.chrono.j
    public final j$.time.temporal.r B(j$.time.temporal.a aVar) {
        int i11 = x.f40579a[aVar.ordinal()];
        if (i11 == 1) {
            j$.time.temporal.r rVar = j$.time.temporal.a.PROLEPTIC_MONTH.f40727b;
            return j$.time.temporal.r.f(rVar.f40751a - 22932, rVar.f40754d - 22932);
        }
        if (i11 == 2) {
            j$.time.temporal.r rVar2 = j$.time.temporal.a.YEAR.f40727b;
            return j$.time.temporal.r.g(1L, rVar2.f40754d - 1911, (-rVar2.f40751a) + 1912);
        }
        if (i11 != 3) {
            return aVar.f40727b;
        }
        j$.time.temporal.r rVar3 = j$.time.temporal.a.YEAR.f40727b;
        return j$.time.temporal.r.f(rVar3.f40751a - 1911, rVar3.f40754d - 1911);
    }

    @Override // j$.time.chrono.a, j$.time.chrono.j
    public final ChronoLocalDate V(Map map, ResolverStyle resolverStyle) {
        return (a0) super.V(map, resolverStyle);
    }

    private y() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime W(Instant instant, ZoneId zoneId) {
        return i.I(this, instant, zoneId);
    }

    public Object writeReplace() {
        return new c0((byte) 1, this);
    }
}
