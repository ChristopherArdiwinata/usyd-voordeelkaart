package j$.time;

import j$.time.format.DateTimeFormatterBuilder;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements j$.time.temporal.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40586a;

    public /* synthetic */ f(int i11) {
        this.f40586a = i11;
    }

    @Override // j$.time.temporal.l
    public Temporal f(Temporal temporal) {
        j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_MONTH;
        return temporal.a(temporal.l(aVar).f40754d, aVar);
    }

    public Object l(TemporalAccessor temporalAccessor) {
        int i11 = this.f40586a;
        f fVar = j$.time.temporal.p.f40744a;
        switch (i11) {
            case 0:
                return LocalDate.from(temporalAccessor);
            case 1:
                return LocalDateTime.D(temporalAccessor);
            case 2:
                return ZonedDateTime.D(temporalAccessor);
            case 3:
                f fVar2 = DateTimeFormatterBuilder.f40595h;
                ZoneId zoneId = (ZoneId) temporalAccessor.e(fVar);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 4:
            default:
                j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_DAY;
                if (temporalAccessor.i(aVar)) {
                    return j.Z(temporalAccessor.j(aVar));
                }
                return null;
            case 5:
                return (ZoneId) temporalAccessor.e(fVar);
            case 6:
                return (j$.time.chrono.j) temporalAccessor.e(j$.time.temporal.p.f40745b);
            case 7:
                return (TemporalUnit) temporalAccessor.e(j$.time.temporal.p.f40746c);
            case 8:
                j$.time.temporal.a aVar2 = j$.time.temporal.a.OFFSET_SECONDS;
                if (temporalAccessor.i(aVar2)) {
                    return ZoneOffset.f0(temporalAccessor.h(aVar2));
                }
                return null;
            case 9:
                ZoneId zoneId2 = (ZoneId) temporalAccessor.e(fVar);
                return zoneId2 != null ? zoneId2 : (ZoneId) temporalAccessor.e(j$.time.temporal.p.f40747d);
            case 10:
                j$.time.temporal.a aVar3 = j$.time.temporal.a.EPOCH_DAY;
                if (temporalAccessor.i(aVar3)) {
                    return LocalDate.h0(temporalAccessor.j(aVar3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f40586a) {
            case 5:
                return "ZoneId";
            case 6:
                return "Chronology";
            case 7:
                return "Precision";
            case 8:
                return "ZoneOffset";
            case 9:
                return "Zone";
            case 10:
                return "LocalDate";
            case 11:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
