package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: DifferentialMotionFlingController.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f6630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f6631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f6632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f6633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f6638j;

    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i11);
    }

    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i11);
    }

    public h(Context context, i iVar) {
        this(context, iVar, new b() { // from class: androidx.core.view.f
            @Override // androidx.core.view.h.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i11) {
                h.c(context2, iArr, motionEvent, i11);
            }
        }, new a() { // from class: androidx.core.view.g
            @Override // androidx.core.view.h.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i11) {
                return h.f(velocityTracker, motionEvent, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i11) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = p0.i(context, viewConfiguration, motionEvent.getDeviceId(), i11, motionEvent.getSource());
        iArr[1] = p0.h(context, viewConfiguration, motionEvent.getDeviceId(), i11, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i11) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f6636h == source && this.f6637i == deviceId && this.f6635g == i11) {
            return false;
        }
        this.f6631c.a(this.f6629a, this.f6638j, motionEvent, i11);
        this.f6636h = source;
        this.f6637i = deviceId;
        this.f6635g = i11;
        return true;
    }

    private float e(MotionEvent motionEvent, int i11) {
        if (this.f6633e == null) {
            this.f6633e = VelocityTracker.obtain();
        }
        return this.f6632d.a(this.f6633e, motionEvent, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i11) {
        k0.a(velocityTracker, motionEvent);
        k0.b(velocityTracker, 1000);
        return k0.d(velocityTracker, i11);
    }

    public void g(MotionEvent motionEvent, int i11) {
        boolean zD = d(motionEvent, i11);
        if (this.f6638j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f6633e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f6633e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i11) * this.f6630b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f6634f) && fSignum != 0.0f)) {
            this.f6630b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f6638j;
        if (fAbs < iArr[0]) {
            return;
        }
        float fMax = Math.max(-r6, Math.min(fE, iArr[1]));
        this.f6634f = this.f6630b.a(fMax) ? fMax : 0.0f;
    }

    h(Context context, i iVar, b bVar, a aVar) {
        this.f6635g = -1;
        this.f6636h = -1;
        this.f6637i = -1;
        this.f6638j = new int[]{Integer.MAX_VALUE, 0};
        this.f6629a = context;
        this.f6630b = iVar;
        this.f6631c = bVar;
        this.f6632d = aVar;
    }
}
