package j20;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PDFStreamParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class g extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Object> f40978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f40979f;

    public g(d20.a aVar) throws IOException {
        super(new d(aVar.c()));
        this.f40978e = new ArrayList(100);
        this.f40979f = new byte[10];
    }

    private boolean L() throws IOException {
        return N(this.f40945b.peek());
    }

    private boolean M(j jVar) throws IOException {
        int i11 = jVar.read(this.f40979f, 0, 10);
        boolean z11 = true;
        if (i11 > 0) {
            int i12 = -1;
            int i13 = -1;
            for (int i14 = 0; i14 < i11; i14++) {
                byte b11 = this.f40979f[i14];
                if ((b11 != 0 && b11 < 9) || (b11 > 10 && b11 < 32 && b11 != 13)) {
                    z11 = false;
                    break;
                }
                if (i12 == -1 && b11 != 0 && b11 != 9 && b11 != 32 && b11 != 10 && b11 != 13) {
                    i12 = i14;
                } else if (i12 != -1 && i13 == -1 && (b11 == 0 || b11 == 9 || b11 == 32 || b11 == 10 || b11 == 13)) {
                    i13 = i14;
                }
            }
            if (i13 != -1 && i12 != -1) {
                String str = new String(this.f40979f, i12, i13 - i12);
                if (!"Q".equals(str) && !"EMC".equals(str) && !m20.a.f49005b.equals(str)) {
                    z11 = false;
                }
            }
            if (i11 == 10) {
                int i15 = (i12 == -1 || i13 != -1) ? i13 : 10;
                if (i15 != -1 && i12 != -1 && i15 - i12 > 3) {
                    z11 = false;
                }
            }
            jVar.q1(this.f40979f, 0, i11);
        }
        if (!z11) {
            Log.w("PdfBox-Android", "ignoring 'EI' assumed to be in the middle of inline image at stream offset " + jVar.getPosition());
        }
        return z11;
    }

    private boolean N(int i11) {
        return i11 == 10 || i11 == 13 || i11 == 32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x01fb, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object O() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.g.O():java.lang.Object");
    }

    protected String P() throws IOException {
        J();
        StringBuilder sb2 = new StringBuilder(4);
        int iPeek = this.f40945b.peek();
        while (iPeek != -1 && !o(iPeek) && !d(iPeek) && iPeek != 91 && iPeek != 60 && iPeek != 40 && iPeek != 47 && (iPeek < 48 || iPeek > 57)) {
            char c11 = (char) this.f40945b.read();
            int iPeek2 = this.f40945b.peek();
            sb2.append(c11);
            if (c11 == 'd' && (iPeek2 == 48 || iPeek2 == 49)) {
                sb2.append((char) this.f40945b.read());
                iPeek = this.f40945b.peek();
            } else {
                iPeek = iPeek2;
            }
        }
        return sb2.toString();
    }
}
