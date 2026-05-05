package um;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import jf0.d0;
import jf0.g;
import jf0.h;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f76337g = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f76338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f76339b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f76340c = new String[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f76341d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f76342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f76343f;

    /* JADX INFO: compiled from: JsonReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f76344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d0 f76345b;

        private a(String[] strArr, d0 d0Var) {
            this.f76344a = strArr;
            this.f76345b = d0Var;
        }

        public static a a(String... strArr) {
            try {
                h[] hVarArr = new h[strArr.length];
                jf0.e eVar = new jf0.e();
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    c.o0(eVar, strArr[i11]);
                    eVar.readByte();
                    hVarArr[i11] = eVar.v0();
                }
                return new a((String[]) strArr.clone(), d0.n(hVarArr));
            } catch (IOException e11) {
                throw new AssertionError(e11);
            }
        }
    }

    /* JADX INFO: compiled from: JsonReader.java */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f76337g[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f76337g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    c() {
    }

    public static c a0(g gVar) {
        return new e(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void o0(jf0.f r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = um.c.f76337g
            r1 = 34
            r7.writeByte(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.l0(r8, r4, r3)
        L2e:
            r7.f0(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.l0(r8, r4, r2)
        L3b:
            r7.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: um.c.o0(jf0.f, java.lang.String):void");
    }

    public abstract double A() throws IOException;

    public abstract int E() throws IOException;

    public abstract String I() throws IOException;

    public abstract String S() throws IOException;

    public abstract b b0() throws IOException;

    final void d0(int i11) {
        int i12 = this.f76338a;
        int[] iArr = this.f76339b;
        if (i12 == iArr.length) {
            if (i12 == 256) {
                throw new um.a("Nesting too deep at " + getPath());
            }
            this.f76339b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f76340c;
            this.f76340c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f76341d;
            this.f76341d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f76339b;
        int i13 = this.f76338a;
        this.f76338a = i13 + 1;
        iArr3[i13] = i11;
    }

    public abstract void f() throws IOException;

    public abstract void g() throws IOException;

    public final String getPath() {
        return d.a(this.f76338a, this.f76339b, this.f76340c, this.f76341d);
    }

    public abstract int h0(a aVar) throws IOException;

    public abstract void i0() throws IOException;

    public abstract void k() throws IOException;

    public abstract void n0() throws IOException;

    final um.b p0(String str) throws um.b {
        throw new um.b(str + " at path " + getPath());
    }

    public abstract void s() throws IOException;

    public abstract boolean u() throws IOException;

    public abstract boolean z() throws IOException;
}
