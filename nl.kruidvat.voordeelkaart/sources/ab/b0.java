package ab;

import android.content.Context;
import android.os.Build;
import com.adyen.threeds2.R;
import f70.o0;
import f70.t1;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import sa.q1;
import za.i0;

/* JADX INFO: compiled from: WorkForeground.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a8\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroid/content/Context;", "context", "Lza/i0;", "spec", "Landroidx/work/c;", "worker", "Lra/l;", "foregroundUpdater", "Lbb/b;", "taskExecutor", "Ll30/j0;", "b", "(Landroid/content/Context;Lza/i0;Landroidx/work/c;Lra/l;Lbb/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1319a;

    /* JADX INFO: compiled from: WorkForeground.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", f = "WorkForeground.kt", l = {R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle, 50}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lf70/o0;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super Void>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f1321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i0 f1322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ra.l f1323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f1324e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.work.c cVar, i0 i0Var, ra.l lVar, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1321b = cVar;
            this.f1322c = i0Var;
            this.f1323d = lVar;
            this.f1324e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1321b, this.f1322c, this.f1323d, this.f1324e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super Void> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = q30.b.f();
            int i11 = this.f1320a;
            if (i11 == 0) {
                l30.v.b(obj);
                com.google.common.util.concurrent.f<ra.k> fVarD = this.f1321b.d();
                kotlin.jvm.internal.s.h(fVarD, "getForegroundInfoAsync(...)");
                androidx.work.c cVar = this.f1321b;
                this.f1320a = 1;
                obj = q1.d(fVarD, cVar, this);
                if (obj != objF) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            ra.k kVar = (ra.k) obj;
            if (kVar == null) {
                throw new IllegalStateException("Worker was marked important (" + this.f1322c.workerClassName + ") but did not provide ForegroundInfo");
            }
            String str = b0.f1319a;
            i0 i0Var = this.f1322c;
            ra.w.e().a(str, "Updating notification for " + i0Var.workerClassName);
            com.google.common.util.concurrent.f<Void> fVarA = this.f1323d.a(this.f1324e, this.f1321b.e(), kVar);
            kotlin.jvm.internal.s.h(fVarA, "setForegroundAsync(...)");
            this.f1320a = 2;
            Object objB = androidx.concurrent.futures.e.b(fVarA, this);
            return objB == objF ? objF : objB;
        }
    }

    static {
        String strI = ra.w.i("WorkForegroundRunnable");
        kotlin.jvm.internal.s.h(strI, "tagWithPrefix(...)");
        f1319a = strI;
    }

    public static final Object b(Context context, i0 i0Var, androidx.work.c cVar, ra.l lVar, bb.b bVar, Continuation<? super j0> continuation) {
        if (!i0Var.expedited || Build.VERSION.SDK_INT >= 31) {
            return j0.f45804a;
        }
        Executor executorA = bVar.a();
        kotlin.jvm.internal.s.h(executorA, "getMainThreadExecutor(...)");
        Object objG = f70.i.g(t1.b(executorA), new a(cVar, i0Var, lVar, context, null), continuation);
        return objG == q30.b.f() ? objG : j0.f45804a;
    }
}
