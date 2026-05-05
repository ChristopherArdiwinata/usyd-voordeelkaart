package j$.time.zone;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.chrono.q;
import j$.time.j;
import j$.time.l;
import j$.time.temporal.m;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f40799i = new long[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e[] f40800j = new e[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final LocalDateTime[] f40801k = new LocalDateTime[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b[] f40802l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f40803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset[] f40804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f40805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LocalDateTime[] f40806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ZoneOffset[] f40807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e[] f40808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeZone f40809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient ConcurrentMap f40810h = new ConcurrentHashMap();

    public static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTime2 = bVar.f40785b;
        if (bVar.y()) {
            if (localDateTime.isBefore(localDateTime2)) {
                return bVar.f40786c;
            }
            if (!localDateTime.isBefore(bVar.f40785b.Z(bVar.f40787d.f40516b - bVar.f40786c.f40516b))) {
                return bVar.f40787d;
            }
        } else {
            if (!localDateTime.isBefore(localDateTime2)) {
                return bVar.f40787d;
            }
            if (localDateTime.isBefore(bVar.f40785b.Z(bVar.f40787d.f40516b - bVar.f40786c.f40516b))) {
                return bVar.f40786c;
            }
        }
        return bVar;
    }

    public f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f40803a = jArr;
        this.f40804b = zoneOffsetArr;
        this.f40805c = jArr2;
        this.f40807e = zoneOffsetArr2;
        this.f40808f = eVarArr;
        if (jArr2.length == 0) {
            this.f40806d = f40801k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 < jArr2.length) {
                int i12 = i11 + 1;
                b bVar = new b(jArr2[i11], zoneOffsetArr2[i11], zoneOffsetArr2[i12]);
                if (bVar.y()) {
                    arrayList.add(bVar.f40785b);
                    arrayList.add(bVar.f40785b.Z(bVar.f40787d.f40516b - bVar.f40786c.f40516b));
                } else {
                    arrayList.add(bVar.f40785b.Z(bVar.f40787d.f40516b - bVar.f40786c.f40516b));
                    arrayList.add(bVar.f40785b);
                }
                i11 = i12;
            }
            this.f40806d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f40809g = null;
    }

    public f(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.f40804b = zoneOffsetArr;
        long[] jArr = f40799i;
        this.f40803a = jArr;
        this.f40805c = jArr;
        this.f40806d = f40801k;
        this.f40807e = zoneOffsetArr;
        this.f40808f = f40800j;
        this.f40809g = null;
    }

    public f(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {i(timeZone.getRawOffset())};
        this.f40804b = zoneOffsetArr;
        long[] jArr = f40799i;
        this.f40803a = jArr;
        this.f40805c = jArr;
        this.f40806d = f40801k;
        this.f40807e = zoneOffsetArr;
        this.f40808f = f40800j;
        this.f40809g = timeZone;
    }

    public static ZoneOffset i(int i11) {
        return ZoneOffset.f0(i11 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f40809g != null ? (byte) 100 : (byte) 1, this);
    }

    public static int c(long j11, ZoneOffset zoneOffset) {
        return LocalDate.h0(Math.floorDiv(j11 + ((long) zoneOffset.f40516b), 86400)).getYear();
    }

    public final boolean h() {
        b bVar;
        TimeZone timeZone = this.f40809g;
        if (timeZone != null) {
            if (timeZone.useDaylightTime() || this.f40809g.getDSTSavings() != 0) {
                return false;
            }
            Instant instant = Instant.f40492c;
            j$.time.a.f40521b.getClass();
            Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
            b bVar2 = null;
            if (this.f40809g != null) {
                long epochSecond = instantOfEpochMilli.getEpochSecond();
                if (instantOfEpochMilli.getNano() > 0 && epochSecond < Long.MAX_VALUE) {
                    epochSecond++;
                }
                int iC = c(epochSecond, d(instantOfEpochMilli));
                b[] bVarArrB = b(iC);
                int length = bVarArrB.length - 1;
                while (true) {
                    if (length >= 0) {
                        bVar = bVarArrB[length];
                        if (epochSecond > bVar.f40784a) {
                            break;
                        }
                        length--;
                    } else if (iC > 1800) {
                        b[] bVarArrB2 = b(iC - 1);
                        for (int length2 = bVarArrB2.length - 1; length2 >= 0; length2--) {
                            bVar = bVarArrB2[length2];
                            if (epochSecond <= bVar.f40784a) {
                            }
                        }
                        j$.time.a.f40521b.getClass();
                        long jMin = Math.min(epochSecond - 31104000, (System.currentTimeMillis() / 1000) + 31968000);
                        int offset = this.f40809g.getOffset((epochSecond - 1) * 1000);
                        long jM = LocalDate.g0(1800, 1, 1).M() * 86400;
                        while (true) {
                            if (jM > jMin) {
                                break;
                            }
                            int offset2 = this.f40809g.getOffset(jMin * 1000);
                            if (offset != offset2) {
                                int iC2 = c(jMin, i(offset2));
                                b[] bVarArrB3 = b(iC2 + 1);
                                int length3 = bVarArrB3.length - 1;
                                while (true) {
                                    if (length3 < 0) {
                                        b[] bVarArrB4 = b(iC2);
                                        bVar2 = bVarArrB4[bVarArrB4.length - 1];
                                        break;
                                    }
                                    bVar2 = bVarArrB3[length3];
                                    if (epochSecond > bVar2.f40784a) {
                                        break;
                                    }
                                    length3--;
                                }
                            } else {
                                jMin -= 7776000;
                            }
                        }
                    }
                }
                bVar2 = bVar;
            } else if (this.f40805c.length != 0) {
                long epochSecond2 = instantOfEpochMilli.getEpochSecond();
                if (instantOfEpochMilli.getNano() > 0 && epochSecond2 < Long.MAX_VALUE) {
                    epochSecond2++;
                }
                long[] jArr = this.f40805c;
                long j11 = jArr[jArr.length - 1];
                if (this.f40808f.length <= 0 || epochSecond2 <= j11) {
                    int iBinarySearch = Arrays.binarySearch(this.f40805c, epochSecond2);
                    if (iBinarySearch < 0) {
                        iBinarySearch = (-iBinarySearch) - 1;
                    }
                    if (iBinarySearch > 0) {
                        int i11 = iBinarySearch - 1;
                        long j12 = this.f40805c[i11];
                        ZoneOffset[] zoneOffsetArr = this.f40807e;
                        bVar2 = new b(j12, zoneOffsetArr[i11], zoneOffsetArr[iBinarySearch]);
                    }
                } else {
                    ZoneOffset[] zoneOffsetArr2 = this.f40807e;
                    ZoneOffset zoneOffset = zoneOffsetArr2[zoneOffsetArr2.length - 1];
                    int iC3 = c(epochSecond2, zoneOffset);
                    b[] bVarArrB5 = b(iC3);
                    int length4 = bVarArrB5.length - 1;
                    while (true) {
                        if (length4 < 0) {
                            int i12 = iC3 - 1;
                            if (i12 > c(j11, zoneOffset)) {
                                b[] bVarArrB6 = b(i12);
                                bVar2 = bVarArrB6[bVarArrB6.length - 1];
                            }
                        } else {
                            b bVar3 = bVarArrB5[length4];
                            if (epochSecond2 > bVar3.f40784a) {
                                bVar2 = bVar3;
                                break;
                            }
                            length4--;
                        }
                    }
                }
            }
            if (bVar2 != null) {
                return false;
            }
        } else if (this.f40805c.length != 0) {
            return false;
        }
        return true;
    }

    public final ZoneOffset d(Instant instant) {
        TimeZone timeZone = this.f40809g;
        if (timeZone != null) {
            return i(timeZone.getOffset(instant.toEpochMilli()));
        }
        if (this.f40805c.length == 0) {
            return this.f40804b[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.f40808f.length > 0) {
            if (epochSecond > this.f40805c[r7.length - 1]) {
                b[] bVarArrB = b(c(epochSecond, this.f40807e[r7.length - 1]));
                b bVar = null;
                for (int i11 = 0; i11 < bVarArrB.length; i11++) {
                    bVar = bVarArrB[i11];
                    if (epochSecond < bVar.f40784a) {
                        return bVar.f40786c;
                    }
                }
                return bVar.f40787d;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.f40805c, epochSecond);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.f40807e[iBinarySearch + 1];
    }

    public final List f(LocalDateTime localDateTime) {
        Object objE = e(localDateTime);
        if (!(objE instanceof b)) {
            return Collections.singletonList((ZoneOffset) objE);
        }
        b bVar = (b) objE;
        return bVar.y() ? Collections.EMPTY_LIST : j$.time.b.c(new Object[]{bVar.f40786c, bVar.f40787d});
    }

    public final Object e(LocalDateTime localDateTime) {
        Object obj = null;
        int i11 = 0;
        if (this.f40809g != null) {
            b[] bVarArrB = b(localDateTime.f40502a.getYear());
            if (bVarArrB.length == 0) {
                return i(this.f40809g.getOffset(localDateTime.x(this.f40804b[0]) * 1000));
            }
            int length = bVarArrB.length;
            while (i11 < length) {
                b bVar = bVarArrB[i11];
                Object objA = a(localDateTime, bVar);
                if ((objA instanceof b) || objA.equals(bVar.f40786c)) {
                    return objA;
                }
                i11++;
                obj = objA;
            }
            return obj;
        }
        if (this.f40805c.length == 0) {
            return this.f40804b[0];
        }
        if (this.f40808f.length > 0) {
            if (localDateTime.isAfter(this.f40806d[r0.length - 1])) {
                b[] bVarArrB2 = b(localDateTime.f40502a.getYear());
                int length2 = bVarArrB2.length;
                while (i11 < length2) {
                    b bVar2 = bVarArrB2[i11];
                    Object objA2 = a(localDateTime, bVar2);
                    if ((objA2 instanceof b) || objA2.equals(bVar2.f40786c)) {
                        return objA2;
                    }
                    i11++;
                    obj = objA2;
                }
                return obj;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.f40806d, localDateTime);
        if (iBinarySearch == -1) {
            return this.f40807e[0];
        }
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        } else {
            Object[] objArr = this.f40806d;
            if (iBinarySearch < objArr.length - 1) {
                int i12 = iBinarySearch + 1;
                if (objArr[iBinarySearch].equals(objArr[i12])) {
                    iBinarySearch = i12;
                }
            }
        }
        if ((iBinarySearch & 1) == 0) {
            LocalDateTime[] localDateTimeArr = this.f40806d;
            LocalDateTime localDateTime2 = localDateTimeArr[iBinarySearch];
            LocalDateTime localDateTime3 = localDateTimeArr[iBinarySearch + 1];
            ZoneOffset[] zoneOffsetArr = this.f40807e;
            int i13 = iBinarySearch / 2;
            ZoneOffset zoneOffset = zoneOffsetArr[i13];
            ZoneOffset zoneOffset2 = zoneOffsetArr[i13 + 1];
            if (zoneOffset2.f40516b > zoneOffset.f40516b) {
                return new b(localDateTime2, zoneOffset, zoneOffset2);
            }
            return new b(localDateTime3, zoneOffset, zoneOffset2);
        }
        return this.f40807e[(iBinarySearch / 2) + 1];
    }

    public final b[] b(int i11) {
        LocalDate localDateD;
        b[] bVarArr = f40802l;
        Integer numValueOf = Integer.valueOf(i11);
        b[] bVarArr2 = (b[]) ((ConcurrentHashMap) this.f40810h).get(numValueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j11 = 1;
        int i12 = 0;
        int i13 = 1;
        if (this.f40809g != null) {
            if (i11 < 1800) {
                return bVarArr;
            }
            LocalDateTime localDateTime = LocalDateTime.f40500c;
            LocalDate localDateG0 = LocalDate.g0(i11 - 1, 12, 31);
            j$.time.temporal.a.HOUR_OF_DAY.c0(0);
            long jX = new LocalDateTime(localDateG0, j.f40700h[0]).x(this.f40804b[0]);
            long j12 = 1000;
            int offset = this.f40809g.getOffset(jX * 1000);
            long j13 = 31968000 + jX;
            while (jX < j13) {
                long j14 = jX + 7776000;
                long j15 = j12;
                if (offset != this.f40809g.getOffset(j14 * j15)) {
                    while (j14 - jX > j11) {
                        long jFloorDiv = Math.floorDiv(j14 + jX, 2L);
                        if (this.f40809g.getOffset(jFloorDiv * j15) == offset) {
                            jX = jFloorDiv;
                        } else {
                            j14 = jFloorDiv;
                        }
                        j11 = 1;
                    }
                    if (this.f40809g.getOffset(jX * j15) == offset) {
                        jX = j14;
                    }
                    ZoneOffset zoneOffsetI = i(offset);
                    int offset2 = this.f40809g.getOffset(jX * j15);
                    ZoneOffset zoneOffsetI2 = i(offset2);
                    if (c(jX, zoneOffsetI2) == i11) {
                        bVarArr = (b[]) Arrays.copyOf(bVarArr, bVarArr.length + 1);
                        bVarArr[bVarArr.length - 1] = new b(jX, zoneOffsetI, zoneOffsetI2);
                    }
                    offset = offset2;
                } else {
                    jX = j14;
                }
                j12 = j15;
                j11 = 1;
            }
            if (1916 <= i11 && i11 < 2100) {
                ((ConcurrentHashMap) this.f40810h).putIfAbsent(numValueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f40808f;
        b[] bVarArr3 = new b[eVarArr.length];
        int i14 = 0;
        while (i14 < eVarArr.length) {
            e eVar = eVarArr[i14];
            byte b11 = eVar.f40791b;
            if (b11 < 0) {
                l lVar = eVar.f40790a;
                long j16 = i11;
                int iD = lVar.D(q.f40565c.a0(j16)) + 1 + eVar.f40791b;
                LocalDate localDate = LocalDate.f40495d;
                j$.time.temporal.a.YEAR.c0(j16);
                j$.time.temporal.a.DAY_OF_MONTH.c0(iD);
                localDateD = LocalDate.D(i11, lVar.getValue(), iD);
                j$.time.d dVar = eVar.f40792c;
                if (dVar != null) {
                    localDateD = localDateD.d(new m(dVar.getValue(), i13));
                }
            } else {
                l lVar2 = eVar.f40790a;
                LocalDate localDate2 = LocalDate.f40495d;
                j$.time.temporal.a.YEAR.c0(i11);
                j$.time.temporal.a.DAY_OF_MONTH.c0(b11);
                localDateD = LocalDate.D(i11, lVar2.getValue(), b11);
                j$.time.d dVar2 = eVar.f40792c;
                if (dVar2 != null) {
                    localDateD = localDateD.d(new m(dVar2.getValue(), i12));
                }
            }
            if (eVar.f40794e) {
                localDateD = localDateD.k0(1L);
            }
            LocalDateTime localDateTimeI = LocalDateTime.I(localDateD, eVar.f40793d);
            d dVar3 = eVar.f40795f;
            ZoneOffset zoneOffset = eVar.f40796g;
            ZoneOffset zoneOffset2 = eVar.f40797h;
            int i15 = c.f40788a[dVar3.ordinal()];
            if (i15 == 1) {
                localDateTimeI = localDateTimeI.Z(zoneOffset2.f40516b - ZoneOffset.UTC.f40516b);
            } else if (i15 == 2) {
                localDateTimeI = localDateTimeI.Z(zoneOffset2.f40516b - zoneOffset.f40516b);
            }
            bVarArr3[i14] = new b(localDateTimeI, eVar.f40797h, eVar.f40798i);
            i14++;
            i12 = 0;
        }
        if (i11 < 2100) {
            ((ConcurrentHashMap) this.f40810h).putIfAbsent(numValueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final boolean g(Instant instant) {
        ZoneOffset zoneOffsetI;
        TimeZone timeZone = this.f40809g;
        if (timeZone != null) {
            zoneOffsetI = i(timeZone.getRawOffset());
        } else if (this.f40805c.length == 0) {
            zoneOffsetI = this.f40804b[0];
        } else {
            int iBinarySearch = Arrays.binarySearch(this.f40803a, instant.getEpochSecond());
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            zoneOffsetI = this.f40804b[iBinarySearch + 1];
        }
        return !zoneOffsetI.equals(d(instant));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f40809g, fVar.f40809g) && Arrays.equals(this.f40803a, fVar.f40803a) && Arrays.equals(this.f40804b, fVar.f40804b) && Arrays.equals(this.f40805c, fVar.f40805c) && Arrays.equals(this.f40807e, fVar.f40807e) && Arrays.equals(this.f40808f, fVar.f40808f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f40809g) ^ Arrays.hashCode(this.f40803a)) ^ Arrays.hashCode(this.f40804b)) ^ Arrays.hashCode(this.f40805c)) ^ Arrays.hashCode(this.f40807e)) ^ Arrays.hashCode(this.f40808f);
    }

    public final String toString() {
        TimeZone timeZone = this.f40809g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.f40804b[r0.length - 1] + "]";
    }
}
