package d0;

import androidx.view.b0;
import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import h70.x;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: PredictiveBackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012(\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u0010\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u001bR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001c8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"Ld0/j;", "", "Lf70/o0;", "scope", "", "isPredictiveBack", "Lkotlin/Function2;", "Li70/g;", "Landroidx/activity/b;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "onBack", "Landroidx/activity/b0;", "callback", "<init>", "(Lf70/o0;ZLz30/p;Landroidx/activity/b0;)V", "backEvent", "Lh70/k;", "e", "(Landroidx/activity/b;)Ljava/lang/Object;", "b", "()Z", "a", "()V", "Z", "d", "f", "(Z)V", "Lh70/g;", "Lh70/g;", "c", "()Lh70/g;", "channel", "Lf70/b2;", "Lf70/b2;", "getJob", "()Lf70/b2;", "job", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean isPredictiveBack;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h70.g<androidx.view.b> channel = h70.j.b(-2, h70.a.SUSPEND, null, 4, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b2 job;

    /* JADX INFO: compiled from: PredictiveBackHandler.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.activity.compose.OnBackInstance$job$1", f = "PredictiveBackHandler.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMinor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f22964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f22965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b0 f22966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<i70.g<androidx.view.b>, Continuation<? super j0>, Object> f22967d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j f22968e;

        /* JADX INFO: renamed from: d0.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PredictiveBackHandler.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.activity.compose.OnBackInstance$job$1$1", f = "PredictiveBackHandler.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li70/h;", "Landroidx/activity/b;", "", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
        static final class C0316a extends m implements q<i70.h<? super androidx.view.b>, Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f22969a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.j0 f22970b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0316a(kotlin.jvm.internal.j0 j0Var, Continuation<? super C0316a> continuation) {
                super(3, continuation);
                this.f22970b = j0Var;
            }

            @Override // z30.q
            public final Object invoke(i70.h<? super androidx.view.b> hVar, Throwable th2, Continuation<? super j0> continuation) {
                return new C0316a(this.f22970b, continuation).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f22969a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f22970b.f45117a = true;
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(b0 b0Var, p<? super i70.g<androidx.view.b>, ? super Continuation<? super j0>, ? extends Object> pVar, j jVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22966c = b0Var;
            this.f22967d = pVar;
            this.f22968e = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22966c, this.f22967d, this.f22968e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            kotlin.jvm.internal.j0 j0Var;
            Object objF = q30.b.f();
            int i11 = this.f22965b;
            if (i11 == 0) {
                v.b(obj);
                if (this.f22966c.getIsEnabled()) {
                    kotlin.jvm.internal.j0 j0Var2 = new kotlin.jvm.internal.j0();
                    p<i70.g<androidx.view.b>, Continuation<? super j0>, Object> pVar = this.f22967d;
                    i70.g<androidx.view.b> gVarO = i70.i.O(i70.i.o(this.f22968e.c()), new C0316a(j0Var2, null));
                    this.f22964a = j0Var2;
                    this.f22965b = 1;
                    if (pVar.invoke(gVarO, this) == objF) {
                        return objF;
                    }
                    j0Var = j0Var2;
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j0Var = (kotlin.jvm.internal.j0) this.f22964a;
            v.b(obj);
            if (!j0Var.f45117a) {
                throw new IllegalStateException("You must collect the progress flow");
            }
            return j0.f45804a;
        }
    }

    public j(o0 o0Var, boolean z11, p<? super i70.g<androidx.view.b>, ? super Continuation<? super j0>, ? extends Object> pVar, b0 b0Var) {
        this.isPredictiveBack = z11;
        this.job = f70.k.d(o0Var, null, null, new a(b0Var, pVar, this, null), 3, null);
    }

    public final void a() {
        this.channel.k(new CancellationException("onBack cancelled"));
        b2.a.a(this.job, null, 1, null);
    }

    public final boolean b() {
        return x.a.a(this.channel, null, 1, null);
    }

    public final h70.g<androidx.view.b> c() {
        return this.channel;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsPredictiveBack() {
        return this.isPredictiveBack;
    }

    public final Object e(androidx.view.b backEvent) {
        return this.channel.a(backEvent);
    }

    public final void f(boolean z11) {
        this.isPredictiveBack = z11;
    }
}
