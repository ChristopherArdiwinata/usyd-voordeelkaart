package com.adyen.checkout.ui.core.internal.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.k;
import androidx.core.view.s0;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import v7.c;

/* JADX INFO: compiled from: AdyenSwipeToRevealLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\b\u0005*\u0002QU\u0018\u00002\u00020\u0001:\u00022\u001aB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\fJ\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u0016¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\fJ\u0017\u0010.\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010\fR\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u00103R\u0016\u00108\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010$\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010A\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010<R\u0014\u0010C\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010<R\u0016\u0010F\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010ER\u0016\u0010J\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010IR\u0016\u0010M\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010LR\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010NR\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ll30/j0;", "l", "()V", "Landroid/view/MotionEvent;", "event", "i", "(Landroid/view/MotionEvent;)V", "k", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "t", "r", "b", "onLayout", "(ZIIII)V", "onFinishInflate", "onAttachedToWindow", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "ev", "onInterceptTouchEvent", "computeScroll", "isDragLocked", "setDragLocked", "(Z)V", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$b;", "underlayListener", "setUnderlayListener", "(Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$b;)V", "m", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$a;", "onMainClickListener", "setOnMainClickListener", "(Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$a;)V", "j", "Landroid/view/View;", "a", "Landroid/view/View;", "underlayView", "mainView", "c", "Z", "isDragging", "d", "Landroid/graphics/Rect;", "e", "Landroid/graphics/Rect;", "rectMainDragged", "f", "rectMainNotDragged", "g", "rectUnderlayDragged", "h", "rectUnderlayNotDragged", "", "F", "dragDistance", "previousX", "Lv7/c;", "Lv7/c;", "dragHelper", "Landroidx/core/view/k;", "Landroidx/core/view/k;", "gestureDetector", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$b;", "n", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$a;", "com/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$d", "o", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$d;", "viewDragHelperCallback", "com/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$c", "p", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$c;", "gestureListener", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AdyenSwipeToRevealLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View underlayView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View mainView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private volatile boolean isDragging;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private volatile boolean isDragLocked;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Rect rectMainDragged;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Rect rectMainNotDragged;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Rect rectUnderlayDragged;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Rect rectUnderlayNotDragged;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private float dragDistance;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float previousX;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private v7.c dragHelper;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private k gestureDetector;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private b underlayListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private a onMainClickListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final d viewDragHelperCallback;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final c gestureListener;

    /* JADX INFO: compiled from: AdyenSwipeToRevealLayout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$a;", "", "Ll30/j0;", "a", "()V", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: AdyenSwipeToRevealLayout.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$b;", "", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;", "view", "Ll30/j0;", "a", "(Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;)V", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b {
        void a(AdyenSwipeToRevealLayout view);
    }

    /* JADX INFO: compiled from: AdyenSwipeToRevealLayout.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"com/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$c", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onDown", "(Landroid/view/MotionEvent;)Z", "e1", "e2", "", "distanceX", "distanceY", "onScroll", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "velocityX", "velocityY", "onFling", "Ll30/j0;", "onLongPress", "(Landroid/view/MotionEvent;)V", "onSingleTapConfirmed", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends GestureDetector.SimpleOnGestureListener {
        c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            s.i(e11, "e");
            AdyenSwipeToRevealLayout.this.isDragging = false;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            s.i(e22, "e2");
            AdyenSwipeToRevealLayout.this.isDragging = true;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            s.i(e11, "e");
            View view = AdyenSwipeToRevealLayout.this.mainView;
            View view2 = null;
            if (view == null) {
                s.y("mainView");
                view = null;
            }
            boolean z11 = false;
            boolean z12 = view.getRight() == AdyenSwipeToRevealLayout.this.rectMainNotDragged.right;
            float x11 = e11.getX();
            View view3 = AdyenSwipeToRevealLayout.this.mainView;
            if (view3 == null) {
                s.y("mainView");
                view3 = null;
            }
            if (x11 >= view3.getLeft()) {
                float x12 = e11.getX();
                View view4 = AdyenSwipeToRevealLayout.this.mainView;
                if (view4 == null) {
                    s.y("mainView");
                    view4 = null;
                }
                if (x12 <= view4.getRight()) {
                    float y11 = e11.getY();
                    View view5 = AdyenSwipeToRevealLayout.this.mainView;
                    if (view5 == null) {
                        s.y("mainView");
                        view5 = null;
                    }
                    if (y11 >= view5.getTop()) {
                        float y12 = e11.getY();
                        View view6 = AdyenSwipeToRevealLayout.this.mainView;
                        if (view6 == null) {
                            s.y("mainView");
                        } else {
                            view2 = view6;
                        }
                        if (y12 <= view2.getBottom()) {
                            z11 = true;
                        }
                    }
                }
            }
            if (z12 && z11 && !AdyenSwipeToRevealLayout.this.isDragLocked) {
                AdyenSwipeToRevealLayout.this.k();
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            s.i(e22, "e2");
            AdyenSwipeToRevealLayout.this.isDragging = true;
            if (AdyenSwipeToRevealLayout.this.getParent() == null) {
                return false;
            }
            AdyenSwipeToRevealLayout.this.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            s.i(e11, "e");
            View view = AdyenSwipeToRevealLayout.this.mainView;
            View view2 = null;
            if (view == null) {
                s.y("mainView");
                view = null;
            }
            boolean z11 = view.getRight() == AdyenSwipeToRevealLayout.this.rectMainNotDragged.right;
            float x11 = e11.getX();
            View view3 = AdyenSwipeToRevealLayout.this.mainView;
            if (view3 == null) {
                s.y("mainView");
                view3 = null;
            }
            if (x11 >= view3.getLeft()) {
                float x12 = e11.getX();
                View view4 = AdyenSwipeToRevealLayout.this.mainView;
                if (view4 == null) {
                    s.y("mainView");
                    view4 = null;
                }
                if (x12 <= view4.getRight()) {
                    float y11 = e11.getY();
                    View view5 = AdyenSwipeToRevealLayout.this.mainView;
                    if (view5 == null) {
                        s.y("mainView");
                        view5 = null;
                    }
                    if (y11 >= view5.getTop()) {
                        float y12 = e11.getY();
                        View view6 = AdyenSwipeToRevealLayout.this.mainView;
                        if (view6 == null) {
                            s.y("mainView");
                        } else {
                            view2 = view6;
                        }
                        if (y12 <= view2.getBottom()) {
                            if (z11) {
                                a aVar = AdyenSwipeToRevealLayout.this.onMainClickListener;
                                if (aVar != null) {
                                    aVar.a();
                                }
                            } else {
                                AdyenSwipeToRevealLayout.this.j();
                            }
                            return true;
                        }
                    }
                }
            }
            return super.onSingleTapConfirmed(e11);
        }
    }

    /* JADX INFO: compiled from: AdyenSwipeToRevealLayout.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"com/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout$d", "Lv7/c$c;", "Landroid/view/View;", "child", "", "pointerId", "", "m", "(Landroid/view/View;I)Z", "left", "dx", "a", "(Landroid/view/View;II)I", "releasedChild", "", "xvel", "yvel", "Ll30/j0;", "l", "(Landroid/view/View;FF)V", "edgeFlags", "f", "(II)V", "changedView", "top", "dy", "k", "(Landroid/view/View;IIII)V", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends c.AbstractC1180c {
        d() {
        }

        @Override // v7.c.AbstractC1180c
        public int a(View child, int left, int dx2) {
            s.i(child, "child");
            int iMin = Math.min(left, AdyenSwipeToRevealLayout.this.rectMainNotDragged.left);
            int i11 = AdyenSwipeToRevealLayout.this.rectMainNotDragged.left;
            View view = AdyenSwipeToRevealLayout.this.underlayView;
            if (view == null) {
                s.y("underlayView");
                view = null;
            }
            return Math.max(iMin, i11 - view.getWidth());
        }

        @Override // v7.c.AbstractC1180c
        public void f(int edgeFlags, int pointerId) {
            super.f(edgeFlags, pointerId);
            if (!AdyenSwipeToRevealLayout.this.isDragLocked && edgeFlags == 1) {
                v7.c cVar = AdyenSwipeToRevealLayout.this.dragHelper;
                View view = null;
                if (cVar == null) {
                    s.y("dragHelper");
                    cVar = null;
                }
                View view2 = AdyenSwipeToRevealLayout.this.mainView;
                if (view2 == null) {
                    s.y("mainView");
                } else {
                    view = view2;
                }
                cVar.b(view, pointerId);
            }
        }

        @Override // v7.c.AbstractC1180c
        public void k(View changedView, int left, int top, int dx2, int dy2) {
            s.i(changedView, "changedView");
            super.k(changedView, left, top, dx2, dy2);
            ViewCompat.a0(AdyenSwipeToRevealLayout.this);
        }

        @Override // v7.c.AbstractC1180c
        public void l(View releasedChild, float xvel, float yvel) {
            s.i(releasedChild, "releasedChild");
            int i11 = AdyenSwipeToRevealLayout.this.rectMainNotDragged.right;
            View view = AdyenSwipeToRevealLayout.this.underlayView;
            View view2 = null;
            if (view == null) {
                s.y("underlayView");
                view = null;
            }
            int width = i11 - (view.getWidth() / 2);
            View view3 = AdyenSwipeToRevealLayout.this.mainView;
            if (view3 == null) {
                s.y("mainView");
            } else {
                view2 = view3;
            }
            if (view2.getRight() < width) {
                AdyenSwipeToRevealLayout.this.k();
            } else {
                AdyenSwipeToRevealLayout.this.j();
            }
        }

        @Override // v7.c.AbstractC1180c
        public boolean m(View child, int pointerId) {
            s.i(child, "child");
            if (AdyenSwipeToRevealLayout.this.isDragLocked) {
                return false;
            }
            View view = AdyenSwipeToRevealLayout.this.mainView;
            v7.c cVar = null;
            if (view == null) {
                s.y("mainView");
                view = null;
            }
            if (!s.e(child, view)) {
                return false;
            }
            v7.c cVar2 = AdyenSwipeToRevealLayout.this.dragHelper;
            if (cVar2 == null) {
                s.y("dragHelper");
            } else {
                cVar = cVar2;
            }
            cVar.b(child, pointerId);
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdyenSwipeToRevealLayout(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void i(MotionEvent event) {
        if (event.getAction() == 0) {
            this.dragDistance = 0.0f;
        } else {
            this.dragDistance += Math.abs(event.getX() - this.previousX);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        v7.c cVar = this.dragHelper;
        View view = null;
        if (cVar == null) {
            s.y("dragHelper");
            cVar = null;
        }
        View view2 = this.mainView;
        if (view2 == null) {
            s.y("mainView");
        } else {
            view = view2;
        }
        Rect rect = this.rectMainDragged;
        cVar.J(view, rect.left, rect.top);
        ViewCompat.a0(this);
        b bVar = this.underlayListener;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    private final void l() {
        is.a aVar = new is.a(getContext());
        if (aVar.f()) {
            int iD = aVar.d(aVar.e(this) - 44.0f);
            View view = this.mainView;
            if (view == null) {
                s.y("mainView");
                view = null;
            }
            view.setBackgroundColor(iD);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        v7.c cVar = this.dragHelper;
        if (cVar == null) {
            s.y("dragHelper");
            cVar = null;
        }
        if (cVar.k(true)) {
            ViewCompat.a0(this);
        }
    }

    public final void j() {
        v7.c cVar = this.dragHelper;
        View view = null;
        if (cVar == null) {
            s.y("dragHelper");
            cVar = null;
        }
        View view2 = this.mainView;
        if (view2 == null) {
            s.y("mainView");
        } else {
            view = view2;
        }
        Rect rect = this.rectMainNotDragged;
        cVar.J(view, rect.left, rect.top);
        ViewCompat.a0(this);
    }

    public final void m() {
        this.underlayListener = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        l();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() != 2) {
            throw new CheckoutException(AdyenSwipeToRevealLayout.class.getSimpleName() + " must contain two children.", null, 2, null);
        }
        View childAt = getChildAt(1);
        s.h(childAt, "getChildAt(...)");
        this.mainView = childAt;
        View childAt2 = getChildAt(0);
        s.h(childAt2, "getChildAt(...)");
        this.underlayView = childAt2;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.s.i(r9, r0)
            androidx.core.view.k r0 = r8.gestureDetector
            r0.a(r9)
            v7.c r0 = r8.dragHelper
            java.lang.String r1 = "dragHelper"
            r2 = 0
            if (r0 != 0) goto L15
            kotlin.jvm.internal.s.y(r1)
            r0 = r2
        L15:
            r0.A(r9)
            r8.i(r9)
            v7.c r0 = r8.dragHelper
            if (r0 != 0) goto L23
            kotlin.jvm.internal.s.y(r1)
            r0 = r2
        L23:
            int r0 = r0.v()
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L31
            boolean r0 = r8.isDragging
            if (r0 == 0) goto L31
            r0 = r4
            goto L32
        L31:
            r0 = r3
        L32:
            float r5 = r9.getX()
            android.view.View r6 = r8.mainView
            java.lang.String r7 = "mainView"
            if (r6 != 0) goto L40
            kotlin.jvm.internal.s.y(r7)
            r6 = r2
        L40:
            int r6 = r6.getRight()
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 < 0) goto L9d
            float r5 = r9.getX()
            android.view.View r6 = r8.mainView
            if (r6 != 0) goto L55
            kotlin.jvm.internal.s.y(r7)
            r6 = r2
        L55:
            int r6 = r6.getLeft()
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 > 0) goto L9d
            float r5 = r9.getY()
            android.view.View r6 = r8.mainView
            if (r6 != 0) goto L6a
            kotlin.jvm.internal.s.y(r7)
            r6 = r2
        L6a:
            int r6 = r6.getTop()
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 < 0) goto L9d
            float r5 = r9.getY()
            android.view.View r6 = r8.mainView
            if (r6 != 0) goto L7f
            kotlin.jvm.internal.s.y(r7)
            r6 = r2
        L7f:
            int r6 = r6.getBottom()
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 > 0) goto L9d
            float r5 = r8.dragDistance
            v7.c r6 = r8.dragHelper
            if (r6 != 0) goto L92
            kotlin.jvm.internal.s.y(r1)
            r6 = r2
        L92:
            int r6 = r6.u()
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L9d
            r5 = r4
            goto L9e
        L9d:
            r5 = r3
        L9e:
            v7.c r6 = r8.dragHelper
            if (r6 != 0) goto La6
            kotlin.jvm.internal.s.y(r1)
            goto La7
        La6:
            r2 = r6
        La7:
            int r1 = r2.v()
            r2 = 2
            if (r1 != r2) goto Lb0
            r1 = r4
            goto Lb1
        Lb0:
            r1 = r3
        Lb1:
            float r9 = r9.getX()
            r8.previousX = r9
            if (r5 != 0) goto Lbe
            if (r1 != 0) goto Lbd
            if (r0 == 0) goto Lbe
        Lbd:
            return r4
        Lbe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.ui.core.internal.ui.view.AdyenSwipeToRevealLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        for (View view : s0.a(this)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (layoutParams.height == -1) {
                measuredHeight = ((b11 - t11) - getPaddingTop()) - getPaddingBottom();
                layoutParams.height = measuredHeight;
            }
            if (layoutParams.width == -1) {
                measuredWidth = ((r11 - l11) - getPaddingLeft()) - getPaddingRight();
                layoutParams.width = measuredWidth;
            }
            int iMax = Math.max(((r11 - measuredWidth) - getPaddingRight()) - l11, getPaddingLeft());
            int iMax2 = Math.max((r11 - l11) - getPaddingRight(), getPaddingLeft());
            int iMax3 = Math.max(measuredHeight + getPaddingTop(), Math.max((b11 - t11) - getPaddingBottom(), 0));
            view.layout(iMax, Math.min(getPaddingTop(), iMax3), iMax2, iMax3);
        }
        Rect rect = this.rectMainNotDragged;
        View view2 = this.mainView;
        View view3 = null;
        if (view2 == null) {
            s.y("mainView");
            view2 = null;
        }
        int left = view2.getLeft();
        View view4 = this.mainView;
        if (view4 == null) {
            s.y("mainView");
            view4 = null;
        }
        int top = view4.getTop();
        View view5 = this.mainView;
        if (view5 == null) {
            s.y("mainView");
            view5 = null;
        }
        int right = view5.getRight();
        View view6 = this.mainView;
        if (view6 == null) {
            s.y("mainView");
            view6 = null;
        }
        rect.set(left, top, right, view6.getBottom());
        Rect rect2 = this.rectUnderlayNotDragged;
        View view7 = this.underlayView;
        if (view7 == null) {
            s.y("underlayView");
            view7 = null;
        }
        int left2 = view7.getLeft();
        View view8 = this.underlayView;
        if (view8 == null) {
            s.y("underlayView");
            view8 = null;
        }
        int top2 = view8.getTop();
        View view9 = this.underlayView;
        if (view9 == null) {
            s.y("underlayView");
            view9 = null;
        }
        int right2 = view9.getRight();
        View view10 = this.underlayView;
        if (view10 == null) {
            s.y("underlayView");
            view10 = null;
        }
        rect2.set(left2, top2, right2, view10.getBottom());
        Rect rect3 = this.rectMainDragged;
        int i11 = this.rectMainNotDragged.left;
        View view11 = this.underlayView;
        if (view11 == null) {
            s.y("underlayView");
            view11 = null;
        }
        int width = i11 - view11.getWidth();
        Rect rect4 = this.rectMainNotDragged;
        int i12 = rect4.top;
        int i13 = rect4.left;
        View view12 = this.mainView;
        if (view12 == null) {
            s.y("mainView");
            view12 = null;
        }
        int width2 = i13 + view12.getWidth();
        View view13 = this.underlayView;
        if (view13 == null) {
            s.y("underlayView");
            view13 = null;
        }
        int width3 = width2 - view13.getWidth();
        int i14 = this.rectMainNotDragged.top;
        View view14 = this.mainView;
        if (view14 == null) {
            s.y("mainView");
            view14 = null;
        }
        rect3.set(width, i12, width3, i14 + view14.getHeight());
        Rect rect5 = this.rectUnderlayDragged;
        Rect rect6 = this.rectUnderlayNotDragged;
        int i15 = rect6.left;
        int i16 = rect6.top;
        View view15 = this.underlayView;
        if (view15 == null) {
            s.y("underlayView");
            view15 = null;
        }
        int width4 = view15.getWidth() + i15;
        int i17 = this.rectUnderlayNotDragged.top;
        View view16 = this.underlayView;
        if (view16 == null) {
            s.y("underlayView");
        } else {
            view3 = view16;
        }
        rect5.set(i15, i16, width4, i17 + view3.getHeight());
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int iMax = 0;
        int iMax2 = 0;
        for (View view : s0.a(this)) {
            measureChild(view, widthMeasureSpec, heightMeasureSpec);
            if (iMax < view.getMeasuredHeight()) {
                iMax = view.getMeasuredHeight();
            }
            if (iMax2 < view.getMeasuredWidth()) {
                iMax2 = view.getMeasuredWidth();
            }
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, mode2);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, mode);
        int size = View.MeasureSpec.getSize(iMakeMeasureSpec);
        int size2 = View.MeasureSpec.getSize(iMakeMeasureSpec2);
        for (View view2 : s0.a(this)) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.height == -1) {
                    view2.setMinimumHeight(size);
                }
                if (layoutParams.width == -1) {
                    view2.setMinimumWidth(size2);
                }
            }
            measureChild(view2, iMakeMeasureSpec2, iMakeMeasureSpec);
            iMax2 = Math.max(view2.getMeasuredWidth(), iMax2);
            iMax = Math.max(view2.getMeasuredHeight(), iMax);
        }
        int paddingTop = iMax + getPaddingTop() + getPaddingBottom();
        int paddingLeft = iMax2 + getPaddingLeft() + getPaddingRight();
        if (mode != 1073741824 && getLayoutParams().width != -1) {
            if (mode == Integer.MIN_VALUE) {
                Math.min(size2, paddingLeft);
            }
            size2 = paddingLeft;
        }
        if (mode2 != 1073741824 && getLayoutParams().height != -1) {
            if (mode2 == Integer.MIN_VALUE) {
                Math.min(size, paddingTop);
            }
            size = paddingTop;
        }
        setMeasuredDimension(size2, size);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        s.i(event, "event");
        this.gestureDetector.a(event);
        v7.c cVar = this.dragHelper;
        if (cVar == null) {
            s.y("dragHelper");
            cVar = null;
        }
        cVar.A(event);
        return true;
    }

    public final void setDragLocked(boolean isDragLocked) {
        this.isDragLocked = isDragLocked;
    }

    public final void setOnMainClickListener(a onMainClickListener) {
        this.onMainClickListener = onMainClickListener;
    }

    public final void setUnderlayListener(b underlayListener) {
        s.i(underlayListener, "underlayListener");
        this.underlayListener = underlayListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdyenSwipeToRevealLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ AdyenSwipeToRevealLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdyenSwipeToRevealLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        this.rectMainDragged = new Rect();
        this.rectMainNotDragged = new Rect();
        this.rectUnderlayDragged = new Rect();
        this.rectUnderlayNotDragged = new Rect();
        this.previousX = -1.0f;
        d dVar = new d();
        this.viewDragHelperCallback = dVar;
        c cVar = new c();
        this.gestureListener = cVar;
        v7.c cVarL = v7.c.l(this, 1.0f, dVar);
        s.h(cVarL, "create(...)");
        this.dragHelper = cVarL;
        if (cVarL == null) {
            s.y("dragHelper");
            cVarL = null;
        }
        cVarL.G(15);
        this.gestureDetector = new k(context, cVar);
    }
}
