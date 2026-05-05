package x60;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: UStrings.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\u0000*\u00020\u0003H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\t*\u00020\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u0004\u0018\u00010\t*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0000*\u00020\u0003H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u000e*\u00020\u0003H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u000e*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Ll30/c0;", "", "radix", "", "a", "(II)Ljava/lang/String;", "Ll30/a0;", "b", "(Ljava/lang/String;)B", "Ll30/h0;", "k", "(Ljava/lang/String;)S", "e", "(Ljava/lang/String;)I", "Ll30/e0;", "h", "(Ljava/lang/String;)J", "c", "(Ljava/lang/String;)Ll30/a0;", "d", "(Ljava/lang/String;I)Ll30/a0;", "l", "(Ljava/lang/String;)Ll30/h0;", "m", "(Ljava/lang/String;I)Ll30/h0;", "f", "(Ljava/lang/String;)Ll30/c0;", "g", "(Ljava/lang/String;I)Ll30/c0;", "i", "(Ljava/lang/String;)Ll30/e0;", "j", "(Ljava/lang/String;I)Ll30/e0;", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 {
    public static final String a(int i11, int i12) {
        return l30.l0.d(((long) i11) & 4294967295L, b.a(i12));
    }

    public static final byte b(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        l30.a0 a0VarC = c(str);
        if (a0VarC != null) {
            return a0VarC.getData();
        }
        c0.u(str);
        throw new KotlinNothingValueException();
    }

    public static final l30.a0 c(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        return d(str, 10);
    }

    public static final l30.a0 d(String str, int i11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        l30.c0 c0VarG = g(str, i11);
        if (c0VarG == null) {
            return null;
        }
        int data = c0VarG.getData();
        if (Integer.compare(data ^ Integer.MIN_VALUE, l30.c0.b(255) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return l30.a0.a(l30.a0.b((byte) data));
    }

    public static final int e(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        l30.c0 c0VarF = f(str);
        if (c0VarF != null) {
            return c0VarF.getData();
        }
        c0.u(str);
        throw new KotlinNothingValueException();
    }

    public static final l30.c0 f(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        return g(str, 10);
    }

    public static final l30.c0 g(String str, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(str, "<this>");
        b.a(i11);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i13 = 0;
        char cCharAt = str.charAt(0);
        if (kotlin.jvm.internal.s.k(cCharAt, 48) < 0) {
            i12 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i12 = 0;
        }
        int iB = l30.c0.b(i11);
        int iA = 119304647;
        while (i12 < length) {
            int iB2 = b.b(str.charAt(i12), i11);
            if (iB2 < 0) {
                return null;
            }
            if (Integer.compare(i13 ^ Integer.MIN_VALUE, iA ^ Integer.MIN_VALUE) > 0) {
                if (iA == 119304647) {
                    iA = l0.a(-1, iB);
                    if (Integer.compare(i13 ^ Integer.MIN_VALUE, iA ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int iB3 = l30.c0.b(i13 * iB);
            int iB4 = l30.c0.b(l30.c0.b(iB2) + iB3);
            if (Integer.compare(iB4 ^ Integer.MIN_VALUE, iB3 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i12++;
            i13 = iB4;
        }
        return l30.c0.a(i13);
    }

    public static final long h(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        l30.e0 e0VarI = i(str);
        if (e0VarI != null) {
            return e0VarI.getData();
        }
        c0.u(str);
        throw new KotlinNothingValueException();
    }

    public static final l30.e0 i(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        return j(str, 10);
    }

    public static final l30.e0 j(String str, int i11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        b.a(i11);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (kotlin.jvm.internal.s.k(cCharAt, 48) < 0) {
            i12 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jB = l30.e0.b(i11);
        long j11 = 0;
        long jA = 512409557603043100L;
        while (i12 < length) {
            int iB = b.b(str.charAt(i12), i11);
            if (iB < 0) {
                return null;
            }
            if (Long.compare(j11 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                if (jA == 512409557603043100L) {
                    jA = j0.a(-1L, jB);
                    if (Long.compare(j11 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jB2 = l30.e0.b(j11 * jB);
            long jB3 = l30.e0.b(l30.e0.b(((long) l30.c0.b(iB)) & 4294967295L) + jB2);
            if (Long.compare(jB3 ^ Long.MIN_VALUE, jB2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i12++;
            j11 = jB3;
        }
        return l30.e0.a(j11);
    }

    public static final short k(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        l30.h0 h0VarL = l(str);
        if (h0VarL != null) {
            return h0VarL.getData();
        }
        c0.u(str);
        throw new KotlinNothingValueException();
    }

    public static final l30.h0 l(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        return m(str, 10);
    }

    public static final l30.h0 m(String str, int i11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        l30.c0 c0VarG = g(str, i11);
        if (c0VarG == null) {
            return null;
        }
        int data = c0VarG.getData();
        if (Integer.compare(data ^ Integer.MIN_VALUE, l30.c0.b(65535) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return l30.h0.a(l30.h0.b((short) data));
    }
}
