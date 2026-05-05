package ih0;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class c extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f38434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<k> f38435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<m> f38436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f38437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f38439h;

    private c(int i11, List<k> list, List<m> list2, long j11, long j12, boolean z11) {
        super(true);
        this.f38438g = 0L;
        this.f38433b = i11;
        this.f38435d = Collections.unmodifiableList(list);
        this.f38436e = Collections.unmodifiableList(list2);
        this.f38438g = j11;
        this.f38437f = j12;
        this.f38434c = z11;
    }

    public static c c(Object obj) throws Throwable {
        Throwable th2;
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("unknown version for hss private key");
            }
            int i11 = dataInputStream.readInt();
            long j11 = dataInputStream.readLong();
            long j12 = dataInputStream.readLong();
            boolean z11 = dataInputStream.readBoolean();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.add(k.i(obj));
            }
            for (int i13 = 0; i13 < i11 - 1; i13++) {
                arrayList2.add(m.a(obj));
            }
            return new c(i11, arrayList, arrayList2, j11, j12, z11);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return c(vi0.a.c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                try {
                    c cVarC = c(dataInputStream3);
                    dataInputStream3.close();
                    return cVarC;
                } catch (Exception unused) {
                    c cVar = new c(k.i(obj), r4.g(), r4.h());
                    dataInputStream3.close();
                    return cVar;
                }
            } catch (Throwable th3) {
                th2 = th3;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th2;
                }
                dataInputStream2.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public static c d(byte[] bArr, byte[] bArr2) throws Throwable {
        c cVarC = c(bArr);
        cVarC.f38439h = d.b(bArr2);
        return cVarC;
    }

    private static c i(c cVar) {
        try {
            return c(cVar.getEncoded());
        } catch (Exception e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }

    public synchronized long b() {
        return this.f38438g;
    }

    protected Object clone() throws CloneNotSupportedException {
        return i(this);
    }

    synchronized List<k> e() {
        return this.f38435d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f38433b == cVar.f38433b && this.f38434c == cVar.f38434c && this.f38437f == cVar.f38437f && this.f38438g == cVar.f38438g && this.f38435d.equals(cVar.f38435d)) {
            return this.f38436e.equals(cVar.f38436e);
        }
        return false;
    }

    public int f() {
        return this.f38433b;
    }

    public synchronized d g() {
        return new d(this.f38433b, h().m());
    }

    @Override // ih0.j, ti0.c
    public synchronized byte[] getEncoded() throws IOException {
        a aVarA;
        try {
            aVarA = a.f().i(0).i(this.f38433b).j(this.f38438g).j(this.f38437f).a(this.f38434c);
            Iterator<k> it = this.f38435d.iterator();
            while (it.hasNext()) {
                aVarA.c(it.next());
            }
            Iterator<m> it2 = this.f38436e.iterator();
            while (it2.hasNext()) {
                aVarA.c(it2.next());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aVarA.b();
    }

    k h() {
        return this.f38435d.get(0);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f38433b * 31) + (this.f38434c ? 1 : 0)) * 31) + this.f38435d.hashCode()) * 31) + this.f38436e.hashCode()) * 31;
        long j11 = this.f38437f;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f38438g;
        return i11 + ((int) (j12 ^ (j12 >>> 32)));
    }

    void j() {
        boolean z11;
        List<k> listE = e();
        int size = listE.size();
        long[] jArr = new long[size];
        long jB = b();
        for (int size2 = listE.size() - 1; size2 >= 0; size2--) {
            n nVarN = listE.get(size2).n();
            jArr[size2] = ((long) ((1 << nVarN.c()) - 1)) & jB;
            jB >>>= nVarN.c();
        }
        k[] kVarArr = (k[]) listE.toArray(new k[listE.size()]);
        List<m> list = this.f38436e;
        m[] mVarArr = (m[]) list.toArray(new m[list.size()]);
        k kVarH = h();
        if (kVarArr[0].g() - 1 != jArr[0]) {
            kVarArr[0] = h.a(kVarH.n(), kVarH.l(), (int) jArr[0], kVarH.f(), kVarH.j());
            z11 = true;
        } else {
            z11 = false;
        }
        int i11 = 1;
        while (i11 < size) {
            int i12 = i11 - 1;
            k kVar = kVarArr[i12];
            int iD = kVar.l().d();
            byte[] bArr = new byte[16];
            byte[] bArr2 = new byte[iD];
            q qVar = new q(kVar.f(), kVar.j(), b.c(kVar.l()));
            qVar.e((int) jArr[i12]);
            qVar.d(-2);
            qVar.a(bArr2, true);
            byte[] bArr3 = new byte[iD];
            qVar.a(bArr3, false);
            System.arraycopy(bArr3, 0, bArr, 0, 16);
            boolean z12 = i11 >= size + (-1) ? jArr[i11] == ((long) kVarArr[i11].g()) : jArr[i11] == ((long) (kVarArr[i11].g() - 1));
            if (!ti0.a.c(bArr, kVarArr[i11].f()) || !ti0.a.c(bArr2, kVarArr[i11].j())) {
                k kVarA = h.a(listE.get(i11).n(), listE.get(i11).l(), (int) jArr[i11], bArr, bArr2);
                kVarArr[i11] = kVarA;
                mVarArr[i12] = h.c(kVarArr[i12], kVarA.m().c());
            } else if (z12) {
                i11++;
            } else {
                kVarArr[i11] = h.a(listE.get(i11).n(), listE.get(i11).l(), (int) jArr[i11], bArr, bArr2);
            }
            z11 = true;
            i11++;
        }
        if (z11) {
            k(kVarArr, mVarArr);
        }
    }

    protected void k(k[] kVarArr, m[] mVarArr) {
        synchronized (this) {
            this.f38435d = Collections.unmodifiableList(Arrays.asList(kVarArr));
            this.f38436e = Collections.unmodifiableList(Arrays.asList(mVarArr));
        }
    }

    public c(k kVar, long j11, long j12) {
        super(true);
        this.f38438g = 0L;
        this.f38433b = 1;
        this.f38435d = Collections.singletonList(kVar);
        this.f38436e = Collections.EMPTY_LIST;
        this.f38438g = j11;
        this.f38437f = j12;
        this.f38434c = false;
        j();
    }
}
