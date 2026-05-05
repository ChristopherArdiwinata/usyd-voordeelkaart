package va;

import android.content.Context;
import android.net.ConnectivityManager;
import com.adyen.threeds2.R;
import f70.b2;
import f70.k0;
import f70.o0;
import f70.p0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ra.w;
import z30.p;
import za.i0;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010*$\b\u0002\u0010\u0015\"\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¨\u0006\u0016"}, d2 = {"Lva/m;", "Lza/i0;", "spec", "Lf70/k0;", "dispatcher", "Lva/i;", "listener", "Lf70/b2;", "c", "(Lva/m;Lza/i0;Lf70/k0;Lva/i;)Lf70/b2;", "Landroid/content/Context;", "context", "Lva/g;", "a", "(Landroid/content/Context;)Lva/g;", "", "Ljava/lang/String;", "TAG", "Lkotlin/Function1;", "Lva/b;", "Ll30/j0;", "OnConstraintState", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f80390a;

    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", f = "WorkConstraintsTracker.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f80392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i0 f80393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f80394d;

        /* JADX INFO: renamed from: va.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1188a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i f80395a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i0 f80396b;

            C1188a(i iVar, i0 i0Var) {
                this.f80395a = iVar;
                this.f80396b = i0Var;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(b bVar, Continuation<? super j0> continuation) {
                this.f80395a.b(this.f80396b, bVar);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar, i0 i0Var, i iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80392b = mVar;
            this.f80393c = i0Var;
            this.f80394d = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80392b, this.f80393c, this.f80394d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f80391a;
            if (i11 == 0) {
                v.b(obj);
                i70.g<b> gVarD = this.f80392b.d(this.f80393c);
                C1188a c1188a = new C1188a(this.f80394d, this.f80393c);
                this.f80391a = 1;
                if (gVarD.collect(c1188a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    static {
        String strI = w.i("WorkConstraintsTracker");
        s.h(strI, "tagWithPrefix(...)");
        f80390a = strI;
    }

    public static final g a(Context context) {
        s.i(context, "context");
        Object systemService = context.getSystemService("connectivity");
        s.g(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new g((ConnectivityManager) systemService, 0L, 2, null);
    }

    public static final b2 c(m mVar, i0 spec, k0 dispatcher, i listener) {
        s.i(mVar, "<this>");
        s.i(spec, "spec");
        s.i(dispatcher, "dispatcher");
        s.i(listener, "listener");
        return f70.k.d(p0.a(dispatcher), null, null, new a(mVar, spec, listener, null), 3, null);
    }
}
