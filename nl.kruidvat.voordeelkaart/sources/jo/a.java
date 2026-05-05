package jo;

import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.l;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: GeneratorBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final int f42420j = (e.b.WRITE_NUMBERS_AS_STRINGS.d() | e.b.ESCAPE_NON_ASCII.d()) | e.b.STRICT_DUPLICATE_DETECTION.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected j f42421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f42422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f42423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected no.e f42424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f42425i;

    protected a(int i11, j jVar) {
        this.f42422f = i11;
        this.f42421e = jVar;
        this.f42424h = no.e.r(e.b.STRICT_DUPLICATE_DETECTION.c(i11) ? no.a.e(this) : null);
        this.f42423g = e.b.WRITE_NUMBERS_AS_STRINGS.c(i11);
    }

    protected String B2(BigDecimal bigDecimal) throws IOException {
        if (!e.b.WRITE_BIGDECIMAL_AS_PLAIN.c(this.f42422f)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale < -9999 || iScale > 9999) {
            e(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(iScale), 9999, 9999));
        }
        return bigDecimal.toPlainString();
    }

    protected void C2(byte[] bArr, int i11, int i12) throws IOException {
        if (bArr == null) {
            e("Invalid `byte[]` argument: `null`");
        }
        int length = bArr.length;
        int i13 = i11 + i12;
        if (((length - i13) | i11 | i12 | i13) < 0) {
            e(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `byte[]` of length %d", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(length)));
        }
    }

    protected void D2(char[] cArr, int i11, int i12) throws IOException {
        if (cArr == null) {
            e("Invalid `char[]` argument: `null`");
        }
        int length = cArr.length;
        int i13 = i11 + i12;
        if (((length - i13) | i11 | i12 | i13) < 0) {
            e(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `char[]` of length %d", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(length)));
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public e E(e.b bVar) {
        int iD = bVar.d();
        this.f42422f &= ~iD;
        if ((iD & f42420j) != 0) {
            if (bVar == e.b.WRITE_NUMBERS_AS_STRINGS) {
                this.f42423g = false;
                return this;
            }
            if (bVar == e.b.ESCAPE_NON_ASCII) {
                o0(0);
                return this;
            }
            if (bVar == e.b.STRICT_DUPLICATE_DETECTION) {
                this.f42424h = this.f42424h.w(null);
            }
        }
        return this;
    }

    protected void E2(int i11, int i12) {
        if ((f42420j & i12) == 0) {
            return;
        }
        this.f42423g = e.b.WRITE_NUMBERS_AS_STRINGS.c(i11);
        e.b bVar = e.b.ESCAPE_NON_ASCII;
        if (bVar.c(i12)) {
            if (bVar.c(i11)) {
                o0(127);
            } else {
                o0(0);
            }
        }
        e.b bVar2 = e.b.STRICT_DUPLICATE_DETECTION;
        if (bVar2.c(i12)) {
            if (!bVar2.c(i11)) {
                this.f42424h = this.f42424h.w(null);
            } else if (this.f42424h.s() == null) {
                this.f42424h = this.f42424h.w(no.a.e(this));
            }
        }
    }

    protected abstract void F2(String str) throws IOException;

    @Override // com.fasterxml.jackson.core.e
    public int I() {
        return this.f42422f;
    }

    @Override // com.fasterxml.jackson.core.e
    public h S() {
        return this.f42424h;
    }

    @Override // com.fasterxml.jackson.core.e
    public final boolean b0(e.b bVar) {
        return (bVar.d() & this.f42422f) != 0;
    }

    @Override // com.fasterxml.jackson.core.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42425i = true;
    }

    @Override // com.fasterxml.jackson.core.e
    public e h0(int i11, int i12) {
        int i13 = this.f42422f;
        int i14 = (i11 & i12) | ((~i12) & i13);
        int i15 = i13 ^ i14;
        if (i15 != 0) {
            this.f42422f = i14;
            E2(i14, i15);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.e
    public void i0(Object obj) {
        no.e eVar = this.f42424h;
        if (eVar != null) {
            eVar.j(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public void l2(l lVar) throws IOException {
        F2("write raw value");
        i2(lVar);
    }

    @Override // com.fasterxml.jackson.core.e
    public void m2(String str) throws IOException {
        F2("write raw value");
        j2(str);
    }

    @Override // com.fasterxml.jackson.core.e
    @Deprecated
    public e n0(int i11) {
        int i12 = this.f42422f ^ i11;
        this.f42422f = i11;
        if (i12 != 0) {
            E2(i11, i12);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.e
    public void writeObject(Object obj) throws IOException {
        if (obj == null) {
            V1();
            return;
        }
        j jVar = this.f42421e;
        if (jVar != null) {
            jVar.a(this, obj);
        } else {
            k(obj);
        }
    }
}
