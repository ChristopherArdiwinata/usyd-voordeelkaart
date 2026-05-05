package j$.time.temporal;

import j$.time.DateTimeException;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f40751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f40753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f40754d;

    public static r f(long j11, long j12) {
        if (j11 > j12) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new r(j11, j11, j12, j12);
    }

    public static r g(long j11, long j12, long j13) {
        if (j11 > 1) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j12 > j13) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j13) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new r(j11, 1L, j12, j13);
    }

    public r(long j11, long j12, long j13, long j14) {
        this.f40751a = j11;
        this.f40752b = j12;
        this.f40753c = j13;
        this.f40754d = j14;
    }

    public final boolean d() {
        return this.f40751a >= -2147483648L && this.f40754d <= 2147483647L;
    }

    public final boolean e(long j11) {
        return j11 >= this.f40751a && j11 <= this.f40754d;
    }

    public final int a(long j11, o oVar) {
        if (d() && e(j11)) {
            return (int) j11;
        }
        throw new DateTimeException(c(j11, oVar));
    }

    public final void b(long j11, o oVar) {
        if (!e(j11)) {
            throw new DateTimeException(c(j11, oVar));
        }
    }

    public final String c(long j11, o oVar) {
        if (oVar != null) {
            return "Invalid value for " + oVar + " (valid values " + this + "): " + j11;
        }
        return "Invalid value (valid values " + this + "): " + j11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j11 = this.f40751a;
        long j12 = this.f40752b;
        if (j11 > j12) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j13 = this.f40753c;
        long j14 = this.f40754d;
        if (j13 > j14) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j12 > j14) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f40751a == rVar.f40751a && this.f40752b == rVar.f40752b && this.f40753c == rVar.f40753c && this.f40754d == rVar.f40754d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f40751a;
        long j12 = this.f40752b;
        long j13 = j11 + (j12 << 16) + (j12 >> 48);
        long j14 = this.f40753c;
        long j15 = j13 + (j14 << 32) + (j14 >> 32);
        long j16 = this.f40754d;
        long j17 = j15 + (j16 << 48) + (j16 >> 16);
        return (int) (j17 ^ (j17 >>> 32));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f40751a);
        if (this.f40751a != this.f40752b) {
            sb2.append('/');
            sb2.append(this.f40752b);
        }
        sb2.append(" - ");
        sb2.append(this.f40753c);
        if (this.f40753c != this.f40754d) {
            sb2.append('/');
            sb2.append(this.f40754d);
        }
        return sb2.toString();
    }
}
