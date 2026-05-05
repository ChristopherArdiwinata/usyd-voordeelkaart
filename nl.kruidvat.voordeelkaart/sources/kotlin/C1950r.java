package kotlin;

import android.content.BroadcastReceiver;
import android.util.Log;
import com.adyen.threeds2.R;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import f70.w2;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import p30.h;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: f8.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aA\u0010\t\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroid/content/BroadcastReceiver;", "Lp30/h;", "coroutineContext", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "a", "(Landroid/content/BroadcastReceiver;Lp30/h;Lz30/p;)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1950r {

    /* JADX INFO: renamed from: f8.r$a */
    /* JADX INFO: compiled from: CoroutineBroadcastReceiver.kt */
    @f(c = "androidx.glance.appwidget.CoroutineBroadcastReceiverKt$goAsync$1", f = "CoroutineBroadcastReceiver.kt", l = {45}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f27883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<o0, Continuation<? super j0>, Object> f27884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o0 f27885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f27886e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, o0 o0Var, BroadcastReceiver.PendingResult pendingResult, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27884c = pVar;
            this.f27885d = o0Var;
            this.f27886e = pendingResult;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f27884c, this.f27885d, this.f27886e, continuation);
            aVar.f27883b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f27882a;
            try {
                try {
                    if (i11 != 0) {
                        try {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            v.b(obj);
                        } finally {
                            p0.e(this.f27885d, null, 1, null);
                        }
                    } else {
                        v.b(obj);
                        o0 o0Var = (o0) this.f27883b;
                        p<o0, Continuation<? super j0>, Object> pVar = this.f27884c;
                        this.f27882a = 1;
                        if (pVar.invoke(o0Var, this) == objF) {
                            return objF;
                        }
                    }
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    Log.e("GlanceAppWidget", "BroadcastReceiver execution failed", th2);
                }
                return j0.f45804a;
            } finally {
                try {
                    this.f27886e.finish();
                } catch (IllegalStateException e12) {
                    Log.e("GlanceAppWidget", "Error thrown when trying to finish broadcast", e12);
                }
            }
        }
    }

    public static final void a(BroadcastReceiver broadcastReceiver, h hVar, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar) {
        o0 o0VarA = p0.a(w2.b(null, 1, null).plus(hVar));
        k.d(o0VarA, null, null, new a(pVar, o0VarA, broadcastReceiver.goAsync(), null), 3, null);
    }

    public static /* synthetic */ void b(BroadcastReceiver broadcastReceiver, h hVar, p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = e1.a();
        }
        a(broadcastReceiver, hVar, pVar);
    }
}
