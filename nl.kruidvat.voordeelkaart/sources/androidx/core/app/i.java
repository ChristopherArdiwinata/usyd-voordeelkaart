package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: FrameMetricsAggregator.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f6320a;

    /* JADX INFO: compiled from: FrameMetricsAggregator.java */
    private static class a extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static HandlerThread f6321e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Handler f6322f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SparseIntArray[] f6324b = new SparseIntArray[9];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList<WeakReference<Activity>> f6325c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f6326d = new WindowOnFrameMetricsAvailableListenerC0067a();

        /* JADX INFO: renamed from: androidx.core.app.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FrameMetricsAggregator.java */
        class WindowOnFrameMetricsAvailableListenerC0067a implements Window.OnFrameMetricsAvailableListener {
            WindowOnFrameMetricsAvailableListenerC0067a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i11) {
                a aVar = a.this;
                if ((aVar.f6323a & 1) != 0) {
                    aVar.e(aVar.f6324b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f6323a & 2) != 0) {
                    aVar2.e(aVar2.f6324b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f6323a & 4) != 0) {
                    aVar3.e(aVar3.f6324b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f6323a & 8) != 0) {
                    aVar4.e(aVar4.f6324b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f6323a & 16) != 0) {
                    aVar5.e(aVar5.f6324b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f6323a & 64) != 0) {
                    aVar6.e(aVar6.f6324b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f6323a & 32) != 0) {
                    aVar7.e(aVar7.f6324b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f6323a & 128) != 0) {
                    aVar8.e(aVar8.f6324b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f6323a & 256) != 0) {
                    aVar9.e(aVar9.f6324b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i11) {
            this.f6323a = i11;
        }

        @Override // androidx.core.app.i.b
        public void a(Activity activity) {
            if (f6321e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f6321e = handlerThread;
                handlerThread.start();
                f6322f = new Handler(f6321e.getLooper());
            }
            for (int i11 = 0; i11 <= 8; i11++) {
                SparseIntArray[] sparseIntArrayArr = this.f6324b;
                if (sparseIntArrayArr[i11] == null && (this.f6323a & (1 << i11)) != 0) {
                    sparseIntArrayArr[i11] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f6326d, f6322f);
            this.f6325c.add(new WeakReference<>(activity));
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] b() {
            return this.f6324b;
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] c(Activity activity) {
            Iterator<WeakReference<Activity>> it = this.f6325c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<Activity> next = it.next();
                if (next.get() == activity) {
                    this.f6325c.remove(next);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f6326d);
            return this.f6324b;
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] d() {
            SparseIntArray[] sparseIntArrayArr = this.f6324b;
            this.f6324b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        void e(SparseIntArray sparseIntArray, long j11) {
            if (sparseIntArray != null) {
                int i11 = (int) ((500000 + j11) / 1000000);
                if (j11 >= 0) {
                    sparseIntArray.put(i11, sparseIntArray.get(i11) + 1);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FrameMetricsAggregator.java */
    private static class b {
        b() {
        }

        public void a(Activity activity) {
            throw null;
        }

        public SparseIntArray[] b() {
            throw null;
        }

        public SparseIntArray[] c(Activity activity) {
            throw null;
        }

        public SparseIntArray[] d() {
            throw null;
        }
    }

    public i() {
        this(1);
    }

    public void a(Activity activity) {
        this.f6320a.a(activity);
    }

    public SparseIntArray[] b() {
        return this.f6320a.b();
    }

    public SparseIntArray[] c(Activity activity) {
        return this.f6320a.c(activity);
    }

    public SparseIntArray[] d() {
        return this.f6320a.d();
    }

    public i(int i11) {
        this.f6320a = new a(i11);
    }
}
