package androidx.constraintlayout.core.parser;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: CLElement.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f5310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f5311b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f5312c = Long.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected a f5313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5314e;

    public b(char[] cArr) {
        this.f5310a = cArr;
    }

    @Override // 
    @NonNull
    /* JADX INFO: renamed from: a */
    public b clone() {
        try {
            return (b) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public String b() {
        String str = new String(this.f5310a);
        if (str.length() < 1) {
            return "";
        }
        long j11 = this.f5312c;
        if (j11 != Long.MAX_VALUE) {
            long j12 = this.f5311b;
            if (j11 >= j12) {
                return str.substring((int) j12, ((int) j11) + 1);
            }
        }
        long j13 = this.f5311b;
        return str.substring((int) j13, ((int) j13) + 1);
    }

    public float c() {
        if (this instanceof s6.b) {
            return ((s6.b) this).c();
        }
        return Float.NaN;
    }

    public int d() {
        if (this instanceof s6.b) {
            return ((s6.b) this).d();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f5311b == bVar.f5311b && this.f5312c == bVar.f5312c && this.f5314e == bVar.f5314e && Arrays.equals(this.f5310a, bVar.f5310a)) {
            return Objects.equals(this.f5313d, bVar.f5313d);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f5310a) * 31;
        long j11 = this.f5311b;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f5312c;
        int i12 = (i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        a aVar = this.f5313d;
        return ((i12 + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.f5314e;
    }

    public int i() {
        return this.f5314e;
    }

    protected String j() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public boolean l() {
        char[] cArr = this.f5310a;
        return cArr != null && cArr.length >= 1;
    }

    public void m(a aVar) {
        this.f5313d = aVar;
    }

    public void n(long j11) {
        if (this.f5312c != Long.MAX_VALUE) {
            return;
        }
        this.f5312c = j11;
        if (e.f5318a) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        a aVar = this.f5313d;
        if (aVar != null) {
            aVar.p(this);
        }
    }

    public void o(long j11) {
        this.f5311b = j11;
    }

    public String toString() {
        long j11 = this.f5311b;
        long j12 = this.f5312c;
        if (j11 > j12 || j12 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.f5311b + "-" + this.f5312c + ")";
        }
        return j() + " (" + this.f5311b + " : " + this.f5312c + ") <<" + new String(this.f5310a).substring((int) this.f5311b, ((int) this.f5312c) + 1) + ">>";
    }
}
