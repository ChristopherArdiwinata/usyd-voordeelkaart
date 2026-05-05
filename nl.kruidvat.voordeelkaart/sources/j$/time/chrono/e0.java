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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f40534c = new e0();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    @Override // j$.time.chrono.j
    public final k E(int i11) {
        if (i11 == 0) {
            return h0.BEFORE_BE;
        }
        if (i11 == 1) {
            return h0.BE;
        }
        throw new DateTimeException("Invalid era: " + i11);
    }

    @Override // j$.time.chrono.j
    public final String r() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.j
    public final String u() {
        return "buddhist";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate T(int i11, int i12, int i13) {
        return new g0(LocalDate.g0(i11 - 543, i12, i13));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate w(int i11, int i12) {
        return new g0(LocalDate.i0(i11 - 543, i12));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate q(long j11) {
        return new g0(LocalDate.h0(j11));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate O() {
        return new g0(LocalDate.from(LocalDate.f0(j$.time.b.e())));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate J(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof g0) {
            return (g0) temporalAccessor;
        }
        return new g0(LocalDate.from(temporalAccessor));
    }

    @Override // j$.time.chrono.j
    public final boolean a0(long j11) {
        return q.f40565c.a0(j11 - 543);
    }

    @Override // j$.time.chrono.j
    public final int F(k kVar, int i11) {
        if (kVar instanceof h0) {
            return kVar == h0.BE ? i11 : 1 - i11;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    private e0() {
    }

    @Override // j$.time.chrono.j
    public final List C() {
        return j$.time.b.c(h0.values());
    }

    @Override // j$.time.chrono.j
    public final j$.time.temporal.r B(j$.time.temporal.a aVar) {
        int i11 = d0.f40531a[aVar.ordinal()];
        if (i11 == 1) {
            j$.time.temporal.r rVar = j$.time.temporal.a.PROLEPTIC_MONTH.f40727b;
            return j$.time.temporal.r.f(rVar.f40751a + 6516, rVar.f40754d + 6516);
        }
        if (i11 == 2) {
            j$.time.temporal.r rVar2 = j$.time.temporal.a.YEAR.f40727b;
            return j$.time.temporal.r.g(1L, (-(rVar2.f40751a + 543)) + 1, rVar2.f40754d + 543);
        }
        if (i11 != 3) {
            return aVar.f40727b;
        }
        j$.time.temporal.r rVar3 = j$.time.temporal.a.YEAR.f40727b;
        return j$.time.temporal.r.f(rVar3.f40751a + 543, rVar3.f40754d + 543);
    }

    @Override // j$.time.chrono.a, j$.time.chrono.j
    public final ChronoLocalDate V(Map map, ResolverStyle resolverStyle) {
        return (g0) super.V(map, resolverStyle);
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
