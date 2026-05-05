package j1;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import j1.h;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ExifOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends FilterOutputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f40916g = "Exif\u0000\u0000".getBytes(g.f40885e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f40917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f40918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f40919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40922f;

    /* JADX INFO: compiled from: ExifOutputStream.java */
    static final class a {
        public static boolean a(short s11) {
            return (s11 < -64 || s11 > -49 || s11 == -60 || s11 == -56 || s11 == -52) ? false : true;
        }
    }

    public i(OutputStream outputStream, h hVar) {
        super(new BufferedOutputStream(outputStream, WXMediaMessage.THUMB_LENGTH_LIMIT));
        this.f40918b = new byte[1];
        this.f40919c = ByteBuffer.allocate(4);
        this.f40920d = 0;
        this.f40917a = hVar;
    }

    private int e(int i11, byte[] bArr, int i12, int i13) {
        int iMin = Math.min(i13, i11 - this.f40919c.position());
        this.f40919c.put(bArr, i12, iMin);
        return iMin;
    }

    private void f(b bVar) throws IOException {
        j[][] jVarArr = h.f40899i;
        int[] iArr = new int[jVarArr.length];
        int[] iArr2 = new int[jVarArr.length];
        for (j jVar : h.f40897g) {
            for (int i11 = 0; i11 < h.f40899i.length; i11++) {
                this.f40917a.d(i11).remove(jVar.f40924b);
            }
        }
        if (!this.f40917a.d(1).isEmpty()) {
            this.f40917a.d(0).put(h.f40897g[1].f40924b, g.f(0L, this.f40917a.e()));
        }
        if (!this.f40917a.d(2).isEmpty()) {
            this.f40917a.d(0).put(h.f40897g[2].f40924b, g.f(0L, this.f40917a.e()));
        }
        if (!this.f40917a.d(3).isEmpty()) {
            this.f40917a.d(1).put(h.f40897g[3].f40924b, g.f(0L, this.f40917a.e()));
        }
        for (int i12 = 0; i12 < h.f40899i.length; i12++) {
            Iterator<Map.Entry<String, g>> it = this.f40917a.d(i12).entrySet().iterator();
            int i13 = 0;
            while (it.hasNext()) {
                int iJ = it.next().getValue().j();
                if (iJ > 4) {
                    i13 += iJ;
                }
            }
            iArr2[i12] = iArr2[i12] + i13;
        }
        int size = 8;
        for (int i14 = 0; i14 < h.f40899i.length; i14++) {
            if (!this.f40917a.d(i14).isEmpty()) {
                iArr[i14] = size;
                size += (this.f40917a.d(i14).size() * 12) + 6 + iArr2[i14];
            }
        }
        int i15 = size + 8;
        if (!this.f40917a.d(1).isEmpty()) {
            this.f40917a.d(0).put(h.f40897g[1].f40924b, g.f(iArr[1], this.f40917a.e()));
        }
        if (!this.f40917a.d(2).isEmpty()) {
            this.f40917a.d(0).put(h.f40897g[2].f40924b, g.f(iArr[2], this.f40917a.e()));
        }
        if (!this.f40917a.d(3).isEmpty()) {
            this.f40917a.d(1).put(h.f40897g[3].f40924b, g.f(iArr[3], this.f40917a.e()));
        }
        bVar.u(i15);
        bVar.write(f40916g);
        bVar.k(this.f40917a.e() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        bVar.e(this.f40917a.e());
        bVar.u(42);
        bVar.s(8L);
        for (int i16 = 0; i16 < h.f40899i.length; i16++) {
            if (!this.f40917a.d(i16).isEmpty()) {
                bVar.u(this.f40917a.d(i16).size());
                int size2 = iArr[i16] + 2 + (this.f40917a.d(i16).size() * 12) + 4;
                for (Map.Entry<String, g> entry : this.f40917a.d(i16).entrySet()) {
                    int i17 = ((j) n7.g.h(h.b.f40908f.get(i16).get(entry.getKey()), "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f40923a;
                    g value = entry.getValue();
                    int iJ2 = value.j();
                    bVar.u(i17);
                    bVar.u(value.f40889a);
                    bVar.g(value.f40890b);
                    if (iJ2 > 4) {
                        bVar.s(size2);
                        size2 += iJ2;
                    } else {
                        bVar.write(value.f40892d);
                        if (iJ2 < 4) {
                            while (iJ2 < 4) {
                                bVar.f(0);
                                iJ2++;
                            }
                        }
                    }
                }
                bVar.s(0L);
                Iterator<Map.Entry<String, g>> it2 = this.f40917a.d(i16).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f40892d;
                    if (bArr.length > 4) {
                        bVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        bVar.e(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (r9 <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x010a, code lost:
    
        ((java.io.FilterOutputStream) r6).out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.i.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i11) throws IOException {
        byte[] bArr = this.f40918b;
        bArr[0] = (byte) (i11 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
