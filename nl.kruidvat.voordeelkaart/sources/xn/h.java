package xn;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bumptech.glide.load.resource.bitmap.x;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: FirstFrameWaiter.java */
/* JADX INFO: loaded from: classes3.dex */
final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set<Activity> f87664a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f87665b;

    /* JADX INFO: compiled from: FirstFrameWaiter.java */
    class a implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f87666a;

        /* JADX INFO: renamed from: xn.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirstFrameWaiter.java */
        class RunnableC1298a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnDrawListener f87668a;

            RunnableC1298a(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.f87668a = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                x.b().h();
                h.this.f87665b = true;
                h.b(a.this.f87666a, this.f87668a);
                h.this.f87664a.clear();
            }
        }

        a(View view) {
            this.f87666a = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            fo.l.x(new RunnableC1298a(this));
        }
    }

    h() {
    }

    static void b(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // xn.i
    public void a(Activity activity) {
        if (!this.f87665b && this.f87664a.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new a(decorView));
        }
    }
}
