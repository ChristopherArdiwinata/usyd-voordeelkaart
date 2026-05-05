package bo;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import fo.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ViewTarget.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class i<T extends View, Z> extends bo.a<Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f10614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f10615g = com.bumptech.glide.h.f14008a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f10616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f10618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10620e;

    /* JADX INFO: compiled from: ViewTarget.java */
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f10621e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f10622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<g> f10623b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f10624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0168a f10625d;

        /* JADX INFO: renamed from: bo.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0168a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f10626a;

            ViewTreeObserverOnPreDrawListenerC0168a(@NonNull a aVar) {
                this.f10626a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f10626a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(@NonNull View view) {
            this.f10622a = view;
        }

        private static int c(@NonNull Context context) {
            if (f10621e == null) {
                Display defaultDisplay = ((WindowManager) k.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f10621e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f10621e.intValue();
        }

        private int e(int i11, int i12, int i13) {
            int i14 = i12 - i13;
            if (i14 > 0) {
                return i14;
            }
            if (this.f10624c && this.f10622a.isLayoutRequested()) {
                return 0;
            }
            int i15 = i11 - i13;
            if (i15 > 0) {
                return i15;
            }
            if (this.f10622a.isLayoutRequested() || i12 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f10622a.getContext());
        }

        private int f() {
            int paddingTop = this.f10622a.getPaddingTop() + this.f10622a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f10622a.getLayoutParams();
            return e(this.f10622a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f10622a.getPaddingLeft() + this.f10622a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f10622a.getLayoutParams();
            return e(this.f10622a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i11) {
            return i11 > 0 || i11 == Integer.MIN_VALUE;
        }

        private boolean i(int i11, int i12) {
            return h(i11) && h(i12);
        }

        private void j(int i11, int i12) {
            Iterator it = new ArrayList(this.f10623b).iterator();
            while (it.hasNext()) {
                ((g) it.next()).f(i11, i12);
            }
        }

        void a() {
            if (this.f10623b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f10622a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f10625d);
            }
            this.f10625d = null;
            this.f10623b.clear();
        }

        void d(@NonNull g gVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                gVar.f(iG, iF);
                return;
            }
            if (!this.f10623b.contains(gVar)) {
                this.f10623b.add(gVar);
            }
            if (this.f10625d == null) {
                ViewTreeObserver viewTreeObserver = this.f10622a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0168a viewTreeObserverOnPreDrawListenerC0168a = new ViewTreeObserverOnPreDrawListenerC0168a(this);
                this.f10625d = viewTreeObserverOnPreDrawListenerC0168a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0168a);
            }
        }

        void k(@NonNull g gVar) {
            this.f10623b.remove(gVar);
        }
    }

    public i(@NonNull T t11) {
        this.f10616a = (T) k.e(t11);
        this.f10617b = new a(t11);
    }

    private Object a() {
        return this.f10616a.getTag(f10615g);
    }

    private void h() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f10618c;
        if (onAttachStateChangeListener == null || this.f10620e) {
            return;
        }
        this.f10616a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f10620e = true;
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f10618c;
        if (onAttachStateChangeListener == null || !this.f10620e) {
            return;
        }
        this.f10616a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f10620e = false;
    }

    private void n(Object obj) {
        f10614f = true;
        this.f10616a.setTag(f10615g, obj);
    }

    @Override // bo.h
    public ao.e b() {
        Object objA = a();
        if (objA == null) {
            return null;
        }
        if (objA instanceof ao.e) {
            return (ao.e) objA;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // bo.h
    public void c(@NonNull g gVar) {
        this.f10617b.d(gVar);
    }

    @Override // bo.a, bo.h
    public void e(Drawable drawable) {
        super.e(drawable);
        h();
    }

    @Override // bo.a, bo.h
    public void f(Drawable drawable) {
        super.f(drawable);
        this.f10617b.b();
        if (this.f10619d) {
            return;
        }
        j();
    }

    @Override // bo.h
    public void g(@NonNull g gVar) {
        this.f10617b.k(gVar);
    }

    @Override // bo.h
    public void m(ao.e eVar) {
        n(eVar);
    }

    public String toString() {
        return "Target for: " + this.f10616a;
    }
}
