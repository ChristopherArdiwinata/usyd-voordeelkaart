package fu;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import gu.a;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import jq.c;

/* JADX INFO: compiled from: TokenRefreshManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f30709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gu.a f30710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f30711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f30712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile long f30713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f30714f;

    /* JADX INFO: compiled from: TokenRefreshManager.java */
    class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f30715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ gu.a f30716b;

        a(l lVar, gu.a aVar) {
            this.f30715a = lVar;
            this.f30716b = aVar;
        }

        @Override // jq.c.a
        public void a(boolean z11) {
            r.this.f30711c = z11;
            if (z11) {
                this.f30715a.c();
            } else if (r.this.g()) {
                this.f30715a.f(r.this.f30713e - this.f30716b.a());
            }
        }
    }

    r(@NonNull Context context, @NonNull i iVar, @du.c Executor executor, @du.b ScheduledExecutorService scheduledExecutorService) {
        this((Context) kq.q.l(context), new l((i) kq.q.l(iVar), executor, scheduledExecutorService), new a.C0460a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return this.f30714f && !this.f30711c && this.f30712d > 0 && this.f30713e != -1;
    }

    public void d(@NonNull eu.c cVar) {
        b bVarD = cVar instanceof b ? (b) cVar : b.d(cVar.b());
        this.f30713e = bVarD.h() + ((long) (bVarD.f() * 0.5d)) + 300000;
        if (this.f30713e > bVarD.a()) {
            this.f30713e = bVarD.a() - 60000;
        }
        if (g()) {
            this.f30709a.f(this.f30713e - this.f30710b.a());
        }
    }

    public void e(int i11) {
        if (this.f30712d == 0 && i11 > 0) {
            this.f30712d = i11;
            if (g()) {
                this.f30709a.f(this.f30713e - this.f30710b.a());
            }
        } else if (this.f30712d > 0 && i11 == 0) {
            this.f30709a.c();
        }
        this.f30712d = i11;
    }

    public void f(boolean z11) {
        this.f30714f = z11;
    }

    r(Context context, l lVar, gu.a aVar) {
        this.f30709a = lVar;
        this.f30710b = aVar;
        this.f30713e = -1L;
        jq.c.c((Application) context.getApplicationContext());
        jq.c.b().a(new a(lVar, aVar));
    }
}
