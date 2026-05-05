package j20;

import android.util.Log;
import g20.l;
import g20.m;
import g20.n;
import j20.k;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: COSParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f40949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final i20.f f40950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n20.a f40951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InputStream f40952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f40953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f40954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f40955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected long f40956l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f40957m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected boolean f40958n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f40959o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Map<m, Long> f40960p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Long f40961q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<Long> f40962r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<Long> f40963s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private n20.d f40964t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected com.tom_roush.pdfbox.pdmodel.encryption.e f40965u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40966v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected k f40967w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final byte[] f40968x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final char[] f40947y = {'x', 'r', 'e', 'f'};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final char[] f40948z = {'/', 'X', 'R', 'e', 'f'};
    private static final char[] A = {'s', 't', 'a', 'r', 't', 'x', 'r', 'e', 'f'};
    private static final byte[] B = {101, 110, 100, 115, 116, 114, 101, 97, 109};
    private static final byte[] C = {101, 110, 100, 111, 98, 106};
    protected static final char[] D = {'%', '%', 'E', 'O', 'F'};
    protected static final char[] E = {'o', 'b', 'j'};
    private static final char[] F = {'t', 'r', 'a', 'i', 'l', 'e', 'r'};
    private static final char[] G = {'/', 'O', 'b', 'j', 'S', 't', 'm'};

    public b(i20.f fVar, String str, InputStream inputStream, String str2) {
        super(new i(fVar));
        this.f40949e = new byte[2048];
        this.f40952h = null;
        this.f40953i = "";
        this.f40954j = null;
        this.f40957m = true;
        this.f40958n = false;
        this.f40959o = false;
        this.f40960p = null;
        this.f40961q = null;
        this.f40962r = null;
        this.f40963s = null;
        this.f40964t = null;
        this.f40965u = null;
        this.f40966v = 2048;
        this.f40967w = new k();
        this.f40968x = new byte[8192];
        this.f40950f = fVar;
        this.f40953i = str;
        this.f40954j = str2;
        this.f40952h = inputStream;
    }

    private boolean A0() throws IOException {
        this.f40955k = this.f40950f.getPosition();
        if (this.f40957m) {
            int iPeek = this.f40950f.peek();
            while (iPeek != 116 && a.f(iPeek)) {
                if (this.f40950f.getPosition() == this.f40955k) {
                    Log.w("PdfBox-Android", "Expected trailer object at offset " + this.f40955k + ", keep trying");
                }
                D();
                iPeek = this.f40950f.peek();
            }
        }
        if (this.f40950f.peek() != 116) {
            return false;
        }
        long position = this.f40950f.getPosition();
        String strD = D();
        if (!strD.trim().equals("trailer")) {
            if (!strD.startsWith("trailer")) {
                return false;
            }
            this.f40950f.seek(position + ((long) 7));
        }
        J();
        this.f40967w.h(q());
        J();
        return true;
    }

    private long D0(long j11, boolean z11) throws IOException {
        long jF = F();
        this.f40946c.S1(Math.max(this.f40946c.W0(), jF));
        B();
        A(E, true);
        g20.d dVarQ = q();
        n nVarP0 = p0(dVarQ);
        E0(nVarP0, j11, z11);
        nVarP0.close();
        return dVarQ.g2(g20.i.H8);
    }

    private void E0(n nVar, long j11, boolean z11) throws IOException {
        if (z11) {
            this.f40967w.e(j11, k.b.STREAM);
            this.f40967w.h(nVar);
        }
        new h(nVar, this.f40946c, this.f40967w).N();
    }

    private void G0() throws IOException {
        g20.b bVarF2;
        n20.b iVar;
        if (this.f40964t != null || (bVarF2 = this.f40946c.c1().f2(g20.i.S4)) == null || (bVarF2 instanceof g20.j)) {
            return;
        }
        if (bVarF2 instanceof l) {
            r0((l) bVarF2);
        }
        try {
            try {
                this.f40964t = new n20.d(this.f40946c.P0());
                if (this.f40952h != null) {
                    KeyStore keyStore = KeyStore.getInstance("PKCS12");
                    keyStore.load(this.f40952h, this.f40953i.toCharArray());
                    iVar = new n20.f(keyStore, this.f40954j, this.f40953i);
                } else {
                    iVar = new n20.i(this.f40953i);
                }
                com.tom_roush.pdfbox.pdmodel.encryption.e eVarK = this.f40964t.k();
                this.f40965u = eVarK;
                eVarK.s(this.f40964t, this.f40946c.D0(), iVar);
                this.f40951g = this.f40965u.m();
                InputStream inputStream = this.f40952h;
                if (inputStream != null) {
                    i20.a.b(inputStream);
                }
            } catch (IOException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new IOException("Error (" + e12.getClass().getSimpleName() + ") while creating security handler for decryption", e12);
            }
        } catch (Throwable th2) {
            InputStream inputStream2 = this.f40952h;
            if (inputStream2 != null) {
                i20.a.b(inputStream2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void H0(java.io.OutputStream r12) throws java.io.IOException {
        /*
            r11 = this;
            byte[] r0 = j20.b.B
            r1 = 0
            r2 = r1
        L4:
            i20.f r3 = r11.f40950f
            byte[] r4 = r11.f40949e
            int r5 = 2048 - r2
            int r3 = r3.read(r4, r2, r5)
            if (r3 <= 0) goto L7b
            int r3 = r3 + r2
            int r4 = r3 + (-5)
            r5 = r2
        L14:
            if (r2 >= r3) goto L5e
            int r6 = r2 + 5
            r7 = 1
            if (r5 != 0) goto L2b
            if (r6 >= r4) goto L2b
            byte[] r8 = r11.f40949e
            r8 = r8[r6]
            r9 = 116(0x74, float:1.63E-43)
            if (r8 > r9) goto L29
            r9 = 97
            if (r8 >= r9) goto L2b
        L29:
            r2 = r6
            goto L5c
        L2b:
            byte[] r6 = r11.f40949e
            r6 = r6[r2]
            r8 = r0[r5]
            if (r6 != r8) goto L3b
            int r5 = r5 + 1
            int r6 = r0.length
            if (r5 != r6) goto L5c
            int r2 = r2 + 1
            goto L5e
        L3b:
            r0 = 3
            if (r5 != r0) goto L47
            byte[] r0 = j20.b.C
            r8 = r0[r5]
            if (r6 != r8) goto L47
            int r5 = r5 + 1
            goto L5c
        L47:
            r0 = 101(0x65, float:1.42E-43)
            if (r6 != r0) goto L4d
            r0 = r7
            goto L57
        L4d:
            r0 = 110(0x6e, float:1.54E-43)
            if (r6 != r0) goto L56
            r0 = 7
            if (r5 != r0) goto L56
            r0 = 2
            goto L57
        L56:
            r0 = r1
        L57:
            byte[] r5 = j20.b.B
            r10 = r5
            r5 = r0
            r0 = r10
        L5c:
            int r2 = r2 + r7
            goto L14
        L5e:
            int r2 = r2 - r5
            int r2 = java.lang.Math.max(r1, r2)
            if (r2 <= 0) goto L6a
            byte[] r4 = r11.f40949e
            r12.write(r4, r1, r2)
        L6a:
            int r4 = r0.length
            if (r5 != r4) goto L74
            i20.f r0 = r11.f40950f
            int r3 = r3 - r2
            r0.j1(r3)
            goto L7b
        L74:
            byte[] r2 = r11.f40949e
            java.lang.System.arraycopy(r0, r1, r2, r1, r5)
            r2 = r5
            goto L4
        L7b:
            r12.flush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.b.H0(java.io.OutputStream):void");
    }

    private void I0(OutputStream outputStream, g20.k kVar) throws IOException {
        long jW0 = kVar.W0();
        while (jW0 > 0) {
            int i11 = jW0 > 8192 ? 8192 : (int) jW0;
            int i12 = this.f40950f.read(this.f40968x, 0, i11);
            if (i12 <= 0) {
                throw new IOException("read error at offset " + this.f40950f.getPosition() + ": expected " + i11 + " bytes, but read() returns " + i12);
            }
            outputStream.write(this.f40968x, 0, i12);
            jW0 -= (long) i12;
        }
    }

    private g20.d K0(l lVar) throws IOException {
        m mVar = new m(lVar);
        Long l11 = this.f40960p.get(mVar);
        if (l11 == null) {
            return null;
        }
        long position = this.f40950f.getPosition();
        g20.d dVarL0 = L0(mVar, l11.longValue());
        this.f40950f.seek(position);
        return dVarL0;
    }

    private void L(g20.i[] iVarArr, g20.d dVar, Set<Long> set) {
        if (iVarArr != null) {
            for (g20.i iVar : iVarArr) {
                g20.b bVarF2 = dVar.f2(iVar);
                if (bVarF2 instanceof l) {
                    set.add(Long.valueOf(h0((l) bVarF2)));
                }
            }
        }
    }

    private g20.d L0(m mVar, long j11) throws IOException {
        if (j11 < 0) {
            l lVarX0 = this.f40946c.X0(mVar);
            if (lVarX0.W0() == null) {
                x0((int) (-j11));
            }
            g20.b bVarW0 = lVarX0.W0();
            if (bVarW0 instanceof g20.d) {
                return (g20.d) bVarW0;
            }
            return null;
        }
        this.f40950f.seek(j11);
        F();
        B();
        A(E, true);
        if (this.f40950f.peek() != 60) {
            return null;
        }
        try {
            return q();
        } catch (IOException unused) {
            Log.d("PdfBox-Android", "Skipped object " + mVar + ", either it's corrupt or not a dictionary");
            return null;
        }
    }

    private void M(Queue<g20.b> queue, g20.b bVar, Set<Long> set) {
        if (bVar instanceof l) {
            if (set.add(Long.valueOf(h0((l) bVar)))) {
                queue.add(bVar);
            }
        } else if ((bVar instanceof g20.d) || (bVar instanceof g20.a)) {
            queue.add(bVar);
        }
    }

    private void N(Queue<g20.b> queue, Collection<g20.b> collection, Set<Long> set) {
        Iterator<g20.b> it = collection.iterator();
        while (it.hasNext()) {
            M(queue, it.next(), set);
        }
    }

    private boolean N0(g20.d dVar) throws IOException {
        l lVarX0;
        l lVarB0 = null;
        l lVarB02 = null;
        Long value = null;
        Long value2 = null;
        for (Map.Entry<m, Long> entry : this.f40960p.entrySet()) {
            g20.d dVarL0 = L0(entry.getKey(), entry.getValue().longValue());
            if (dVarL0 != null) {
                if (j0(dVarL0)) {
                    l lVarX02 = this.f40946c.X0(entry.getKey());
                    lVarB0 = b0(lVarX02, entry.getValue(), lVarB0, value);
                    if (lVarB0 == lVarX02) {
                        value = entry.getValue();
                    }
                } else if (k0(dVarL0) && (lVarB02 = b0((lVarX0 = this.f40946c.X0(entry.getKey())), entry.getValue(), lVarB02, value2)) == lVarX0) {
                    value2 = entry.getValue();
                }
            }
        }
        if (lVarB0 != null) {
            dVar.x2(g20.i.f31032n9, lVarB0);
        }
        if (lVarB02 != null) {
            dVar.x2(g20.i.f30996k6, lVarB02);
        }
        return lVarB0 != null;
    }

    private void O() throws IOException {
        if (this.f40961q == null) {
            long position = this.f40950f.getPosition();
            this.f40950f.seek(6L);
            while (!this.f40950f.x()) {
                if (n0(D)) {
                    long position2 = this.f40950f.getPosition();
                    this.f40950f.seek(5 + position2);
                    try {
                        J();
                        if (!n0(f40947y)) {
                            F();
                            B();
                        }
                    } catch (IOException unused) {
                        this.f40961q = Long.valueOf(position2);
                    }
                }
                this.f40950f.read();
            }
            this.f40950f.seek(position);
            if (this.f40961q == null) {
                this.f40961q = Long.MAX_VALUE;
            }
        }
    }

    private long O0(List<Long> list, long j11) {
        int size = list.size();
        Long lValueOf = null;
        int i11 = -1;
        for (int i12 = 0; i12 < size; i12++) {
            long jLongValue = j11 - list.get(i12).longValue();
            if (lValueOf == null || Math.abs(lValueOf.longValue()) > Math.abs(jLongValue)) {
                lValueOf = Long.valueOf(jLongValue);
                i11 = i12;
            }
        }
        if (i11 > -1) {
            return list.get(i11).longValue();
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x029e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void P() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.b.P():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0108 A[EDGE_INSN: B:54:0x0108->B:46:0x0108 BREAK  A[LOOP:0: B:5:0x002b->B:56:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Q() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.b.Q():void");
    }

    private boolean Q0(long j11) throws IOException {
        long position = this.f40950f.getPosition();
        long j12 = position + j11;
        boolean z11 = false;
        if (j12 > this.f40956l) {
            Log.w("PdfBox-Android", "The end of the stream is out of range, using workaround to read the stream, stream start position: " + position + ", length: " + j11 + ", expected end position: " + j12);
            return false;
        }
        this.f40950f.seek(j12);
        J();
        if (m0(B)) {
            z11 = true;
        } else {
            Log.w("PdfBox-Android", "The end of the stream doesn't point to the correct offset, using workaround to read the stream, stream start position: " + position + ", length: " + j11 + ", expected end position: " + j12);
        }
        this.f40950f.seek(position);
        return z11;
    }

    private boolean R(g20.d dVar) throws IOException {
        l lVarS1;
        g20.d dVarK0;
        g20.d dVarK02;
        long position = this.f40950f.getPosition();
        this.f40950f.seek(6L);
        while (true) {
            boolean z11 = false;
            if (this.f40950f.x()) {
                this.f40950f.seek(position);
                return false;
            }
            char[] cArr = F;
            if (n0(cArr)) {
                i20.f fVar = this.f40950f;
                fVar.seek(fVar.getPosition() + ((long) cArr.length));
                try {
                    J();
                    g20.d dVarQ = q();
                    g20.i iVar = g20.i.f31032n9;
                    l lVarS12 = dVarQ.S1(iVar);
                    boolean z12 = (lVarS12 == null || (dVarK02 = K0(lVarS12)) == null || !j0(dVarK02)) ? false : true;
                    g20.i iVar2 = g20.i.f30996k6;
                    l lVarS13 = dVarQ.S1(iVar2);
                    if (lVarS13 != null && (dVarK0 = K0(lVarS13)) != null && k0(dVarK0)) {
                        z11 = true;
                    }
                    if (z12 && z11) {
                        dVar.x2(iVar, lVarS12);
                        dVar.x2(iVar2, lVarS13);
                        g20.i iVar3 = g20.i.S4;
                        if (dVarQ.A0(iVar3) && (lVarS1 = dVarQ.S1(iVar3)) != null && K0(lVarS1) != null) {
                            dVar.x2(iVar3, lVarS1);
                        }
                        g20.i iVar4 = g20.i.Y5;
                        if (!dVarQ.A0(iVar4)) {
                            break;
                        }
                        g20.b bVarF2 = dVarQ.f2(iVar4);
                        if (!(bVarF2 instanceof g20.a)) {
                            break;
                        }
                        dVar.x2(iVar4, bVarF2);
                        break;
                    }
                } catch (IOException unused) {
                    continue;
                }
            }
            this.f40950f.read();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean R0(Map<m, Long> map) throws IOException {
        if (map == 0) {
            return true;
        }
        HashMap map2 = new HashMap();
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : map.entrySet()) {
            m mVar = (m) entry.getKey();
            Long l11 = (Long) entry.getValue();
            if (l11 != null && l11.longValue() >= 0) {
                m mVarC0 = c0(mVar, l11.longValue(), map);
                if (mVarC0 == null) {
                    Log.d("PdfBox-Android", "Stop checking xref offsets as at least one (" + mVar + ") couldn't be dereferenced");
                    return false;
                }
                if (mVarC0 != mVar) {
                    map2.put(mVar, mVarC0);
                } else {
                    hashSet.add(mVar);
                }
            }
        }
        HashMap map3 = new HashMap();
        for (Map.Entry entry2 : map2.entrySet()) {
            if (!hashSet.contains(entry2.getValue())) {
                map3.put(entry2.getValue(), map.get(entry2.getKey()));
            }
        }
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            map.remove(((Map.Entry) it.next()).getKey());
        }
        for (Map.Entry entry3 : map3.entrySet()) {
            map.put(entry3.getKey(), entry3.getValue());
        }
        return true;
    }

    private long S(long j11, boolean z11) throws IOException {
        List<Long> list;
        if (!z11) {
            U();
        }
        T();
        long jO0 = (z11 || (list = this.f40962r) == null) ? -1L : O0(list, j11);
        List<Long> list2 = this.f40963s;
        long jO02 = list2 != null ? O0(list2, j11) : -1L;
        if (jO0 > -1 && jO02 > -1) {
            if (Math.abs(j11 - jO0) > Math.abs(j11 - jO02)) {
                this.f40963s.remove(Long.valueOf(jO02));
                return jO02;
            }
            this.f40962r.remove(Long.valueOf(jO0));
            return jO0;
        }
        if (jO0 > -1) {
            this.f40962r.remove(Long.valueOf(jO0));
            return jO0;
        }
        if (jO02 <= -1) {
            return -1L;
        }
        this.f40963s.remove(Long.valueOf(jO02));
        return jO02;
    }

    private void T() throws IOException {
        long j11;
        if (this.f40963s == null) {
            this.f40963s = new ArrayList();
            long position = this.f40950f.getPosition();
            long j12 = 6;
            this.f40950f.seek(6L);
            char[] charArray = " obj".toCharArray();
            while (!this.f40950f.x()) {
                if (n0(f40948z)) {
                    long position2 = this.f40950f.getPosition();
                    j11 = j12;
                    boolean z11 = false;
                    long position3 = -1;
                    for (int i11 = 1; i11 < 40 && !z11; i11++) {
                        long j13 = position2 - ((long) (i11 * 10));
                        if (j13 > 0) {
                            this.f40950f.seek(j13);
                            int i12 = 0;
                            while (true) {
                                if (i12 >= 10) {
                                    break;
                                }
                                if (n0(charArray)) {
                                    this.f40950f.seek(j13 - 1);
                                    if (a.f(this.f40950f.peek())) {
                                        this.f40950f.seek(j13 - 2);
                                        if (k()) {
                                            long j14 = j13 - 3;
                                            this.f40950f.seek(j14);
                                            int i13 = 0;
                                            while (j14 > j11 && e()) {
                                                j14--;
                                                this.f40950f.seek(j14);
                                                i13++;
                                            }
                                            if (i13 > 0) {
                                                this.f40950f.read();
                                                position3 = this.f40950f.getPosition();
                                            }
                                        }
                                    }
                                    Log.d("PdfBox-Android", "Fixed reference for xref stream " + position2 + " -> " + position3);
                                    z11 = true;
                                } else {
                                    j13++;
                                    this.f40950f.read();
                                    i12++;
                                }
                            }
                        }
                    }
                    if (position3 > -1) {
                        this.f40963s.add(Long.valueOf(position3));
                    }
                    this.f40950f.seek(position2 + 5);
                } else {
                    j11 = j12;
                }
                this.f40950f.read();
                j12 = j11;
            }
            this.f40950f.seek(position);
        }
    }

    private void U() throws IOException {
        if (this.f40962r == null) {
            this.f40962r = new ArrayList();
            long position = this.f40950f.getPosition();
            this.f40950f.seek(6L);
            while (!this.f40950f.x()) {
                if (n0(f40947y)) {
                    long position2 = this.f40950f.getPosition();
                    this.f40950f.seek(position2 - 1);
                    if (n()) {
                        this.f40962r.add(Long.valueOf(position2));
                    }
                    this.f40950f.seek(position2 + 4);
                }
                this.f40950f.read();
            }
            this.f40950f.seek(position);
        }
    }

    private long V(long j11, boolean z11) throws IOException {
        if (j11 < 0) {
            Log.e("PdfBox-Android", "Invalid object offset " + j11 + " when searching for a xref table/stream");
            return 0L;
        }
        long jS = S(j11, z11);
        if (jS <= -1) {
            Log.e("PdfBox-Android", "Can't find the object xref table/stream at offset " + j11);
            return 0L;
        }
        Log.d("PdfBox-Android", "Fixed reference for xref table/stream " + j11 + " -> " + jS);
        return jS;
    }

    private int X(g20.d dVar, Set<l> set) {
        g20.b bVarU1 = dVar.U1(g20.i.A6);
        int iX = 0;
        if (bVarU1 instanceof g20.a) {
            g20.a aVar = (g20.a) bVarU1;
            for (g20.b bVar : aVar.toList()) {
                if (bVar instanceof l) {
                    l lVar = (l) bVar;
                    if (!set.contains(lVar)) {
                        g20.b bVarW0 = lVar.W0();
                        if (bVarW0 == null || bVarW0.equals(g20.j.f31167c)) {
                            Log.w("PdfBox-Android", "Removed null object " + bVar + " from pages dictionary");
                            aVar.U1(bVar);
                        } else if (bVarW0 instanceof g20.d) {
                            g20.d dVar2 = (g20.d) bVarW0;
                            g20.i iVarD1 = dVar2.d1(g20.i.Oa);
                            if (g20.i.f31053p8.equals(iVarD1)) {
                                set.add(lVar);
                                iX += X(dVar2, set);
                            } else if (g20.i.f31009l8.equals(iVarD1)) {
                                iX++;
                            }
                        }
                    }
                }
                aVar.U1(bVar);
            }
        }
        dVar.v2(g20.i.f31155z3, iX);
        return iX;
    }

    private long Y(long j11) throws IOException {
        if (this.f40957m) {
            this.f40950f.seek(j11);
            J();
            if (this.f40950f.peek() != 120 || !n0(f40947y)) {
                if (j11 <= 0) {
                    return -1L;
                }
                if (!Z(j11)) {
                    return V(j11, false);
                }
            }
        }
        return j11;
    }

    private boolean Z(long j11) throws IOException {
        if (!this.f40957m || j11 == 0) {
            return true;
        }
        this.f40950f.seek(j11 - 1);
        if (!o(this.f40950f.read())) {
            return false;
        }
        J();
        if (!e()) {
            return false;
        }
        try {
            F();
            B();
            A(E, true);
            g20.d dVarQ = q();
            this.f40950f.seek(j11);
            return "XRef".equals(dVarQ.i2(g20.i.Oa));
        } catch (IOException unused) {
            this.f40950f.seek(j11);
            return false;
        }
    }

    private void a0() throws IOException {
        if (this.f40957m) {
            Map<m, Long> mapC = this.f40967w.c();
            if (R0(mapC)) {
                return;
            }
            Q();
            if (this.f40960p.isEmpty()) {
                return;
            }
            Log.d("PdfBox-Android", "Replaced read xref table with the results of a brute force search");
            mapC.clear();
            mapC.putAll(this.f40960p);
        }
    }

    private l b0(l lVar, Long l11, l lVar2, Long l12) {
        return lVar2 != null ? (lVar2.X0() != lVar.X0() ? l12 == null || l11.longValue() <= l12.longValue() : lVar2.P0() >= lVar.P0()) ? lVar2 : lVar : lVar;
    }

    private m c0(m mVar, long j11, Map<m, Long> map) throws IOException {
        int iB;
        if (j11 < 6) {
            return null;
        }
        try {
            this.f40950f.seek(j11);
            K();
            if (this.f40950f.getPosition() == j11) {
                this.f40950f.seek(j11 - 1);
                if (this.f40950f.getPosition() < j11) {
                    if (e()) {
                        long position = this.f40950f.getPosition() - 1;
                        this.f40950f.seek(position);
                        while (e()) {
                            position--;
                            this.f40950f.seek(position);
                        }
                        m mVar2 = new m(F(), B());
                        Long l11 = map.get(mVar2);
                        if (l11 != null && l11.longValue() > 0 && Math.abs(j11 - l11.longValue()) < 10) {
                            Log.d("PdfBox-Android", "Found the object " + mVar2 + " instead of " + mVar + " at offset " + j11 + " - ignoring");
                            return null;
                        }
                        this.f40950f.seek(j11);
                    } else {
                        this.f40950f.read();
                    }
                }
            }
            long jF = F();
            if (mVar.c() != jF) {
                Log.w("PdfBox-Android", "found wrong object number. expected [" + mVar.c() + "] found [" + jF + "]");
                if (!this.f40957m) {
                    return null;
                }
                mVar = new m(jF, mVar.b());
            }
            iB = B();
            A(E, true);
        } catch (IOException e11) {
            Log.d("PdfBox-Android", "No valid object at given location " + j11 + " - ignoring", e11);
        }
        if (iB == mVar.b()) {
            return mVar;
        }
        if (this.f40957m && iB > mVar.b()) {
            return new m(mVar.c(), iB);
        }
        return null;
    }

    private g20.k g0(g20.b bVar, g20.i iVar) throws IOException {
        if (bVar == null) {
            return null;
        }
        if (bVar instanceof g20.k) {
            return (g20.k) bVar;
        }
        if (!(bVar instanceof l)) {
            throw new IOException("Wrong type of length object: " + bVar.getClass().getSimpleName());
        }
        l lVar = (l) bVar;
        g20.b bVarW0 = lVar.W0();
        if (bVarW0 == null) {
            long position = this.f40950f.getPosition();
            w0(lVar, g20.i.K7.equals(iVar));
            this.f40950f.seek(position);
            bVarW0 = lVar.W0();
        }
        if (bVarW0 == null) {
            throw new IOException("Length object content was not read.");
        }
        if (g20.j.f31167c == bVarW0) {
            Log.w("PdfBox-Android", "Length object (" + lVar.X0() + " " + lVar.P0() + ") not found");
            return null;
        }
        if (bVarW0 instanceof g20.k) {
            return (g20.k) bVarW0;
        }
        throw new IOException("Wrong type of referenced length object " + lVar + ": " + bVarW0.getClass().getSimpleName());
    }

    private long h0(l lVar) {
        return (lVar.X0() << 32) | ((long) lVar.P0());
    }

    private boolean k0(g20.d dVar) {
        if (dVar.A0(g20.i.f31096t8) || dVar.A0(g20.i.f30936f) || dVar.A0(g20.i.W3)) {
            return false;
        }
        return dVar.A0(g20.i.f31095t7) || dVar.A0(g20.i.f31140xa) || dVar.A0(g20.i.f30883a2) || dVar.A0(g20.i.f30956ga) || dVar.A0(g20.i.f31148y6) || dVar.A0(g20.i.C3) || dVar.A0(g20.i.O8) || dVar.A0(g20.i.B3);
    }

    private boolean m0(byte[] bArr) throws IOException {
        if (this.f40950f.peek() != bArr[0]) {
            return false;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int i11 = this.f40950f.read(bArr2, 0, length);
        while (i11 < length) {
            int i12 = this.f40950f.read(bArr2, i11, length - i11);
            if (i12 < 0) {
                break;
            }
            i11 += i12;
        }
        boolean zEquals = Arrays.equals(bArr, bArr2);
        this.f40950f.j1(i11);
        return zEquals;
    }

    private boolean n0(char[] cArr) throws IOException {
        long position = this.f40950f.getPosition();
        int length = cArr.length;
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z11 = true;
                break;
            }
            if (this.f40950f.read() != cArr[i11]) {
                break;
            }
            i11++;
        }
        this.f40950f.seek(position);
        return z11;
    }

    private void r0(l lVar) throws IOException {
        w0(lVar, true);
        if (!(lVar.W0() instanceof g20.d)) {
            throw new IOException("Dictionary object expected at offset " + this.f40950f.getPosition());
        }
        for (g20.b bVar : ((g20.d) lVar.W0()).o2()) {
            if (bVar instanceof l) {
                l lVar2 = (l) bVar;
                if (lVar2.W0() == null) {
                    r0(lVar2);
                }
            }
        }
    }

    private void t0(Long l11, m mVar, l lVar) throws IOException {
        l lVar2;
        this.f40950f.seek(l11.longValue());
        long jF = F();
        int iB = B();
        A(E, true);
        if (jF != mVar.c() || iB != mVar.b()) {
            throw new IOException("XREF for " + mVar.c() + ":" + mVar.b() + " points to wrong object: " + jF + ":" + iB + " at offset " + l11);
        }
        J();
        g20.b bVarX = x();
        String strG = G();
        if (strG.equals("stream")) {
            this.f40950f.j1(strG.getBytes(a30.a.f570d).length);
            if (!(bVarX instanceof g20.d)) {
                throw new IOException("Stream not preceded by dictionary (offset: " + l11 + ").");
            }
            n nVarP0 = p0((g20.d) bVarX);
            com.tom_roush.pdfbox.pdmodel.encryption.e eVar = this.f40965u;
            if (eVar != null) {
                eVar.f(nVarP0, mVar.c(), mVar.b());
            }
            J();
            strG = D();
            if (!strG.startsWith("endobj") && strG.startsWith("endstream")) {
                strG = strG.substring(9).trim();
                if (strG.length() == 0) {
                    strG = D();
                }
            }
            lVar2 = lVar;
            bVarX = nVarP0;
        } else {
            com.tom_roush.pdfbox.pdmodel.encryption.e eVar2 = this.f40965u;
            if (eVar2 != null) {
                eVar2.c(bVarX, mVar.c(), mVar.b());
            }
            lVar2 = lVar;
        }
        lVar2.c1(bVarX);
        if (strG.startsWith("endobj")) {
            return;
        }
        if (!this.f40957m) {
            throw new IOException("Object (" + jF + ":" + iB + ") at offset " + l11 + " does not end with 'endobj' but with '" + strG + "'");
        }
        Log.w("PdfBox-Android", "Object (" + jF + ":" + iB + ") at offset " + l11 + " does not end with 'endobj' but with '" + strG + "'");
    }

    private boolean u0(String str, String str2) throws IOException {
        String strD = D();
        if (!strD.contains(str)) {
            strD = D();
            while (!strD.contains(str) && (strD.length() <= 0 || !Character.isDigit(strD.charAt(0)))) {
                strD = D();
            }
        }
        if (!strD.contains(str)) {
            this.f40950f.seek(0L);
            return false;
        }
        int iIndexOf = strD.indexOf(str);
        if (iIndexOf > 0) {
            strD = strD.substring(iIndexOf);
        }
        if (strD.startsWith(str)) {
            if (!strD.matches(str + "\\d.\\d")) {
                if (strD.length() < str.length() + 3) {
                    strD = str + str2;
                    Log.d("PdfBox-Android", "No version found, set to " + str2 + " as default.");
                } else {
                    String str3 = strD.substring(str.length() + 3, strD.length()) + "\n";
                    strD = strD.substring(0, str.length() + 3);
                    this.f40950f.j1(str3.getBytes(a30.a.f570d).length);
                }
            }
        }
        float f11 = -1.0f;
        try {
            String[] strArrSplit = strD.split("-");
            if (strArrSplit.length == 2) {
                f11 = Float.parseFloat(strArrSplit[1]);
            }
        } catch (NumberFormatException e11) {
            Log.d("PdfBox-Android", "Can't parse the header version.", e11);
        }
        if (f11 < 0.0f) {
            if (!this.f40957m) {
                throw new IOException("Error getting header version: " + strD);
            }
            f11 = 1.7f;
        }
        this.f40946c.W1(f11);
        this.f40950f.seek(0L);
        return true;
    }

    private void x0(int i11) throws IOException {
        g20.b bVarV0 = v0(i11, 0, true);
        if (bVarV0 instanceof n) {
            try {
                e eVar = new e((n) bVarV0, this.f40946c);
                try {
                    eVar.M();
                    for (l lVar : eVar.L()) {
                        m mVar = new m(lVar);
                        Long l11 = this.f40967w.c().get(mVar);
                        if (l11 != null && l11.longValue() == (-i11)) {
                            this.f40946c.X0(mVar).c1(lVar.W0());
                        }
                    }
                } catch (IOException e11) {
                    if (!this.f40957m) {
                        throw e11;
                    }
                    Log.d("PdfBox-Android", "Stop reading object stream " + i11 + " due to an exception", e11);
                }
            } catch (IOException e12) {
                if (!this.f40957m) {
                    throw e12;
                }
                Log.e("PdfBox-Android", "object stream " + i11 + " could not be parsed due to an exception", e12);
            }
        }
    }

    private long z0() throws IOException {
        if (!n0(A)) {
            return -1L;
        }
        G();
        J();
        return E();
    }

    protected g20.b B0(g20.d dVar) throws IOException {
        for (g20.b bVar : dVar.o2()) {
            if (bVar instanceof l) {
                w0((l) bVar, false);
            }
        }
        l lVarS1 = dVar.S1(g20.i.f31032n9);
        if (lVarS1 != null) {
            return lVarS1.W0();
        }
        throw new IOException("Missing root object specification in trailer.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0125, code lost:
    
        throw new java.io.IOException("Expected trailer object at offset " + r19.f40950f.getPosition());
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected g20.d C0(long r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.b.C0(long):g20.d");
    }

    protected boolean F0(long j11) throws IOException {
        if (this.f40950f.peek() != 120 || !G().trim().equals("xref")) {
            return false;
        }
        String strG = G();
        this.f40950f.j1(strG.getBytes(a30.a.f570d).length);
        this.f40967w.e(j11, k.b.TABLE);
        if (strG.startsWith("trailer")) {
            Log.w("PdfBox-Android", "skipping empty xref table");
            return false;
        }
        do {
            String strD = D();
            String[] strArrSplit = strD.split("\\s");
            if (strArrSplit.length != 2) {
                Log.w("PdfBox-Android", "Unexpected XRefTable Entry: " + strD);
                return false;
            }
            try {
                long j12 = Long.parseLong(strArrSplit[0]);
                try {
                    int i11 = Integer.parseInt(strArrSplit[1]);
                    J();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= i11 || this.f40950f.x() || h((char) this.f40950f.peek()) || this.f40950f.peek() == 116) {
                            break;
                        }
                        String strD2 = D();
                        String[] strArrSplit2 = strD2.split("\\s");
                        if (strArrSplit2.length < 3) {
                            Log.w("PdfBox-Android", "invalid xref line: " + strD2);
                            break;
                        }
                        if (strArrSplit2[strArrSplit2.length - 1].equals("n")) {
                            try {
                                long j13 = Long.parseLong(strArrSplit2[0]);
                                if (j13 > 0) {
                                    this.f40967w.i(new m(j12, Integer.parseInt(strArrSplit2[1])), j13);
                                }
                            } catch (NumberFormatException e11) {
                                throw new IOException(e11);
                            }
                        } else if (!strArrSplit2[2].equals("f")) {
                            throw new IOException("Corrupt XRefTable Entry - ObjID:" + j12);
                        }
                        j12++;
                        J();
                        i12++;
                    }
                    J();
                } catch (NumberFormatException unused) {
                    Log.w("PdfBox-Android", "XRefTable: invalid number of objects: " + strD);
                    return false;
                }
            } catch (NumberFormatException unused2) {
                Log.w("PdfBox-Android", "XRefTable: invalid ID for the first object: " + strD);
                return false;
            }
        } while (e());
        return true;
    }

    protected final g20.d J0() throws Throwable {
        g20.d dVarB;
        boolean z11;
        Q();
        if (this.f40960p != null) {
            this.f40967w.f();
            this.f40967w.e(0L, k.b.TABLE);
            for (Map.Entry<m, Long> entry : this.f40960p.entrySet()) {
                this.f40967w.i(entry.getKey(), entry.getValue().longValue());
            }
            this.f40967w.g(0L);
            dVarB = this.f40967w.b();
            e0().V1(dVarB);
            if (R(dVarB) || N0(dVarB)) {
                z11 = false;
            } else {
                P();
                N0(dVarB);
                z11 = true;
            }
            G0();
            if (!z11) {
                P();
            }
        } else {
            dVarB = null;
        }
        this.f40959o = true;
        return dVarB;
    }

    protected g20.d M0() throws IOException {
        boolean zL0;
        g20.d dVarC0 = null;
        try {
            long jI0 = i0();
            if (jI0 > -1) {
                dVarC0 = C0(jI0);
                zL0 = false;
            } else {
                zL0 = l0();
            }
        } catch (IOException e11) {
            if (!l0()) {
                throw e11;
            }
            zL0 = true;
        }
        if (dVarC0 != null && dVarC0.f2(g20.i.f31032n9) == null) {
            zL0 = l0();
        }
        if (zL0) {
            return J0();
        }
        G0();
        Map<m, Long> map = this.f40960p;
        if (map == null || map.isEmpty()) {
            return dVarC0;
        }
        P();
        return dVarC0;
    }

    public void P0(int i11) {
        if (i11 > 15) {
            this.f40966v = i11;
        }
    }

    protected void W(g20.d dVar) {
        if (!this.f40959o || dVar == null) {
            return;
        }
        g20.b bVarU1 = dVar.U1(g20.i.f31053p8);
        if (bVarU1 instanceof g20.d) {
            X((g20.d) bVarU1, new HashSet());
        }
    }

    public n20.a d0() throws IOException {
        if (this.f40946c != null) {
            return this.f40951g;
        }
        throw new IOException("You must parse the document first before calling getAccessPermission()");
    }

    public g20.e e0() throws IOException {
        g20.e eVar = this.f40946c;
        if (eVar != null) {
            return eVar;
        }
        throw new IOException("You must parse the document first before calling getDocument()");
    }

    public n20.d f0() throws IOException {
        if (this.f40946c != null) {
            return this.f40964t;
        }
        throw new IOException("You must parse the document first before calling getEncryption()");
    }

    protected final long i0() throws IOException {
        try {
            long j11 = this.f40956l;
            int i11 = this.f40966v;
            if (j11 < i11) {
                i11 = (int) j11;
            }
            byte[] bArr = new byte[i11];
            long j12 = j11 - ((long) i11);
            this.f40950f.seek(j12);
            int i12 = 0;
            while (i12 < i11) {
                int i13 = i11 - i12;
                int i14 = this.f40950f.read(bArr, i12, i13);
                if (i14 < 1) {
                    throw new IOException("No more bytes to read for trailing buffer, but expected: " + i13);
                }
                i12 += i14;
            }
            this.f40950f.seek(0L);
            char[] cArr = D;
            int iO0 = o0(cArr, bArr, i11);
            if (iO0 >= 0) {
                i11 = iO0;
            } else {
                if (!this.f40957m) {
                    throw new IOException("Missing end of file marker '" + new String(cArr) + "'");
                }
                Log.d("PdfBox-Android", "Missing end of file marker '" + new String(cArr) + "'");
            }
            int iO02 = o0(A, bArr, i11);
            if (iO02 >= 0) {
                return j12 + ((long) iO02);
            }
            throw new IOException("Missing 'startxref' marker.");
        } catch (Throwable th2) {
            this.f40950f.seek(0L);
            throw th2;
        }
    }

    protected boolean j0(g20.d dVar) {
        return g20.i.J2.equals(dVar.d1(g20.i.Oa));
    }

    public boolean l0() {
        return this.f40957m;
    }

    protected int o0(char[] cArr, byte[] bArr, int i11) {
        int length = cArr.length - 1;
        char c11 = cArr[length];
        while (true) {
            int i12 = length;
            while (true) {
                i11--;
                if (i11 < 0) {
                    return -1;
                }
                if (bArr[i11] == c11) {
                    i12--;
                    if (i12 < 0) {
                        return i11;
                    }
                    c11 = cArr[i12];
                } else if (i12 < length) {
                    break;
                }
            }
            c11 = cArr[length];
        }
    }

    protected n p0(g20.d dVar) throws IOException {
        n nVarA0 = this.f40946c.A0(dVar);
        G();
        K();
        g20.i iVar = g20.i.L6;
        g20.k kVarG0 = g0(dVar.f2(iVar), dVar.d1(g20.i.Oa));
        if (kVarG0 == null) {
            if (!this.f40957m) {
                throw new IOException("Missing length for stream.");
            }
            Log.w("PdfBox-Android", "The stream doesn't provide any stream length, using fallback readUntilEnd, at offset " + this.f40950f.getPosition());
        }
        if (kVarG0 == null || !Q0(kVarG0.W0())) {
            OutputStream outputStreamM2 = nVarA0.M2();
            try {
                H0(new c(outputStreamM2));
                outputStreamM2.close();
                if (kVarG0 != null) {
                    nVarA0.x2(iVar, kVarG0);
                }
            } catch (Throwable th2) {
                outputStreamM2.close();
                if (kVarG0 != null) {
                    nVarA0.x2(g20.i.L6, kVarG0);
                }
                throw th2;
            }
        } else {
            OutputStream outputStreamM22 = nVarA0.M2();
            try {
                I0(outputStreamM22, kVarG0);
                outputStreamM22.close();
                nVarA0.x2(iVar, kVarG0);
            } catch (Throwable th3) {
                outputStreamM22.close();
                nVarA0.x2(g20.i.L6, kVarG0);
                throw th3;
            }
        }
        String strG = G();
        if (strG.equals("endobj") && this.f40957m) {
            Log.w("PdfBox-Android", "stream ends with 'endobj' instead of 'endstream' at offset " + this.f40950f.getPosition());
            this.f40950f.j1(C.length);
            return nVarA0;
        }
        if (strG.length() > 9 && this.f40957m && strG.startsWith("endstream")) {
            Log.w("PdfBox-Android", "stream ends with '" + strG + "' instead of 'endstream' at offset " + this.f40950f.getPosition());
            this.f40950f.j1(strG.substring(9).getBytes(a30.a.f570d).length);
            return nVarA0;
        }
        if (strG.equals("endstream")) {
            return nVarA0;
        }
        throw new IOException("Error reading stream, expected='endstream' actual='" + strG + "' at offset " + this.f40950f.getPosition());
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01be, code lost:
    
        throw new java.io.IOException(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01d0, code lost:
    
        if (r2.isEmpty() == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01d3, code lost:
    
        r5 = ((java.util.List) r2.remove(r2.firstKey())).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01e5, code lost:
    
        if (r5.hasNext() == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01e7, code lost:
    
        r7 = (g20.l) r5.next();
        r8 = w0(r7, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01f1, code lost:
    
        if (r8 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01f3, code lost:
    
        r7.c1(r8);
        M(r1, r8, r4);
        r3.add(java.lang.Long.valueOf(h0(r7)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void q0(g20.d r17, g20.i... r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.b.q0(g20.d, g20.i[]):void");
    }

    protected boolean s0() throws IOException {
        return u0("%FDF-", "1.0");
    }

    protected g20.b v0(long j11, int i11, boolean z11) throws IOException {
        m mVar = new m(j11, i11);
        l lVarX0 = this.f40946c.X0(mVar);
        if (lVarX0.W0() == null) {
            Long l11 = this.f40946c.d1().get(mVar);
            if (l11 == null && this.f40957m) {
                Q();
                l11 = this.f40960p.get(mVar);
                if (l11 != null) {
                    Log.d("PdfBox-Android", "Set missing offset " + l11 + " for object " + mVar);
                    this.f40946c.d1().put(mVar, l11);
                }
            }
            if (z11 && (l11 == null || l11.longValue() <= 0)) {
                throw new IOException("Object must be defined and must not be compressed object: " + mVar.c() + ":" + mVar.b());
            }
            if (lVarX0.r0()) {
                throw new IOException("Possible recursion detected when dereferencing object " + j11 + " " + i11);
            }
            lVarX0.D0();
            if (l11 == null && this.f40957m && this.f40960p == null) {
                Q();
                if (!this.f40960p.isEmpty()) {
                    Log.d("PdfBox-Android", "Add all new read objects from brute force search to the xref table");
                    Map<m, Long> mapD1 = this.f40946c.d1();
                    for (Map.Entry<m, Long> entry : this.f40960p.entrySet()) {
                        m key = entry.getKey();
                        if (!mapD1.containsKey(key)) {
                            mapD1.put(key, entry.getValue());
                        }
                    }
                    l11 = mapD1.get(mVar);
                }
            }
            if (l11 == null) {
                lVarX0.c1(g20.j.f31167c);
            } else if (l11.longValue() > 0) {
                t0(l11, mVar, lVarX0);
            } else {
                x0((int) (-l11.longValue()));
            }
            lVarX0.A0();
        }
        return lVarX0.W0();
    }

    protected final g20.b w0(l lVar, boolean z11) throws IOException {
        return v0(lVar.X0(), lVar.P0(), z11);
    }

    protected boolean y0() throws IOException {
        return u0("%PDF-", "1.4");
    }
}
