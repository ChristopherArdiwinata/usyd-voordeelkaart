package u10;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CMapParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f74986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f74987b;

    /* JADX INFO: compiled from: CMapParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f74988a;

        private b(String str) {
            this.f74988a = str;
        }
    }

    /* JADX INFO: renamed from: u10.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CMapParser.java */
    private static final class C1121c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f74989a;

        private C1121c(String str) {
            this.f74989a = str;
        }
    }

    public c() {
        this.f74986a = new byte[512];
        this.f74987b = false;
    }

    private void a(u10.b bVar, byte[] bArr, int i11, byte[] bArr2) {
        for (int i12 = 0; i12 < i11; i12++) {
            bVar.c(bArr, e(bArr2));
            if (!g(bArr2, bArr2.length - 1, this.f74987b)) {
                return;
            }
            g(bArr, bArr.length - 1, false);
        }
    }

    private void b(u10.b bVar, byte[] bArr, List<byte[]> list) {
        Iterator<byte[]> it = list.iterator();
        while (it.hasNext()) {
            bVar.c(bArr, e(it.next()));
            g(bArr, bArr.length - 1, false);
        }
    }

    private void c(C1121c c1121c, String str, String str2) throws IOException {
        if (c1121c.f74989a.equals(str)) {
            return;
        }
        throw new IOException("Error : ~" + str2 + " contains an unexpected operator : " + c1121c.f74989a);
    }

    private int d(byte[] bArr) {
        int i11 = bArr[0] & 255;
        return bArr.length == 2 ? (i11 << 8) + (bArr[1] & 255) : i11;
    }

    private String e(byte[] bArr) {
        return new String(bArr, bArr.length == 1 ? z10.b.f91334a : z10.b.f91336c);
    }

    private boolean g(byte[] bArr, int i11, boolean z11) {
        if (i11 <= 0 || (bArr[i11] & 255) != 255) {
            bArr[i11] = (byte) (bArr[i11] + 1);
        } else {
            if (z11) {
                return false;
            }
            bArr[i11] = 0;
            g(bArr, i11 - 1, z11);
        }
        return true;
    }

    private boolean h(int i11) {
        return i11 == 37 || i11 == 47 || i11 == 60 || i11 == 62 || i11 == 91 || i11 == 93 || i11 == 123 || i11 == 125 || i11 == 40 || i11 == 41;
    }

    private boolean i(int i11) {
        return i11 == -1 || i11 == 32 || i11 == 13 || i11 == 10;
    }

    private void k(Number number, PushbackInputStream pushbackInputStream, u10.b bVar) throws IOException {
        for (int i11 = 0; i11 < number.intValue(); i11++) {
            Object objQ = q(pushbackInputStream);
            if (objQ instanceof C1121c) {
                c((C1121c) objQ, "endbfchar", "bfchar");
                return;
            }
            if (!(objQ instanceof byte[])) {
                throw new IOException("input code missing");
            }
            byte[] bArr = (byte[]) objQ;
            Object objQ2 = q(pushbackInputStream);
            if (objQ2 instanceof byte[]) {
                bVar.c(bArr, e((byte[]) objQ2));
            } else {
                if (!(objQ2 instanceof b)) {
                    throw new IOException("Error parsing CMap beginbfchar, expected{COSString or COSName} and not " + objQ2);
                }
                bVar.c(bArr, ((b) objQ2).f74988a);
            }
        }
    }

    private void l(Number number, PushbackInputStream pushbackInputStream, u10.b bVar) throws IOException {
        for (int i11 = 0; i11 < number.intValue(); i11++) {
            Object objQ = q(pushbackInputStream);
            if (objQ instanceof C1121c) {
                c((C1121c) objQ, "endbfrange", "bfrange");
                return;
            }
            if (!(objQ instanceof byte[])) {
                throw new IOException("start code missing");
            }
            byte[] bArr = (byte[]) objQ;
            Object objQ2 = q(pushbackInputStream);
            if (objQ2 instanceof C1121c) {
                c((C1121c) objQ2, "endbfrange", "bfrange");
                return;
            }
            if (!(objQ2 instanceof byte[])) {
                throw new IOException("end code missing");
            }
            byte[] bArr2 = (byte[]) objQ2;
            int iV = u10.b.v(bArr, bArr.length);
            int iV2 = u10.b.v(bArr2, bArr2.length);
            if (iV2 < iV) {
                return;
            }
            Object objQ3 = q(pushbackInputStream);
            if (objQ3 instanceof List) {
                List<byte[]> list = (List) objQ3;
                if (!list.isEmpty() && list.size() >= iV2 - iV) {
                    b(bVar, bArr, list);
                }
            } else if (objQ3 instanceof byte[]) {
                byte[] bArr3 = (byte[]) objQ3;
                if (bArr3.length > 0) {
                    if (bArr3.length == 2 && iV == 0 && iV2 == 65535 && bArr3[0] == 0 && bArr3[1] == 0) {
                        for (int i12 = 0; i12 < 256; i12++) {
                            byte b11 = (byte) i12;
                            bArr[0] = b11;
                            bArr[1] = 0;
                            bArr3[0] = b11;
                            bArr3[1] = 0;
                            a(bVar, bArr, 256, bArr3);
                        }
                    } else {
                        a(bVar, bArr, (iV2 - iV) + 1, bArr3);
                    }
                }
            }
        }
    }

    private void m(Number number, PushbackInputStream pushbackInputStream, u10.b bVar) throws IOException {
        for (int i11 = 0; i11 < number.intValue(); i11++) {
            Object objQ = q(pushbackInputStream);
            if (objQ instanceof C1121c) {
                c((C1121c) objQ, "endcidchar", "cidchar");
                return;
            } else {
                if (!(objQ instanceof byte[])) {
                    throw new IOException("start code missing");
                }
                bVar.a(((Integer) q(pushbackInputStream)).intValue(), d((byte[]) objQ));
            }
        }
    }

    private void n(int i11, PushbackInputStream pushbackInputStream, u10.b bVar) throws IOException {
        for (int i12 = 0; i12 < i11; i12++) {
            Object objQ = q(pushbackInputStream);
            if (objQ instanceof C1121c) {
                c((C1121c) objQ, "endcidrange", "cidrange");
                return;
            }
            if (!(objQ instanceof byte[])) {
                throw new IOException("start range missing");
            }
            byte[] bArr = (byte[]) objQ;
            int iD = d(bArr);
            byte[] bArr2 = (byte[]) q(pushbackInputStream);
            int iD2 = d(bArr2);
            int iIntValue = ((Integer) q(pushbackInputStream)).intValue();
            if (bArr.length > 2 || bArr2.length > 2) {
                int i13 = (iD2 + iIntValue) - iD;
                while (iIntValue <= i13) {
                    bVar.a(iIntValue, d(bArr));
                    g(bArr, bArr.length - 1, false);
                    iIntValue++;
                }
            } else if (iD2 == iD) {
                bVar.a(iIntValue, iD);
            } else {
                bVar.b((char) iD, (char) iD2, iIntValue);
            }
        }
    }

    private void o(Number number, PushbackInputStream pushbackInputStream, u10.b bVar) throws IOException {
        for (int i11 = 0; i11 < number.intValue(); i11++) {
            Object objQ = q(pushbackInputStream);
            if (objQ instanceof C1121c) {
                c((C1121c) objQ, "endcodespacerange", "codespacerange");
                return;
            } else {
                if (!(objQ instanceof byte[])) {
                    throw new IOException("start range missing");
                }
                try {
                    bVar.d(new d((byte[]) objQ, (byte[]) q(pushbackInputStream)));
                } catch (IllegalArgumentException e11) {
                    throw new IOException(e11);
                }
            }
        }
    }

    private void p(b bVar, PushbackInputStream pushbackInputStream, u10.b bVar2) throws IOException {
        if ("WMode".equals(bVar.f74988a)) {
            Object objQ = q(pushbackInputStream);
            if (objQ instanceof Integer) {
                bVar2.t(((Integer) objQ).intValue());
                return;
            }
            return;
        }
        if ("CMapName".equals(bVar.f74988a)) {
            Object objQ2 = q(pushbackInputStream);
            if (objQ2 instanceof b) {
                bVar2.n(((b) objQ2).f74988a);
                return;
            }
            return;
        }
        if ("CMapVersion".equals(bVar.f74988a)) {
            Object objQ3 = q(pushbackInputStream);
            if (objQ3 instanceof Number) {
                bVar2.s(objQ3.toString());
                return;
            } else {
                if (objQ3 instanceof String) {
                    bVar2.s((String) objQ3);
                    return;
                }
                return;
            }
        }
        if ("CMapType".equals(bVar.f74988a)) {
            Object objQ4 = q(pushbackInputStream);
            if (objQ4 instanceof Integer) {
                bVar2.r(((Integer) objQ4).intValue());
                return;
            }
            return;
        }
        if ("Registry".equals(bVar.f74988a)) {
            Object objQ5 = q(pushbackInputStream);
            if (objQ5 instanceof String) {
                bVar2.p((String) objQ5);
                return;
            }
            return;
        }
        if ("Ordering".equals(bVar.f74988a)) {
            Object objQ6 = q(pushbackInputStream);
            if (objQ6 instanceof String) {
                bVar2.o((String) objQ6);
                return;
            }
            return;
        }
        if ("Supplement".equals(bVar.f74988a)) {
            Object objQ7 = q(pushbackInputStream);
            if (objQ7 instanceof Integer) {
                bVar2.q(((Integer) objQ7).intValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad A[Catch: NumberFormatException -> 0x00b2, TryCatch #0 {NumberFormatException -> 0x00b2, blocks: (B:49:0x00a7, B:51:0x00ad, B:55:0x00b4), top: B:137:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4 A[Catch: NumberFormatException -> 0x00b2, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x00b2, blocks: (B:49:0x00a7, B:51:0x00ad, B:55:0x00b4), top: B:137:0x00a7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object q(java.io.PushbackInputStream r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u10.c.q(java.io.PushbackInputStream):java.lang.Object");
    }

    private void s(b bVar, u10.b bVar2) throws IOException {
        bVar2.x(j(f(bVar.f74988a)));
    }

    private void t(InputStream inputStream, StringBuilder sb2) throws IOException {
        int i11 = inputStream.read();
        while (i11 != -1 && i11 != 13 && i11 != 10) {
            sb2.append((char) i11);
            i11 = inputStream.read();
        }
    }

    protected InputStream f(String str) throws IOException {
        if (c20.b.c()) {
            return new BufferedInputStream(c20.b.a("com/tom_roush/fontbox/resources/cmap/" + str));
        }
        InputStream resourceAsStream = getClass().getResourceAsStream("/com/tom_roush/fontbox/resources/cmap/" + str);
        if (resourceAsStream != null) {
            return new BufferedInputStream(resourceAsStream);
        }
        throw new IOException("Error: Could not find referenced cmap stream " + str);
    }

    public u10.b j(InputStream inputStream) throws IOException {
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream);
        u10.b bVar = new u10.b();
        Object obj = null;
        while (true) {
            Object objQ = q(pushbackInputStream);
            if (objQ == null) {
                break;
            }
            if (objQ instanceof C1121c) {
                C1121c c1121c = (C1121c) objQ;
                if (c1121c.f74989a.equals("endcmap")) {
                    break;
                }
                if (obj != null) {
                    if (c1121c.f74989a.equals("usecmap") && (obj instanceof b)) {
                        s((b) obj, bVar);
                    } else if (obj instanceof Number) {
                        if (c1121c.f74989a.equals("begincodespacerange")) {
                            o((Number) obj, pushbackInputStream, bVar);
                        } else if (c1121c.f74989a.equals("beginbfchar")) {
                            k((Number) obj, pushbackInputStream, bVar);
                        } else if (c1121c.f74989a.equals("beginbfrange")) {
                            l((Number) obj, pushbackInputStream, bVar);
                        } else if (c1121c.f74989a.equals("begincidchar")) {
                            m((Number) obj, pushbackInputStream, bVar);
                        } else if (c1121c.f74989a.equals("begincidrange") && (obj instanceof Integer)) {
                            n(((Integer) obj).intValue(), pushbackInputStream, bVar);
                        }
                    }
                }
            } else if (objQ instanceof b) {
                p((b) objQ, pushbackInputStream, bVar);
            }
            obj = objQ;
        }
        return bVar;
    }

    public u10.b r(String str) throws Throwable {
        InputStream inputStreamF;
        try {
            inputStreamF = f(str);
            try {
                this.f74987b = false;
                u10.b bVarJ = j(inputStreamF);
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return bVarJ;
            } catch (Throwable th2) {
                th = th2;
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamF = null;
        }
    }

    public c(boolean z11) {
        this.f74986a = new byte[512];
        this.f74987b = z11;
    }
}
