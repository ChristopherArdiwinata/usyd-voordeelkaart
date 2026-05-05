package sa;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UnfinishedWorkListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lf70/o0;", "Landroid/content/Context;", "appContext", "Landroidx/work/a;", "configuration", "Landroidx/work/impl/WorkDatabase;", "db", "Ll30/j0;", "c", "(Lf70/o0;Landroid/content/Context;Landroidx/work/a;Landroidx/work/impl/WorkDatabase;)V", "", "a", "Ljava/lang/String;", "TAG", "", "b", "J", "MAX_DELAY_MS", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f67447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f67448b;

    /* JADX INFO: compiled from: UnfinishedWorkListener.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1", f = "UnfinishedWorkListener.kt", l = {R.styleable.AppCompatTheme_colorSwitchThumbNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Li70/h;", "", "", "throwable", "", "attempt", "<anonymous>", "(Li70/h;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.r<i70.h<? super Boolean>, Throwable, Long, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f67450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ long f67451c;

        a(Continuation<? super a> continuation) {
            super(4, continuation);
        }

        public final Object c(i70.h<? super Boolean> hVar, Throwable th2, long j11, Continuation<? super Boolean> continuation) {
            a aVar = new a(continuation);
            aVar.f67450b = th2;
            aVar.f67451c = j11;
            return aVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ Object f(i70.h<? super Boolean> hVar, Throwable th2, Long l11, Continuation<? super Boolean> continuation) {
            return c(hVar, th2, l11.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f67449a;
            if (i11 == 0) {
                l30.v.b(obj);
                Throwable th2 = (Throwable) this.f67450b;
                long j11 = this.f67451c;
                ra.w.e().d(c0.f67447a, "Cannot check for unfinished work", th2);
                long jMin = Math.min(j11 * ((long) Constants.CONNECTION_TIMEOUT_VERIFY), c0.f67448b);
                this.f67449a = 1;
                if (f70.y0.b(jMin, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return kotlin.coroutines.jvm.internal.b.a(true);
        }
    }

    /* JADX INFO: compiled from: UnfinishedWorkListener.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2", f = "UnfinishedWorkListener.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "hasUnfinishedWork", "Ll30/j0;", "<anonymous>", "(Z)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<Boolean, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ boolean f67453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f67454c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f67454c = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f67454c, continuation);
            bVar.f67453b = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super l30.j0> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67452a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ab.r.c(this.f67454c, RescheduleReceiver.class, this.f67453b);
            return l30.j0.f45804a;
        }

        public final Object invoke(boolean z11, Continuation<? super l30.j0> continuation) {
            return ((b) create(Boolean.valueOf(z11), continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    static {
        String strI = ra.w.i("UnfinishedWorkListener");
        kotlin.jvm.internal.s.h(strI, "tagWithPrefix(...)");
        f67447a = strI;
        f67448b = TimeUnit.HOURS.toMillis(1L);
    }

    public static final void c(f70.o0 o0Var, Context appContext, androidx.work.a configuration, WorkDatabase db2) {
        kotlin.jvm.internal.s.i(o0Var, "<this>");
        kotlin.jvm.internal.s.i(appContext, "appContext");
        kotlin.jvm.internal.s.i(configuration, "configuration");
        kotlin.jvm.internal.s.i(db2, "db");
        if (ab.t.b(appContext, configuration)) {
            i70.i.K(i70.i.P(i70.i.q(i70.i.n(i70.i.T(db2.W().s(), new a(null)))), new b(appContext, null)), o0Var);
        }
    }
}
