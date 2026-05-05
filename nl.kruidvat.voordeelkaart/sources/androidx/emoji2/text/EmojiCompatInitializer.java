package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.emoji2.text.e;
import androidx.view.InterfaceC1403j;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public class EmojiCompatInitializer implements ja.a<Boolean> {

    class a implements InterfaceC1403j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f6811a;

        a(Lifecycle lifecycle) {
            this.f6811a = lifecycle;
        }

        @Override // androidx.view.InterfaceC1403j
        public void onResume(@NonNull LifecycleOwner lifecycleOwner) {
            EmojiCompatInitializer.this.c();
            this.f6811a.d(this);
        }
    }

    static class b extends e.c {
        protected b(Context context) {
            super(new c(context));
            b(1);
        }
    }

    static class c implements e.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6813a;

        class a extends e.i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e.i f6814a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ThreadPoolExecutor f6815b;

            a(e.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f6814a = iVar;
                this.f6815b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.e.i
            public void a(Throwable th2) {
                try {
                    this.f6814a.a(th2);
                } finally {
                    this.f6815b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.e.i
            public void b(@NonNull m mVar) {
                try {
                    this.f6814a.b(mVar);
                } finally {
                    this.f6815b.shutdown();
                }
            }
        }

        c(Context context) {
            this.f6813a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.e.h
        public void a(@NonNull final e.i iVar) {
            final ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.b.b("EmojiCompatInitializer");
            threadPoolExecutorB.execute(new Runnable() { // from class: androidx.emoji2.text.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6855a.c(iVar, threadPoolExecutorB);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c(@NonNull e.i iVar, @NonNull ThreadPoolExecutor threadPoolExecutor) {
            try {
                j jVarA = androidx.emoji2.text.c.a(this.f6813a);
                if (jVarA == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                jVarA.c(threadPoolExecutor);
                jVarA.a().a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th2) {
                iVar.a(th2);
                threadPoolExecutor.shutdown();
            }
        }
    }

    static class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j7.j.a("EmojiCompat.EmojiCompatInitializer.run");
                if (e.k()) {
                    e.c().n();
                }
            } finally {
                j7.j.b();
            }
        }
    }

    @Override // ja.a
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean create(@NonNull Context context) {
        e.j(new b(context));
        b(context);
        return Boolean.TRUE;
    }

    void b(@NonNull Context context) {
        Lifecycle lifecycle = ((LifecycleOwner) androidx.startup.a.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new a(lifecycle));
    }

    void c() {
        androidx.emoji2.text.b.c().postDelayed(new d(), 500L);
    }

    @Override // ja.a
    @NonNull
    public List<Class<? extends ja.a<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
