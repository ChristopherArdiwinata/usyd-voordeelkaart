package ls;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: compiled from: MaterialBackOrchestrator.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f48809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final ls.b f48810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final View f48811c;

    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private OnBackInvokedCallback f48812a;

        private b() {
        }

        @Override // ls.c.d
        public void a(@NonNull View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f48812a == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f48812a);
            this.f48812a = null;
        }

        @Override // ls.c.d
        public void b(@NonNull ls.b bVar, @NonNull View view, boolean z11) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f48812a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackC = c(bVar);
                this.f48812a = onBackInvokedCallbackC;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z11 ? 1000000 : 0, onBackInvokedCallbackC);
            }
        }

        OnBackInvokedCallback c(@NonNull final ls.b bVar) {
            Objects.requireNonNull(bVar);
            return new OnBackInvokedCallback() { // from class: ls.d
                public final void onBackInvoked() {
                    bVar.d();
                }
            };
        }

        boolean d() {
            return this.f48812a != null;
        }
    }

    /* JADX INFO: renamed from: ls.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    private static class C0715c extends b {

        /* JADX INFO: renamed from: ls.c$c$a */
        /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
        class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ls.b f48813a;

            a(ls.b bVar) {
                this.f48813a = bVar;
            }

            public void onBackCancelled() {
                if (C0715c.this.d()) {
                    this.f48813a.a();
                }
            }

            public void onBackInvoked() {
                this.f48813a.d();
            }

            public void onBackProgressed(@NonNull BackEvent backEvent) {
                if (C0715c.this.d()) {
                    this.f48813a.c(new androidx.view.b(backEvent));
                }
            }

            public void onBackStarted(@NonNull BackEvent backEvent) {
                if (C0715c.this.d()) {
                    this.f48813a.b(new androidx.view.b(backEvent));
                }
            }
        }

        private C0715c() {
            super();
        }

        @Override // ls.c.b
        OnBackInvokedCallback c(@NonNull ls.b bVar) {
            return new a(bVar);
        }
    }

    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    private interface d {
        void a(@NonNull View view);

        void b(@NonNull ls.b bVar, @NonNull View view, boolean z11);
    }

    public <T extends View & ls.b> c(@NonNull T t11) {
        this(t11, t11);
    }

    private static d a() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            return new C0715c();
        }
        if (i11 >= 33) {
            return new b();
        }
        return null;
    }

    private void c(boolean z11) {
        d dVar = this.f48809a;
        if (dVar != null) {
            dVar.b(this.f48810b, this.f48811c, z11);
        }
    }

    public void b() {
        c(false);
    }

    public void d() {
        d dVar = this.f48809a;
        if (dVar != null) {
            dVar.a(this.f48811c);
        }
    }

    public c(@NonNull ls.b bVar, @NonNull View view) {
        this.f48809a = a();
        this.f48810b = bVar;
        this.f48811c = view;
    }
}
