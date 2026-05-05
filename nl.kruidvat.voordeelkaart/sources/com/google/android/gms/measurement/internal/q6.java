package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class q6 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f16554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ s6 f16556d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q6(s6 s6Var, Runnable runnable, boolean z11, String str) {
        super(runnable, null);
        Objects.requireNonNull(s6Var);
        this.f16556d = s6Var;
        kq.q.l(str);
        long andIncrement = s6.f16630k.getAndIncrement();
        this.f16553a = andIncrement;
        this.f16555c = str;
        this.f16554b = z11;
        if (andIncrement == Long.MAX_VALUE) {
            s6Var.f16952a.a().o().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(@NonNull Object obj) {
        q6 q6Var = (q6) obj;
        boolean z11 = q6Var.f16554b;
        boolean z12 = this.f16554b;
        if (z12 != z11) {
            return !z12 ? 1 : -1;
        }
        long j11 = this.f16553a;
        long j12 = q6Var.f16553a;
        if (j11 < j12) {
            return -1;
        }
        if (j11 > j12) {
            return 1;
        }
        this.f16556d.f16952a.a().p().b("Two tasks share the same index. index", Long.valueOf(j11));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th2) {
        this.f16556d.f16952a.a().o().b(this.f16555c, th2);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q6(s6 s6Var, Callable callable, boolean z11, String str) {
        super(callable);
        Objects.requireNonNull(s6Var);
        this.f16556d = s6Var;
        kq.q.l("Task exception on worker thread");
        long andIncrement = s6.f16630k.getAndIncrement();
        this.f16553a = andIncrement;
        this.f16555c = "Task exception on worker thread";
        this.f16554b = z11;
        if (andIncrement == Long.MAX_VALUE) {
            s6Var.f16952a.a().o().a("Tasks index overflow");
        }
    }
}
