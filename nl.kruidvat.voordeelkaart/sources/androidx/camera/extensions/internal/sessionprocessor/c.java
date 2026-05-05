package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CaptureResultImageMatcher.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4149a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LongSparseArray<List<TotalCaptureResult>> f4150b = new LongSparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Map<TotalCaptureResult, Integer> f4151c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LongSparseArray<List<d>> f4152d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f4153e;

    /* JADX INFO: compiled from: CaptureResultImageMatcher.java */
    interface a {
        void a(d dVar, TotalCaptureResult totalCaptureResult, int i11);
    }

    c() {
    }

    private <T> void a(LongSparseArray<List<T>> longSparseArray, long j11, T t11) {
        List<T> arrayList = longSparseArray.get(j11);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            longSparseArray.put(j11, arrayList);
        }
        arrayList.add(t11);
    }

    private long f(TotalCaptureResult totalCaptureResult) {
        Long l11 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l11 != null) {
            return l11.longValue();
        }
        return -1L;
    }

    private void h() {
        TotalCaptureResult totalCaptureResult;
        d dVar;
        synchronized (this.f4149a) {
            try {
                int size = this.f4150b.size() - 1;
                while (true) {
                    if (size < 0) {
                        totalCaptureResult = null;
                        dVar = null;
                        break;
                    }
                    List<TotalCaptureResult> listValueAt = this.f4150b.valueAt(size);
                    if (!listValueAt.isEmpty()) {
                        totalCaptureResult = listValueAt.get(0);
                        long jF = f(totalCaptureResult);
                        n7.g.i(jF == this.f4150b.keyAt(size));
                        List<d> list = this.f4152d.get(jF);
                        if (list != null && !list.isEmpty()) {
                            dVar = list.get(0);
                            j(this.f4152d, jF, dVar);
                            listValueAt.remove(totalCaptureResult);
                            if (listValueAt.isEmpty()) {
                                this.f4150b.removeAt(size);
                            }
                        }
                    }
                    size--;
                }
                k();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (dVar == null || totalCaptureResult == null) {
            return;
        }
        i(dVar, totalCaptureResult);
    }

    private void i(d dVar, TotalCaptureResult totalCaptureResult) {
        a aVar;
        Integer num;
        synchronized (this.f4149a) {
            try {
                aVar = this.f4153e;
                if (aVar != null) {
                    num = this.f4151c.get(totalCaptureResult);
                } else {
                    dVar.b();
                    aVar = null;
                    num = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.a(dVar, totalCaptureResult, num.intValue());
        }
    }

    private <T> void j(LongSparseArray<List<T>> longSparseArray, long j11, T t11) {
        List<T> list = longSparseArray.get(j11);
        if (list != null) {
            list.remove(t11);
            if (list.isEmpty()) {
                longSparseArray.remove(j11);
            }
        }
    }

    private void k() {
        synchronized (this.f4149a) {
            try {
                if (this.f4152d.size() != 0 && this.f4150b.size() != 0) {
                    long jKeyAt = this.f4152d.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f4150b.keyAt(0);
                    n7.g.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f4152d.size() - 1; size >= 0; size--) {
                            if (this.f4152d.keyAt(size) < jKeyAt2) {
                                Iterator<d> it = this.f4152d.valueAt(size).iterator();
                                while (it.hasNext()) {
                                    it.next().b();
                                }
                                this.f4152d.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f4150b.size() - 1; size2 >= 0; size2--) {
                            if (this.f4150b.keyAt(size2) < jKeyAt) {
                                this.f4150b.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    void b(TotalCaptureResult totalCaptureResult) {
        c(totalCaptureResult, 0);
    }

    void c(TotalCaptureResult totalCaptureResult, int i11) {
        synchronized (this.f4149a) {
            try {
                long jF = f(totalCaptureResult);
                if (jF == -1) {
                    return;
                }
                a(this.f4150b, jF, totalCaptureResult);
                this.f4151c.put(totalCaptureResult, Integer.valueOf(i11));
                h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void d() {
        synchronized (this.f4149a) {
            try {
                this.f4150b.clear();
                for (int i11 = 0; i11 < this.f4152d.size(); i11++) {
                    Iterator<d> it = this.f4152d.get(this.f4152d.keyAt(i11)).iterator();
                    while (it.hasNext()) {
                        it.next().b();
                    }
                }
                this.f4152d.clear();
                this.f4151c.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void e() {
        synchronized (this.f4149a) {
            this.f4153e = null;
        }
    }

    void g(d dVar) {
        synchronized (this.f4149a) {
            a(this.f4152d, dVar.get().getTimestamp(), dVar);
        }
        h();
    }

    void l(a aVar) {
        synchronized (this.f4149a) {
            this.f4153e = aVar;
        }
    }
}
