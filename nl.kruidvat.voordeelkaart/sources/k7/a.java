package k7;

import android.graphics.Typeface;
import java.util.concurrent.Executor;
import k7.f;
import k7.g;

/* JADX INFO: compiled from: CallbackWrapper.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f43311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f43312b;

    /* JADX INFO: renamed from: k7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackWrapper.java */
    class RunnableC0619a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f43313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f43314b;

        RunnableC0619a(g.c cVar, Typeface typeface) {
            this.f43313a = cVar;
            this.f43314b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43313a.b(this.f43314b);
        }
    }

    /* JADX INFO: compiled from: CallbackWrapper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f43316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f43317b;

        b(g.c cVar, int i11) {
            this.f43316a = cVar;
            this.f43317b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43316a.a(this.f43317b);
        }
    }

    a(g.c cVar, Executor executor) {
        this.f43311a = cVar;
        this.f43312b = executor;
    }

    private void a(int i11) {
        this.f43312b.execute(new b(this.f43311a, i11));
    }

    private void c(Typeface typeface) {
        this.f43312b.execute(new RunnableC0619a(this.f43311a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f43347a);
        } else {
            a(eVar.f43348b);
        }
    }
}
