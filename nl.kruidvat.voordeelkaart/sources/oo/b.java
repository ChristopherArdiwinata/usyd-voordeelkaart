package oo;

import androidx.camera.view.i;
import com.fasterxml.jackson.core.d;
import com.fasterxml.jackson.core.exc.StreamConstraintsException;
import java.io.IOException;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;
import qo.g;

/* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final b f58331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AtomicReference<C0902b> f58332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f58333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f58334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f58335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String[] f58336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected a[] f58337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f58338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f58339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f58340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f58341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f58342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected BitSet f58343m;

    /* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f58344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f58345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58346c;

        public a(String str, a aVar) {
            this.f58344a = str;
            this.f58345b = aVar;
            this.f58346c = aVar != null ? 1 + aVar.f58346c : 1;
        }

        public String a(char[] cArr, int i11, int i12) {
            if (this.f58344a.length() != i12) {
                return null;
            }
            int i13 = 0;
            while (this.f58344a.charAt(i13) == cArr[i11 + i13]) {
                i13++;
                if (i13 >= i12) {
                    return this.f58344a;
                }
            }
            return null;
        }
    }

    private b(int i11) {
        this.f58331a = null;
        this.f58333c = i11;
        this.f58335e = true;
        this.f58334d = -1;
        this.f58342l = false;
        this.f58341k = 0;
        this.f58332b = new AtomicReference<>(C0902b.a(64));
    }

    private String a(char[] cArr, int i11, int i12, int i13, int i14) throws IOException {
        if (this.f58342l) {
            i();
            this.f58342l = false;
        } else if (this.f58338h >= this.f58339i) {
            q();
            i14 = d(h(cArr, i11, i12));
        }
        String str = new String(cArr, i11, i12);
        if (d.a.INTERN_FIELD_NAMES.c(this.f58334d)) {
            str = g.f63534b.b(str);
        }
        this.f58338h++;
        String[] strArr = this.f58336f;
        if (strArr[i14] == null) {
            strArr[i14] = str;
            return str;
        }
        int i15 = i14 >> 1;
        a aVar = new a(str, this.f58337g[i15]);
        int i16 = aVar.f58346c;
        if (i16 > 150) {
            c(i15, aVar, i14);
            return str;
        }
        this.f58337g[i15] = aVar;
        this.f58341k = Math.max(i16, this.f58341k);
        return str;
    }

    private String b(char[] cArr, int i11, int i12, a aVar) {
        while (aVar != null) {
            String strA = aVar.a(cArr, i11, i12);
            if (strA != null) {
                return strA;
            }
            aVar = aVar.f58345b;
        }
        return null;
    }

    private void c(int i11, a aVar, int i12) throws IOException {
        BitSet bitSet = this.f58343m;
        if (bitSet == null) {
            BitSet bitSet2 = new BitSet();
            this.f58343m = bitSet2;
            bitSet2.set(i11);
        } else if (bitSet.get(i11)) {
            if (d.a.FAIL_ON_SYMBOL_HASH_OVERFLOW.c(this.f58334d)) {
                e(150);
            }
            this.f58335e = false;
        } else {
            this.f58343m.set(i11);
        }
        this.f58336f[i12] = aVar.f58344a;
        this.f58337g[i11] = null;
        this.f58338h -= aVar.f58346c;
        this.f58341k = -1;
    }

    private static int f(int i11) {
        return i11 - (i11 >> 2);
    }

    private void i() {
        String[] strArr = this.f58336f;
        this.f58336f = (String[]) Arrays.copyOf(strArr, strArr.length);
        a[] aVarArr = this.f58337g;
        this.f58337g = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
    }

    public static b j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return k((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    protected static b k(int i11) {
        return new b(i11);
    }

    private void p(C0902b c0902b) {
        int i11 = c0902b.f58347a;
        C0902b c0902b2 = this.f58332b.get();
        if (i11 == c0902b2.f58347a) {
            return;
        }
        if (i11 > 12000) {
            c0902b = C0902b.a(64);
        }
        i.a(this.f58332b, c0902b2, c0902b);
    }

    private void q() throws IOException {
        String[] strArr = this.f58336f;
        int length = strArr.length;
        int i11 = length + length;
        if (i11 > 65536) {
            this.f58338h = 0;
            this.f58335e = false;
            this.f58336f = new String[64];
            this.f58337g = new a[32];
            this.f58340j = 63;
            this.f58342l = false;
            return;
        }
        a[] aVarArr = this.f58337g;
        this.f58336f = new String[i11];
        this.f58337g = new a[i11 >> 1];
        this.f58340j = i11 - 1;
        this.f58339i = f(i11);
        int i12 = 0;
        int iMax = 0;
        for (String str : strArr) {
            if (str != null) {
                i12++;
                int iD = d(g(str));
                String[] strArr2 = this.f58336f;
                if (strArr2[iD] == null) {
                    strArr2[iD] = str;
                } else {
                    int i13 = iD >> 1;
                    a aVar = new a(str, this.f58337g[i13]);
                    this.f58337g[i13] = aVar;
                    iMax = Math.max(iMax, aVar.f58346c);
                }
            }
        }
        int i14 = length >> 1;
        for (int i15 = 0; i15 < i14; i15++) {
            for (a aVar2 = aVarArr[i15]; aVar2 != null; aVar2 = aVar2.f58345b) {
                i12++;
                String str2 = aVar2.f58344a;
                int iD2 = d(g(str2));
                String[] strArr3 = this.f58336f;
                if (strArr3[iD2] == null) {
                    strArr3[iD2] = str2;
                } else {
                    int i16 = iD2 >> 1;
                    a aVar3 = new a(str2, this.f58337g[i16]);
                    this.f58337g[i16] = aVar3;
                    iMax = Math.max(iMax, aVar3.f58346c);
                }
            }
        }
        this.f58341k = iMax;
        this.f58343m = null;
        if (i12 != this.f58338h) {
            throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", Integer.valueOf(this.f58338h), Integer.valueOf(i12)));
        }
    }

    public int d(int i11) {
        int i12 = i11 + (i11 >>> 15);
        int i13 = i12 ^ (i12 << 7);
        return (i13 + (i13 >>> 3)) & this.f58340j;
    }

    protected void e(int i11) throws StreamConstraintsException {
        throw new StreamConstraintsException("Longest collision chain in symbol table (of size " + this.f58338h + ") now exceeds maximum, " + i11 + " -- suspect a DoS attack based on hash collisions");
    }

    public int g(String str) {
        int length = str.length();
        int iCharAt = this.f58333c;
        for (int i11 = 0; i11 < length; i11++) {
            iCharAt = (iCharAt * 33) + str.charAt(i11);
        }
        if (iCharAt == 0) {
            return 1;
        }
        return iCharAt;
    }

    public int h(char[] cArr, int i11, int i12) {
        int i13 = this.f58333c;
        int i14 = i12 + i11;
        while (i11 < i14) {
            i13 = (i13 * 33) + cArr[i11];
            i11++;
        }
        if (i13 == 0) {
            return 1;
        }
        return i13;
    }

    public String l(char[] cArr, int i11, int i12, int i13) throws IOException {
        if (i12 < 1) {
            return "";
        }
        if (!this.f58335e) {
            return new String(cArr, i11, i12);
        }
        int iD = d(i13);
        String str = this.f58336f[iD];
        if (str != null) {
            if (str.length() == i12) {
                int i14 = 0;
                while (str.charAt(i14) == cArr[i11 + i14]) {
                    i14++;
                    if (i14 == i12) {
                        return str;
                    }
                }
            }
            a aVar = this.f58337g[iD >> 1];
            if (aVar != null) {
                String strA = aVar.a(cArr, i11, i12);
                if (strA != null) {
                    return strA;
                }
                String strB = b(cArr, i11, i12, aVar.f58345b);
                if (strB != null) {
                    return strB;
                }
            }
        }
        return a(cArr, i11, i12, i13, iD);
    }

    public int m() {
        return this.f58333c;
    }

    public b n(int i11) {
        return new b(this, i11, this.f58333c, this.f58332b.get());
    }

    public boolean o() {
        return !this.f58342l;
    }

    public void r() {
        b bVar;
        if (o() && (bVar = this.f58331a) != null && this.f58335e) {
            bVar.p(new C0902b(this));
            this.f58342l = true;
        }
    }

    /* JADX INFO: renamed from: oo.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
    private static final class C0902b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f58347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f58348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String[] f58349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final a[] f58350d;

        public C0902b(int i11, int i12, String[] strArr, a[] aVarArr) {
            this.f58347a = i11;
            this.f58348b = i12;
            this.f58349c = strArr;
            this.f58350d = aVarArr;
        }

        public static C0902b a(int i11) {
            return new C0902b(0, 0, new String[i11], new a[i11 >> 1]);
        }

        public C0902b(b bVar) {
            this.f58347a = bVar.f58338h;
            this.f58348b = bVar.f58341k;
            this.f58349c = bVar.f58336f;
            this.f58350d = bVar.f58337g;
        }
    }

    private b(b bVar, int i11, int i12, C0902b c0902b) {
        this.f58331a = bVar;
        this.f58333c = i12;
        this.f58332b = null;
        this.f58334d = i11;
        this.f58335e = d.a.CANONICALIZE_FIELD_NAMES.c(i11);
        String[] strArr = c0902b.f58349c;
        this.f58336f = strArr;
        this.f58337g = c0902b.f58350d;
        this.f58338h = c0902b.f58347a;
        this.f58341k = c0902b.f58348b;
        int length = strArr.length;
        this.f58339i = f(length);
        this.f58340j = length - 1;
        this.f58342l = true;
    }
}
