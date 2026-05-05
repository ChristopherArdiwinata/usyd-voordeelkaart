package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: GestureDetectorCompat.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GestureDetector f6648a;

    public k(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public boolean a(MotionEvent motionEvent) {
        return this.f6648a.onTouchEvent(motionEvent);
    }

    public k(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f6648a = new GestureDetector(context, onGestureListener, handler);
    }
}
