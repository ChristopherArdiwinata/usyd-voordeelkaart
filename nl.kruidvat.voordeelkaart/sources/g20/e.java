package g20;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: COSDocument.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends b implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f30862f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30865i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f30867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private i20.h f30868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f30869m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f30858b = 1.4f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<m, l> f30859c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<m, Long> f30860d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<n> f30861e = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f30863g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f30864h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f30866j = false;

    public e(i20.h hVar) {
        this.f30868l = hVar;
    }

    public n A0(d dVar) {
        n nVar = new n(this.f30868l);
        for (Map.Entry<i, b> entry : dVar.D0()) {
            nVar.x2(entry.getKey(), entry.getValue());
        }
        return nVar;
    }

    public a D0() {
        return c1().b1(i.Y5);
    }

    public d P0() {
        return this.f30862f.c1(i.S4);
    }

    public void R1() {
        this.f30864h = true;
    }

    public void S1(long j11) {
        this.f30869m = j11;
    }

    public void T1(boolean z11) {
        this.f30867k = z11;
    }

    public void U1(long j11) {
        this.f30865i = j11;
    }

    public void V1(d dVar) {
        this.f30862f = dVar;
    }

    public long W0() {
        return this.f30869m;
    }

    public void W1(float f11) {
        this.f30858b = f11;
    }

    public l X0(m mVar) throws IOException {
        l lVar = mVar != null ? this.f30859c.get(mVar) : null;
        if (lVar == null) {
            lVar = new l(null);
            if (mVar != null) {
                lVar.d1(mVar.c());
                lVar.b1(mVar.b());
                this.f30859c.put(mVar, lVar);
            }
        }
        return lVar;
    }

    public List<l> b1() {
        return new ArrayList(this.f30859c.values());
    }

    public d c1() {
        return this.f30862f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f30866j) {
            return;
        }
        Iterator<l> it = b1().iterator();
        IOException iOExceptionA = null;
        while (it.hasNext()) {
            b bVarW0 = it.next().W0();
            if (bVarW0 instanceof n) {
                iOExceptionA = i20.a.a((n) bVarW0, "COSStream", iOExceptionA);
            }
        }
        Iterator<n> it2 = this.f30861e.iterator();
        while (it2.hasNext()) {
            iOExceptionA = i20.a.a(it2.next(), "COSStream", iOExceptionA);
        }
        i20.h hVar = this.f30868l;
        if (hVar != null) {
            iOExceptionA = i20.a.a(hVar, "ScratchFile", iOExceptionA);
        }
        this.f30866j = true;
        if (iOExceptionA != null) {
            throw iOExceptionA;
        }
    }

    public Map<m, Long> d1() {
        return this.f30860d;
    }

    protected void finalize() throws IOException {
        if (this.f30866j) {
            return;
        }
        if (this.f30863g) {
            Log.w("PdfBox-Android", "Warning: You did not close a PDF Document");
        }
        close();
    }

    public boolean isClosed() {
        return this.f30866j;
    }

    public void r0(Map<m, Long> map) {
        this.f30860d.putAll(map);
    }
}
