package w20;

import android.util.Log;
import g20.i;

/* JADX INFO: compiled from: PDSoftMask.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f82471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f82472b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t20.b f82473c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g20.a f82474d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a30.c f82475e;

    public c(g20.d dVar) {
        this.f82471a = dVar;
    }

    public static c a(g20.b bVar) {
        if (bVar instanceof i) {
            if (i.F7.equals(bVar)) {
                return null;
            }
            Log.w("PdfBox-Android", "Invalid SMask " + bVar);
            return null;
        }
        if (bVar instanceof g20.d) {
            return new c((g20.d) bVar);
        }
        Log.w("PdfBox-Android", "Invalid SMask " + bVar);
        return null;
    }

    @Override // l20.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f82471a;
    }

    void c(a30.c cVar) {
        this.f82475e = cVar;
    }
}
