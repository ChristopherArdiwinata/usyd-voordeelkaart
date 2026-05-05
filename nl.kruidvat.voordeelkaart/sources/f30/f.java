package f30;

import com.adjust.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jf0.n0;
import jf0.z;

/* JADX INFO: compiled from: Hpack.java */
/* JADX INFO: loaded from: classes5.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jf0.h f27137a = jf0.h.d(":");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d[] f27138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<jf0.h, Integer> f27139c;

    /* JADX INFO: compiled from: Hpack.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f27140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final jf0.g f27141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f27142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f27143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        d[] f27144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f27145f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f27146g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f27147h;

        a(int i11, n0 n0Var) {
            this(i11, i11, n0Var);
        }

        private void a() {
            int i11 = this.f27143d;
            int i12 = this.f27147h;
            if (i11 < i12) {
                if (i11 == 0) {
                    b();
                } else {
                    d(i12 - i11);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f27144e, (Object) null);
            this.f27145f = this.f27144e.length - 1;
            this.f27146g = 0;
            this.f27147h = 0;
        }

        private int c(int i11) {
            return this.f27145f + 1 + i11;
        }

        private int d(int i11) {
            int i12;
            int i13 = 0;
            if (i11 > 0) {
                int length = this.f27144e.length;
                while (true) {
                    length--;
                    i12 = this.f27145f;
                    if (length < i12 || i11 <= 0) {
                        break;
                    }
                    int i14 = this.f27144e[length].f27136c;
                    i11 -= i14;
                    this.f27147h -= i14;
                    this.f27146g--;
                    i13++;
                }
                d[] dVarArr = this.f27144e;
                System.arraycopy(dVarArr, i12 + 1, dVarArr, i12 + 1 + i13, this.f27146g);
                this.f27145f += i13;
            }
            return i13;
        }

        private jf0.h f(int i11) throws IOException {
            if (i(i11)) {
                return f.f27138b[i11].f27134a;
            }
            int iC = c(i11 - f.f27138b.length);
            if (iC >= 0) {
                d[] dVarArr = this.f27144e;
                if (iC < dVarArr.length) {
                    return dVarArr[iC].f27134a;
                }
            }
            throw new IOException("Header index too large " + (i11 + 1));
        }

        private void h(int i11, d dVar) {
            this.f27140a.add(dVar);
            int i12 = dVar.f27136c;
            if (i11 != -1) {
                i12 -= this.f27144e[c(i11)].f27136c;
            }
            int i13 = this.f27143d;
            if (i12 > i13) {
                b();
                return;
            }
            int iD = d((this.f27147h + i12) - i13);
            if (i11 == -1) {
                int i14 = this.f27146g + 1;
                d[] dVarArr = this.f27144e;
                if (i14 > dVarArr.length) {
                    d[] dVarArr2 = new d[dVarArr.length * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, dVarArr.length, dVarArr.length);
                    this.f27145f = this.f27144e.length - 1;
                    this.f27144e = dVarArr2;
                }
                int i15 = this.f27145f;
                this.f27145f = i15 - 1;
                this.f27144e[i15] = dVar;
                this.f27146g++;
            } else {
                this.f27144e[i11 + c(i11) + iD] = dVar;
            }
            this.f27147h += i12;
        }

        private boolean i(int i11) {
            return i11 >= 0 && i11 <= f.f27138b.length - 1;
        }

        private int j() throws IOException {
            return this.f27141b.readByte() & 255;
        }

        private void m(int i11) throws IOException {
            if (i(i11)) {
                this.f27140a.add(f.f27138b[i11]);
                return;
            }
            int iC = c(i11 - f.f27138b.length);
            if (iC >= 0) {
                d[] dVarArr = this.f27144e;
                if (iC <= dVarArr.length - 1) {
                    this.f27140a.add(dVarArr[iC]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i11 + 1));
        }

        private void o(int i11) throws IOException {
            h(-1, new d(f(i11), k()));
        }

        private void p() throws IOException {
            h(-1, new d(f.e(k()), k()));
        }

        private void q(int i11) throws IOException {
            this.f27140a.add(new d(f(i11), k()));
        }

        private void r() throws IOException {
            this.f27140a.add(new d(f.e(k()), k()));
        }

        public List<d> e() {
            ArrayList arrayList = new ArrayList(this.f27140a);
            this.f27140a.clear();
            return arrayList;
        }

        void g(int i11) {
            this.f27142c = i11;
            this.f27143d = i11;
            a();
        }

        jf0.h k() throws IOException {
            int iJ = j();
            boolean z11 = (iJ & 128) == 128;
            int iN = n(iJ, 127);
            return z11 ? jf0.h.x(h.f().c(this.f27141b.w0(iN))) : this.f27141b.Q0(iN);
        }

        void l() throws IOException {
            while (!this.f27141b.a1()) {
                byte b11 = this.f27141b.readByte();
                int i11 = b11 & 255;
                if (i11 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b11 & 128) == 128) {
                    m(n(i11, 127) - 1);
                } else if (i11 == 64) {
                    p();
                } else if ((b11 & 64) == 64) {
                    o(n(i11, 63) - 1);
                } else if ((b11 & 32) == 32) {
                    int iN = n(i11, 31);
                    this.f27143d = iN;
                    if (iN < 0 || iN > this.f27142c) {
                        throw new IOException("Invalid dynamic table size update " + this.f27143d);
                    }
                    a();
                } else if (i11 == 16 || i11 == 0) {
                    r();
                } else {
                    q(n(i11, 15) - 1);
                }
            }
        }

        int n(int i11, int i12) throws IOException {
            int i13 = i11 & i12;
            if (i13 < i12) {
                return i13;
            }
            int i14 = 0;
            while (true) {
                int iJ = j();
                if ((iJ & 128) == 0) {
                    return i12 + (iJ << i14);
                }
                i12 += (iJ & 127) << i14;
                i14 += 7;
            }
        }

        a(int i11, int i12, n0 n0Var) {
            this.f27140a = new ArrayList();
            this.f27144e = new d[8];
            this.f27145f = r0.length - 1;
            this.f27146g = 0;
            this.f27147h = 0;
            this.f27142c = i11;
            this.f27143d = i12;
            this.f27141b = z.c(n0Var);
        }
    }

    /* JADX INFO: compiled from: Hpack.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final jf0.e f27148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f27149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f27150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f27151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f27152e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f27153f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        d[] f27154g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f27155h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f27156i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f27157j;

        b(jf0.e eVar) {
            this(4096, false, eVar);
        }

        private void a() {
            Arrays.fill(this.f27154g, (Object) null);
            this.f27156i = this.f27154g.length - 1;
            this.f27155h = 0;
            this.f27157j = 0;
        }

        private int b(int i11) {
            int i12;
            int i13 = 0;
            if (i11 > 0) {
                int length = this.f27154g.length;
                while (true) {
                    length--;
                    i12 = this.f27156i;
                    if (length < i12 || i11 <= 0) {
                        break;
                    }
                    int i14 = this.f27154g[length].f27136c;
                    i11 -= i14;
                    this.f27157j -= i14;
                    this.f27155h--;
                    i13++;
                }
                d[] dVarArr = this.f27154g;
                System.arraycopy(dVarArr, i12 + 1, dVarArr, i12 + 1 + i13, this.f27155h);
                this.f27156i += i13;
            }
            return i13;
        }

        private void c(d dVar) {
            int i11 = dVar.f27136c;
            int i12 = this.f27153f;
            if (i11 > i12) {
                a();
                return;
            }
            b((this.f27157j + i11) - i12);
            int i13 = this.f27155h + 1;
            d[] dVarArr = this.f27154g;
            if (i13 > dVarArr.length) {
                d[] dVarArr2 = new d[dVarArr.length * 2];
                System.arraycopy(dVarArr, 0, dVarArr2, dVarArr.length, dVarArr.length);
                this.f27156i = this.f27154g.length - 1;
                this.f27154g = dVarArr2;
            }
            int i14 = this.f27156i;
            this.f27156i = i14 - 1;
            this.f27154g[i14] = dVar;
            this.f27155h++;
            this.f27157j += i11;
        }

        void d(jf0.h hVar) throws IOException {
            if (!this.f27149b || h.f().e(hVar.L()) >= hVar.F()) {
                f(hVar.F(), 127, 0);
                this.f27148a.q0(hVar);
                return;
            }
            jf0.e eVar = new jf0.e();
            h.f().d(hVar.L(), eVar.L1());
            jf0.h hVarV0 = eVar.v0();
            f(hVarV0.F(), 127, 128);
            this.f27148a.q0(hVarV0);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void e(java.util.List<f30.d> r14) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 245
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: f30.f.b.e(java.util.List):void");
        }

        void f(int i11, int i12, int i13) throws IOException {
            if (i11 < i12) {
                this.f27148a.writeByte(i11 | i13);
                return;
            }
            this.f27148a.writeByte(i13 | i12);
            int i14 = i11 - i12;
            while (i14 >= 128) {
                this.f27148a.writeByte(128 | (i14 & 127));
                i14 >>>= 7;
            }
            this.f27148a.writeByte(i14);
        }

        b(int i11, boolean z11, jf0.e eVar) {
            this.f27151d = Integer.MAX_VALUE;
            this.f27154g = new d[8];
            this.f27156i = r0.length - 1;
            this.f27150c = i11;
            this.f27153f = i11;
            this.f27149b = z11;
            this.f27148a = eVar;
        }
    }

    static {
        d dVar = new d(d.f27131h, "");
        jf0.h hVar = d.f27128e;
        d dVar2 = new d(hVar, "GET");
        d dVar3 = new d(hVar, "POST");
        jf0.h hVar2 = d.f27129f;
        d dVar4 = new d(hVar2, "/");
        d dVar5 = new d(hVar2, "/index.html");
        jf0.h hVar3 = d.f27130g;
        d dVar6 = new d(hVar3, "http");
        d dVar7 = new d(hVar3, Constants.SCHEME);
        jf0.h hVar4 = d.f27127d;
        f27138b = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, new d(hVar4, "200"), new d(hVar4, "204"), new d(hVar4, "206"), new d(hVar4, "304"), new d(hVar4, "400"), new d(hVar4, "404"), new d(hVar4, "500"), new d("accept-charset", ""), new d("accept-encoding", "gzip, deflate"), new d("accept-language", ""), new d("accept-ranges", ""), new d("accept", ""), new d("access-control-allow-origin", ""), new d("age", ""), new d("allow", ""), new d("authorization", ""), new d("cache-control", ""), new d("content-disposition", ""), new d("content-encoding", ""), new d("content-language", ""), new d("content-length", ""), new d("content-location", ""), new d("content-range", ""), new d("content-type", ""), new d("cookie", ""), new d("date", ""), new d("etag", ""), new d("expect", ""), new d("expires", ""), new d("from", ""), new d("host", ""), new d("if-match", ""), new d("if-modified-since", ""), new d("if-none-match", ""), new d("if-range", ""), new d("if-unmodified-since", ""), new d("last-modified", ""), new d("link", ""), new d("location", ""), new d("max-forwards", ""), new d("proxy-authenticate", ""), new d("proxy-authorization", ""), new d("range", ""), new d("referer", ""), new d("refresh", ""), new d("retry-after", ""), new d("server", ""), new d("set-cookie", ""), new d("strict-transport-security", ""), new d("transfer-encoding", ""), new d("user-agent", ""), new d("vary", ""), new d("via", ""), new d("www-authenticate", "")};
        f27139c = f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static jf0.h e(jf0.h hVar) throws IOException {
        int iF = hVar.F();
        for (int i11 = 0; i11 < iF; i11++) {
            byte bI = hVar.i(i11);
            if (bI >= 65 && bI <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + hVar.M());
            }
        }
        return hVar;
    }

    private static Map<jf0.h, Integer> f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f27138b.length);
        int i11 = 0;
        while (true) {
            d[] dVarArr = f27138b;
            if (i11 >= dVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(dVarArr[i11].f27134a)) {
                linkedHashMap.put(dVarArr[i11].f27134a, Integer.valueOf(i11));
            }
            i11++;
        }
    }
}
