package p10;

import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonEncodingException;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import jf0.d0;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f59265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f59266b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f59267c = new String[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f59268d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f59269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f59270f;

    /* JADX INFO: compiled from: JsonReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f59271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d0 f59272b;

        private a(String[] strArr, d0 d0Var) {
            this.f59271a = strArr;
            this.f59272b = d0Var;
        }

        public static a a(String... strArr) {
            try {
                jf0.h[] hVarArr = new jf0.h[strArr.length];
                jf0.e eVar = new jf0.e();
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    l.C0(eVar, strArr[i11]);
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

    i() {
    }

    public static i b0(jf0.g gVar) {
        return new k(gVar);
    }

    public abstract double A() throws IOException;

    public abstract int E() throws IOException;

    public abstract long I() throws IOException;

    public abstract <T> T S() throws IOException;

    public abstract String a0() throws IOException;

    public abstract b d0() throws IOException;

    public abstract void e() throws IOException;

    public abstract void f() throws IOException;

    public abstract void g() throws IOException;

    public final String getPath() {
        return j.a(this.f59265a, this.f59266b, this.f59267c, this.f59268d);
    }

    public abstract void h0() throws IOException;

    final void i0(int i11) {
        int i12 = this.f59265a;
        int[] iArr = this.f59266b;
        if (i12 == iArr.length) {
            if (i12 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f59266b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f59267c;
            this.f59267c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f59268d;
            this.f59268d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f59266b;
        int i13 = this.f59265a;
        this.f59265a = i13 + 1;
        iArr3[i13] = i11;
    }

    public abstract void k() throws IOException;

    public abstract int n0(a aVar) throws IOException;

    public abstract int o0(a aVar) throws IOException;

    public abstract void p0() throws IOException;

    public abstract void r0() throws IOException;

    public abstract boolean s() throws IOException;

    public final boolean u() {
        return this.f59269e;
    }

    final JsonEncodingException v0(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }

    public abstract boolean z() throws IOException;
}
