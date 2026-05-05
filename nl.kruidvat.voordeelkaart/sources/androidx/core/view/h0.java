package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f6639a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f6640a;

        a(View view) {
            this.f6640a = view;
        }

        @Override // androidx.core.view.h0.c
        void a() {
            View view = this.f6640a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f6640a.getWindowToken(), 0);
            }
        }

        @Override // androidx.core.view.h0.c
        void b() {
            final View viewFindViewById = this.f6640a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f6640a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.g0
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    private static class c {
        c() {
        }

        void a() {
            throw null;
        }

        void b() {
            throw null;
        }
    }

    public h0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f6639a = new b(view);
        } else {
            this.f6639a = new a(view);
        }
    }

    public void a() {
        this.f6639a.a();
    }

    public void b() {
        this.f6639a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    static class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f6641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsetsController f6642c;

        b(View view) {
            super(view);
            this.f6641b = view;
        }

        @Override // androidx.core.view.h0.a, androidx.core.view.h0.c
        void a() {
            View view;
            WindowInsetsController windowInsetsController = this.f6642c;
            if (windowInsetsController == null) {
                View view2 = this.f6641b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.i0
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i11) {
                    atomicBoolean.set((i11 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f6641b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f6641b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // androidx.core.view.h0.a, androidx.core.view.h0.c
        void b() {
            View view = this.f6641b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f6642c;
            if (windowInsetsController == null) {
                View view2 = this.f6641b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.b();
        }

        b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f6642c = windowInsetsController;
        }
    }

    @Deprecated
    h0(WindowInsetsController windowInsetsController) {
        this.f6639a = new b(windowInsetsController);
    }
}
