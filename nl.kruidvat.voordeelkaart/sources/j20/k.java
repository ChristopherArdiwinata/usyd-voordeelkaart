package j20;

import android.util.Log;
import g20.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: XrefTrailerResolver.java */
/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Long, c> f40990a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f40991b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f40992c = null;

    /* JADX INFO: compiled from: XrefTrailerResolver.java */
    public enum b {
        TABLE,
        STREAM
    }

    /* JADX INFO: compiled from: XrefTrailerResolver.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected g20.d f40993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f40994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<m, Long> f40995c;

        public void d() {
            this.f40995c.clear();
        }

        private c() {
            this.f40993a = null;
            this.f40995c = new HashMap();
            this.f40994b = b.TABLE;
        }
    }

    public g20.d a() {
        return this.f40991b.f40993a;
    }

    public g20.d b() {
        c cVar = this.f40992c;
        if (cVar == null) {
            return null;
        }
        return cVar.f40993a;
    }

    public Map<m, Long> c() {
        c cVar = this.f40992c;
        if (cVar == null) {
            return null;
        }
        return cVar.f40995c;
    }

    public b d() {
        c cVar = this.f40992c;
        if (cVar == null) {
            return null;
        }
        return cVar.f40994b;
    }

    public void e(long j11, b bVar) {
        this.f40991b = new c();
        this.f40990a.put(Long.valueOf(j11), this.f40991b);
        this.f40991b.f40994b = bVar;
    }

    protected void f() {
        Iterator<c> it = this.f40990a.values().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        this.f40991b = null;
        this.f40992c = null;
    }

    public void g(long j11) {
        if (this.f40992c != null) {
            Log.w("PdfBox-Android", "Method must be called only ones with last startxref value.");
            return;
        }
        c cVar = new c();
        this.f40992c = cVar;
        cVar.f40993a = new g20.d();
        c cVar2 = this.f40990a.get(Long.valueOf(j11));
        ArrayList arrayList = new ArrayList();
        if (cVar2 == null) {
            Log.w("PdfBox-Android", "Did not found XRef object at specified startxref position " + j11);
            arrayList.addAll(this.f40990a.keySet());
            Collections.sort(arrayList);
        } else {
            this.f40992c.f40994b = cVar2.f40994b;
            arrayList.add(Long.valueOf(j11));
            while (true) {
                g20.d dVar = cVar2.f40993a;
                if (dVar == null) {
                    break;
                }
                long jH2 = dVar.h2(g20.i.H8, -1L);
                if (jH2 == -1) {
                    break;
                }
                cVar2 = this.f40990a.get(Long.valueOf(jH2));
                if (cVar2 == null) {
                    Log.w("PdfBox-Android", "Did not found XRef object pointed to by 'Prev' key at position " + jH2);
                    break;
                }
                arrayList.add(Long.valueOf(jH2));
                if (arrayList.size() >= this.f40990a.size()) {
                    break;
                }
            }
            Collections.reverse(arrayList);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar3 = this.f40990a.get((Long) it.next());
            g20.d dVar2 = cVar3.f40993a;
            if (dVar2 != null) {
                this.f40992c.f40993a.r0(dVar2);
            }
            this.f40992c.f40995c.putAll(cVar3.f40995c);
        }
    }

    public void h(g20.d dVar) {
        c cVar = this.f40991b;
        if (cVar == null) {
            Log.w("PdfBox-Android", "Cannot add trailer because XRef start was not signalled.");
        } else {
            cVar.f40993a = dVar;
        }
    }

    public void i(m mVar, long j11) {
        c cVar = this.f40991b;
        if (cVar != null) {
            if (cVar.f40995c.containsKey(mVar)) {
                return;
            }
            this.f40991b.f40995c.put(mVar, Long.valueOf(j11));
        } else {
            Log.w("PdfBox-Android", "Cannot add XRef entry for '" + mVar.c() + "' because XRef start was not signalled.");
        }
    }
}
