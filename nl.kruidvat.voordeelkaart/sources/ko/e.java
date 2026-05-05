package ko;

import java.io.File;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

/* JADX INFO: compiled from: ContentReference.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final e f44995e = new e(false, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final transient Object f44996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f44997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f44998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f44999d;

    protected e(boolean z11, Object obj) {
        this(z11, obj, -1, -1);
    }

    public static e i(boolean z11, Object obj) {
        return new e(z11, obj);
    }

    public static e o(Object obj) {
        return p(false, obj);
    }

    public static e p(boolean z11, Object obj) {
        return obj instanceof e ? (e) obj : new e(z11, obj);
    }

    public static e q() {
        return f44995e;
    }

    protected int a(StringBuilder sb2, String str) {
        sb2.append('\"');
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (!Character.isISOControl(cCharAt) || !b(sb2, cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        sb2.append('\"');
        return str.length();
    }

    protected boolean b(StringBuilder sb2, int i11) {
        if (i11 == 13 || i11 == 10) {
            return false;
        }
        sb2.append('\\');
        sb2.append('u');
        sb2.append(c.i((i11 >> 12) & 15));
        sb2.append(c.i((i11 >> 8) & 15));
        sb2.append(c.i((i11 >> 4) & 15));
        sb2.append(c.i(i11 & 15));
        return true;
    }

    protected String c(CharSequence charSequence, int[] iArr, int i11) {
        f(iArr, charSequence.length());
        int i12 = iArr[0];
        return charSequence.subSequence(i12, Math.min(iArr[1], i11) + i12).toString();
    }

    protected String d(byte[] bArr, int[] iArr, int i11) {
        f(iArr, bArr.length);
        return new String(bArr, iArr[0], Math.min(iArr[1], i11), StandardCharsets.UTF_8);
    }

    protected String e(char[] cArr, int[] iArr, int i11) {
        f(iArr, cArr.length);
        return new String(cArr, iArr[0], Math.min(iArr[1], i11));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f44997b != eVar.f44997b || this.f44998c != eVar.f44998c) {
            return false;
        }
        Object obj2 = eVar.f44996a;
        Object obj3 = this.f44996a;
        if (obj3 == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        return ((obj3 instanceof File) || (obj3 instanceof URL) || (obj3 instanceof URI)) ? obj3.equals(obj2) : obj3 == obj2;
    }

    protected void f(int[] iArr, int i11) {
        int i12 = iArr[0];
        if (i12 < 0) {
            i12 = 0;
        } else if (i12 >= i11) {
            i12 = i11;
        }
        iArr[0] = i12;
        int i13 = iArr[1];
        int i14 = i11 - i12;
        if (i13 < 0 || i13 > i14) {
            iArr[1] = i14;
        }
    }

    public StringBuilder g(StringBuilder sb2) {
        String strD;
        Object objL = l();
        if (objL == null) {
            sb2.append("UNKNOWN");
            return sb2;
        }
        Class<?> cls = objL instanceof Class ? (Class) objL : objL.getClass();
        String name = cls.getName();
        if (name.startsWith("java.")) {
            name = cls.getSimpleName();
        } else if (objL instanceof byte[]) {
            name = "byte[]";
        } else if (objL instanceof char[]) {
            name = "char[]";
        }
        sb2.append('(');
        sb2.append(name);
        sb2.append(')');
        if (m()) {
            int iN = n();
            int[] iArr = {k(), j()};
            String str = " chars";
            if (objL instanceof CharSequence) {
                strD = c((CharSequence) objL, iArr, iN);
            } else if (objL instanceof char[]) {
                strD = e((char[]) objL, iArr, iN);
            } else if (objL instanceof byte[]) {
                strD = d((byte[]) objL, iArr, iN);
                str = " bytes";
            } else {
                strD = null;
            }
            if (strD != null) {
                a(sb2, strD);
                if (iArr[1] > iN) {
                    sb2.append("[truncated ");
                    sb2.append(iArr[1] - iN);
                    sb2.append(str);
                    sb2.append(']');
                    return sb2;
                }
            }
        } else if (objL instanceof byte[]) {
            int iJ = j();
            if (iJ < 0) {
                iJ = ((byte[]) objL).length;
            }
            sb2.append('[');
            sb2.append(iJ);
            sb2.append(" bytes]");
        }
        return sb2;
    }

    public String h() {
        return g(new StringBuilder(200)).toString();
    }

    public int hashCode() {
        return Objects.hashCode(this.f44996a);
    }

    public int j() {
        return this.f44998c;
    }

    public int k() {
        return this.f44997b;
    }

    public Object l() {
        return this.f44996a;
    }

    public boolean m() {
        return this.f44999d;
    }

    protected int n() {
        return 500;
    }

    protected e(boolean z11, Object obj, int i11, int i12) {
        this.f44999d = z11;
        this.f44996a = obj;
        this.f44997b = i11;
        this.f44998c = i12;
    }
}
