package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements k, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f40574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w[] f40575e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f40576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient LocalDate f40577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient String f40578c;

    static {
        w wVar = new w(-1, LocalDate.g0(1868, 1, 1), "Meiji");
        f40574d = wVar;
        f40575e = new w[]{wVar, new w(0, LocalDate.g0(1912, 7, 30), "Taisho"), new w(1, LocalDate.g0(1926, 12, 25), "Showa"), new w(2, LocalDate.g0(1989, 1, 8), "Heisei"), new w(3, LocalDate.g0(2019, 5, 1), "Reiwa")};
    }

    public final w r() {
        if (this == f40575e[r0.length - 1]) {
            return null;
        }
        return s(this.f40576a + 1);
    }

    public w(int i11, LocalDate localDate, String str) {
        this.f40576a = i11;
        this.f40577b = localDate;
        this.f40578c = str;
    }

    public static w s(int i11) {
        int i12 = i11 + 1;
        if (i12 >= 0) {
            w[] wVarArr = f40575e;
            if (i12 < wVarArr.length) {
                return wVarArr[i12];
            }
        }
        throw new DateTimeException("Invalid era: " + i11);
    }

    public static w q(LocalDate localDate) {
        if (localDate.isBefore(v.f40570d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 are not supported");
        }
        for (int length = f40575e.length - 1; length >= 0; length--) {
            w wVar = f40575e[length];
            if (localDate.compareTo(wVar.f40577b) >= 0) {
                return wVar;
            }
        }
        return null;
    }

    @Override // j$.time.chrono.k
    public final int getValue() {
        return this.f40576a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r l(j$.time.temporal.o oVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (oVar == aVar) {
            return t.f40568c.B(aVar);
        }
        return super.l(oVar);
    }

    public final String toString() {
        return this.f40578c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 5, this);
    }
}
