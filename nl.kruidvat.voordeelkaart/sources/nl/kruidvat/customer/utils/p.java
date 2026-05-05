package nl.kruidvat.customer.utils;

import com.adyen.threeds2.R;
import f70.b2;
import f70.e2;
import f70.y0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DelayedJob.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0003R\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnl/kruidvat/customer/utils/p;", "", "<init>", "()V", "Lf70/o0;", "coroutineScope", "", "delay", "Lkotlin/Function0;", "Ll30/j0;", "action", "c", "(Lf70/o0;JLz30/a;)V", "a", "b", "Lf70/b2;", "Lf70/b2;", "getJob", "()Lf70/b2;", "setJob", "(Lf70/b2;)V", "job", "Lz30/a;", "getAction", "()Lz30/a;", "setAction", "(Lz30/a;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b2 job = e2.b(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private z30.a<l30.j0> action;

    /* JADX INFO: compiled from: DelayedJob.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.utils.DelayedJob$run$1", f = "DelayedJob.kt", l = {16}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f54887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f54888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p f54889d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j11, z30.a<l30.j0> aVar, p pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f54887b = j11;
            this.f54888c = aVar;
            this.f54889d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f54887b, this.f54888c, this.f54889d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54886a;
            if (i11 == 0) {
                l30.v.b(obj);
                long j11 = this.f54887b;
                this.f54886a = 1;
                if (y0.b(j11, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            this.f54888c.invoke();
            this.f54889d.a();
            return l30.j0.f45804a;
        }
    }

    public static /* synthetic */ void d(p pVar, f70.o0 o0Var, long j11, z30.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        pVar.c(o0Var, j11, aVar);
    }

    public final void a() {
        b2.a.a(this.job, null, 1, null);
        this.job = e2.b(null, 1, null);
        this.action = null;
    }

    public final void b() {
        if (this.job.e()) {
            b2.a.a(this.job, null, 1, null);
            z30.a<l30.j0> aVar = this.action;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    public final void c(f70.o0 coroutineScope, long delay, z30.a<l30.j0> action) {
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(action, "action");
        a();
        this.action = action;
        f70.k.d(coroutineScope, this.job, null, new a(delay, action, this, null), 2, null);
    }
}
