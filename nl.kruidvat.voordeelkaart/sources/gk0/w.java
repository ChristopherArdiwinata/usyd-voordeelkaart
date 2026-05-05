package gk0;

import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import ve0.b0;
import ve0.s;
import ve0.u;
import ve0.v;
import ve0.y;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes6.dex */
final class w {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char[] f32671l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f32672m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ve0.v f32674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f32675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v.a f32676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b0.a f32677e = new b0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u.a f32678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ve0.x f32679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f32680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y.a f32681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private s.a f32682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ve0.c0 f32683k;

    /* JADX INFO: compiled from: RequestBuilder.java */
    private static class a extends ve0.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ve0.c0 f32684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ve0.x f32685b;

        a(ve0.c0 c0Var, ve0.x xVar) {
            this.f32684a = c0Var;
            this.f32685b = xVar;
        }

        @Override // ve0.c0
        public long contentLength() throws IOException {
            return this.f32684a.contentLength();
        }

        @Override // ve0.c0
        /* JADX INFO: renamed from: contentType */
        public ve0.x getContentType() {
            return this.f32685b;
        }

        @Override // ve0.c0
        public void writeTo(jf0.f fVar) throws IOException {
            this.f32684a.writeTo(fVar);
        }
    }

    w(String str, ve0.v vVar, String str2, ve0.u uVar, ve0.x xVar, boolean z11, boolean z12, boolean z13) {
        this.f32673a = str;
        this.f32674b = vVar;
        this.f32675c = str2;
        this.f32679g = xVar;
        this.f32680h = z11;
        if (uVar != null) {
            this.f32678f = uVar.d();
        } else {
            this.f32678f = new u.a();
        }
        if (z12) {
            this.f32682j = new s.a();
        } else if (z13) {
            y.a aVar = new y.a();
            this.f32681i = aVar;
            aVar.f(ve0.y.f80907k);
        }
    }

    private static String i(String str, boolean z11) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z11 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                jf0.e eVar = new jf0.e();
                eVar.l0(str, 0, iCharCount);
                j(eVar, str, iCharCount, length, z11);
                return eVar.c1();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    private static void j(jf0.e eVar, String str, int i11, int i12, boolean z11) throws EOFException {
        jf0.e eVar2 = null;
        while (i11 < i12) {
            int iCodePointAt = str.codePointAt(i11);
            if (!z11 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z11 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (eVar2 == null) {
                        eVar2 = new jf0.e();
                    }
                    eVar2.j2(iCodePointAt);
                    long size = eVar2.getSize();
                    for (long j11 = 0; j11 < size; j11++) {
                        byte bE = eVar2.E(j11);
                        eVar.writeByte(37);
                        char[] cArr = f32671l;
                        eVar.writeByte(cArr[((bE & 255) >> 4) & 15]);
                        eVar.writeByte(cArr[bE & 15]);
                    }
                    eVar2.e();
                } else {
                    eVar.j2(iCodePointAt);
                }
            }
            i11 += Character.charCount(iCodePointAt);
        }
    }

    void a(String str, String str2, boolean z11) {
        if (z11) {
            this.f32682j.b(str, str2);
        } else {
            this.f32682j.a(str, str2);
        }
    }

    void b(String str, String str2, boolean z11) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            if (z11) {
                this.f32678f.e(str, str2);
                return;
            } else {
                this.f32678f.a(str, str2);
                return;
            }
        }
        try {
            this.f32679g = ve0.x.e(str2);
        } catch (IllegalArgumentException e11) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e11);
        }
    }

    void c(ve0.u uVar) {
        this.f32678f.b(uVar);
    }

    void d(ve0.u uVar, ve0.c0 c0Var) {
        this.f32681i.c(uVar, c0Var);
    }

    void e(y.c cVar) {
        this.f32681i.d(cVar);
    }

    void f(String str, String str2, boolean z11) throws EOFException {
        if (this.f32675c == null) {
            throw new AssertionError();
        }
        String strI = i(str2, z11);
        String strReplace = this.f32675c.replace("{" + str + "}", strI);
        if (!f32672m.matcher(strReplace).matches()) {
            this.f32675c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    void g(String str, String str2, boolean z11) {
        String str3 = this.f32675c;
        if (str3 != null) {
            v.a aVarL = this.f32674b.l(str3);
            this.f32676d = aVarL;
            if (aVarL == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f32674b + ", Relative: " + this.f32675c);
            }
            this.f32675c = null;
        }
        if (z11) {
            this.f32676d.a(str, str2);
        } else {
            this.f32676d.b(str, str2);
        }
    }

    <T> void h(Class<T> cls, T t11) {
        this.f32677e.j(cls, t11);
    }

    b0.a k() {
        ve0.v vVarS;
        v.a aVar = this.f32676d;
        if (aVar != null) {
            vVarS = aVar.c();
        } else {
            vVarS = this.f32674b.s(this.f32675c);
            if (vVarS == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f32674b + ", Relative: " + this.f32675c);
            }
        }
        ve0.c0 aVar2 = this.f32683k;
        if (aVar2 == null) {
            s.a aVar3 = this.f32682j;
            if (aVar3 != null) {
                aVar2 = aVar3.c();
            } else {
                y.a aVar4 = this.f32681i;
                if (aVar4 != null) {
                    aVar2 = aVar4.e();
                } else if (this.f32680h) {
                    aVar2 = ve0.c0.create((ve0.x) null, new byte[0]);
                }
            }
        }
        ve0.x xVar = this.f32679g;
        if (xVar != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, xVar);
            } else {
                this.f32678f.a("Content-Type", xVar.getMediaType());
            }
        }
        return this.f32677e.l(vVarS).e(this.f32678f.f()).f(this.f32673a, aVar2);
    }

    void l(ve0.c0 c0Var) {
        this.f32683k = c0Var;
    }

    void m(Object obj) {
        this.f32675c = obj.toString();
    }
}
