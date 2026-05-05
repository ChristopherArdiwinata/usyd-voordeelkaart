package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f40783e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f40784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocalDateTime f40785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ZoneOffset f40786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ZoneOffset f40787d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f40784a, ((b) obj).f40784a);
    }

    public b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f40784a = localDateTime.x(zoneOffset);
        this.f40785b = localDateTime;
        this.f40786c = zoneOffset;
        this.f40787d = zoneOffset2;
    }

    public b(long j11, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f40784a = j11;
        this.f40785b = LocalDateTime.K(j11, 0, zoneOffset);
        this.f40786c = zoneOffset;
        this.f40787d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    public final boolean y() {
        return this.f40787d.f40516b > this.f40786c.f40516b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f40784a == bVar.f40784a && this.f40786c.equals(bVar.f40786c) && this.f40787d.equals(bVar.f40787d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f40785b.hashCode() ^ this.f40786c.f40516b) ^ Integer.rotateLeft(this.f40787d.f40516b, 16);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Transition[");
        sb2.append(y() ? "Gap" : "Overlap");
        sb2.append(" at ");
        sb2.append(this.f40785b);
        sb2.append(this.f40786c);
        sb2.append(" to ");
        sb2.append(this.f40787d);
        sb2.append(']');
        return sb2.toString();
    }
}
