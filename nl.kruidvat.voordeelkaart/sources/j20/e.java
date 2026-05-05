package j20;

import android.util.Log;
import g20.l;
import g20.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: PDFObjectStreamParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<l> f40975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f40976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f40977g;

    public e(n nVar, g20.e eVar) throws IOException {
        super(new d(nVar.J2()));
        this.f40975e = null;
        this.f40946c = eVar;
        int iB2 = nVar.b2(g20.i.f31115v7);
        this.f40976f = iB2;
        if (iB2 == -1) {
            throw new IOException("/N entry missing in object stream");
        }
        if (iB2 < 0) {
            throw new IOException("Illegal /N entry in object stream: " + iB2);
        }
        int iB22 = nVar.b2(g20.i.f30984j5);
        this.f40977g = iB22;
        if (iB22 == -1) {
            throw new IOException("/First entry missing in object stream");
        }
        if (iB22 >= 0) {
            return;
        }
        throw new IOException("Illegal /First entry in object stream: " + iB22);
    }

    private g20.b N(int i11) throws IOException {
        long position = this.f40945b.getPosition();
        int i12 = this.f40977g + i11;
        if (i12 > 0 && position < i12) {
            this.f40945b.w(i12 - ((int) position));
        }
        return x();
    }

    private Map<Integer, Long> O() throws IOException {
        TreeMap treeMap = new TreeMap();
        long position = (this.f40945b.getPosition() + ((long) this.f40977g)) - 1;
        for (int i11 = 0; i11 < this.f40976f && this.f40945b.getPosition() < position; i11++) {
            treeMap.put(Integer.valueOf((int) E()), Long.valueOf(F()));
        }
        return treeMap;
    }

    public List<l> L() {
        return this.f40975e;
    }

    public void M() throws IOException {
        try {
            Map<Integer, Long> mapO = O();
            this.f40975e = new ArrayList(mapO.size());
            for (Map.Entry<Integer, Long> entry : mapO.entrySet()) {
                l lVar = new l(N(entry.getKey().intValue()));
                lVar.b1(0);
                lVar.d1(entry.getValue().longValue());
                this.f40975e.add(lVar);
                if (c20.a.b()) {
                    Log.d("PdfBox-Android", "parsed=" + lVar);
                }
            }
        } finally {
            this.f40945b.close();
        }
    }
}
