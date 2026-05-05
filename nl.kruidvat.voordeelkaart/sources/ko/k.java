package ko;

import com.fasterxml.jackson.core.l;
import java.io.Serializable;

/* JADX INFO: compiled from: SerializedString.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements l, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f45025c = g.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f45026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected char[] f45027b;

    public k(String str) {
        if (str == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.f45026a = str;
    }

    @Override // com.fasterxml.jackson.core.l
    public int a(char[] cArr, int i11) {
        char[] cArrF = this.f45027b;
        if (cArrF == null) {
            cArrF = f45025c.f(this.f45026a);
            this.f45027b = cArrF;
        }
        int length = cArrF.length;
        if (i11 + length > cArr.length) {
            return -1;
        }
        System.arraycopy(cArrF, 0, cArr, i11, length);
        return length;
    }

    @Override // com.fasterxml.jackson.core.l
    public final char[] b() {
        char[] cArr = this.f45027b;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrF = f45025c.f(this.f45026a);
        this.f45027b = cArrF;
        return cArrF;
    }

    @Override // com.fasterxml.jackson.core.l
    public int c(char[] cArr, int i11) {
        String str = this.f45026a;
        int length = str.length();
        if (i11 + length > cArr.length) {
            return -1;
        }
        str.getChars(0, length, cArr, i11);
        return length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this.f45026a.equals(((k) obj).f45026a);
    }

    @Override // com.fasterxml.jackson.core.l
    public final String getValue() {
        return this.f45026a;
    }

    public final int hashCode() {
        return this.f45026a.hashCode();
    }

    public final String toString() {
        return this.f45026a;
    }
}
