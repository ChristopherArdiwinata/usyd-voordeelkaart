package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends c {
    private static final long serialVersionUID = -5207853542612002020L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient m f40560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient int f40561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f40562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f40563d;

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDateTime N(j$.time.j jVar) {
        return new e(this, jVar);
    }

    public o(m mVar, int i11, int i12, int i13) {
        mVar.f0(i11, i12, i13);
        this.f40560a = mVar;
        this.f40561b = i11;
        this.f40562c = i12;
        this.f40563d = i13;
    }

    public o(m mVar, long j11) {
        int i11 = (int) j11;
        mVar.c0();
        if (i11 < mVar.f40552e || i11 >= mVar.f40553f) {
            throw new DateTimeException("Hijrah date out of range");
        }
        int iBinarySearch = Arrays.binarySearch(mVar.f40551d, i11);
        iBinarySearch = iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
        int[] iArr = {mVar.e0(iBinarySearch), ((mVar.f40554g + iBinarySearch) % 12) + 1, (i11 - mVar.f40551d[iBinarySearch]) + 1};
        this.f40560a = mVar;
        this.f40561b = iArr[0];
        this.f40562c = iArr[1];
        this.f40563d = iArr[2];
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j g() {
        return this.f40560a;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final k Q() {
        return p.AH;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final int X() {
        return this.f40560a.i0(this.f40561b, 12);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.D(this);
        }
        if (!i(oVar)) {
            throw new j$.time.temporal.q(j$.time.c.a("Unsupported field: ", oVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        int i11 = n.f40559a[aVar.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? this.f40560a.B(aVar) : j$.time.temporal.r.f(1L, 5L) : j$.time.temporal.r.f(1L, X()) : j$.time.temporal.r.f(1L, this.f40560a.g0(this.f40561b, this.f40562c));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        switch (n.f40559a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return this.f40563d;
            case 2:
                return Z();
            case 3:
                return ((this.f40563d - 1) / 7) + 1;
            case 4:
                return ((int) Math.floorMod(M() + 3, 7)) + 1;
            case 5:
                return ((this.f40563d - 1) % 7) + 1;
            case 6:
                return ((Z() - 1) % 7) + 1;
            case 7:
                return M();
            case 8:
                return ((Z() - 1) / 7) + 1;
            case 9:
                return this.f40562c;
            case 10:
                return ((((long) this.f40561b) * 12) + ((long) this.f40562c)) - 1;
            case 11:
                return this.f40561b;
            case 12:
                return this.f40561b;
            case 13:
                return this.f40561b <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.q(j$.time.c.a("Unsupported field: ", oVar));
        }
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final o a(long j11, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (o) super.a(j11, oVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        this.f40560a.B(aVar).b(j11, aVar);
        int i11 = (int) j11;
        switch (n.f40559a[aVar.ordinal()]) {
            case 1:
                return e0(this.f40561b, this.f40562c, i11);
            case 2:
                return I(Math.min(i11, X()) - Z());
            case 3:
                return I((j11 - j(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return I(j11 - ((long) (((int) Math.floorMod(M() + 3, 7)) + 1)));
            case 5:
                return I(j11 - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return I(j11 - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new o(this.f40560a, j11);
            case 8:
                return I((j11 - j(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return e0(this.f40561b, i11, this.f40563d);
            case 10:
                return K(j11 - (((((long) this.f40561b) * 12) + ((long) this.f40562c)) - 1));
            case 11:
                if (this.f40561b < 1) {
                    i11 = 1 - i11;
                }
                return e0(i11, this.f40562c, this.f40563d);
            case 12:
                return e0(i11, this.f40562c, this.f40563d);
            case 13:
                return e0(1 - this.f40561b, this.f40562c, this.f40563d);
            default:
                throw new j$.time.temporal.q(j$.time.c.a("Unsupported field: ", oVar));
        }
    }

    public final o e0(int i11, int i12, int i13) {
        int iG0 = this.f40560a.g0(i11, i12);
        if (i13 > iG0) {
            i13 = iG0;
        }
        return new o(this.f40560a, i11, i12, i13);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: d */
    public final Temporal m(LocalDate localDate) {
        return (o) super.m(localDate);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate m(j$.time.temporal.l lVar) {
        return (o) super.m(lVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate U(j$.time.temporal.n nVar) {
        return (o) super.U(nVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long M() {
        return this.f40560a.f0(this.f40561b, this.f40562c, this.f40563d);
    }

    public final int Z() {
        return this.f40560a.i0(this.f40561b, this.f40562c - 1) + this.f40563d;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final boolean A() {
        return this.f40560a.a0(this.f40561b);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate S(long j11) {
        return j11 == 0 ? this : e0(Math.addExact(this.f40561b, (int) j11), this.f40562c, this.f40563d);
    }

    @Override // j$.time.chrono.c
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final o K(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = (((long) this.f40561b) * 12) + ((long) (this.f40562c - 1)) + j11;
        m mVar = this.f40560a;
        long jFloorDiv = Math.floorDiv(j12, 12L);
        if (jFloorDiv >= mVar.e0(0) && jFloorDiv <= mVar.e0(mVar.f40551d.length - 1) - 1) {
            return e0((int) jFloorDiv, ((int) Math.floorMod(j12, 12L)) + 1, this.f40563d);
        }
        throw new DateTimeException("Invalid Hijrah year: " + jFloorDiv);
    }

    @Override // j$.time.chrono.c
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final o I(long j11) {
        return new o(this.f40560a, M() + j11);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j11, TemporalUnit temporalUnit) {
        return (o) super.b(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j11, TemporalUnit temporalUnit) {
        return (o) super.b(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate c(long j11, TemporalUnit temporalUnit) {
        return (o) super.c(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal c(long j11, TemporalUnit temporalUnit) {
        return (o) super.c(j11, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f40561b == oVar.f40561b && this.f40562c == oVar.f40562c && this.f40563d == oVar.f40563d && this.f40560a.equals(oVar.f40560a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        int i11 = this.f40561b;
        int i12 = this.f40562c;
        int i13 = this.f40563d;
        this.f40560a.getClass();
        return (((i11 << 11) + (i12 << 6)) + i13) ^ ((i11 & (-2048)) ^ 2100100019);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 6, this);
    }
}
