package kotlin;

import com.adyen.threeds2.R;
import f70.b2;
import f70.e1;
import f70.k;
import f70.l0;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import p30.h;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: ca0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lf70/o0;", "Lp30/h;", "context", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "Lf70/b2;", "a", "(Lf70/o0;Lp30/h;Lz30/l;)Lf70/b2;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1427h {

    /* JADX INFO: renamed from: ca0.h$b */
    /* JADX INFO: compiled from: CoroutineExt.kt */
    @f(c = "nl.kruidvat.customer.app.ext.CoroutineExtKt$launchSafe$2", f = "CoroutineExt.kt", l = {9}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<Continuation<? super j0>, Object> f12575b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(l<? super Continuation<? super j0>, ? extends Object> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f12575b = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f12575b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f12574a;
            if (i11 == 0) {
                v.b(obj);
                l<Continuation<? super j0>, Object> lVar = this.f12575b;
                this.f12574a = 1;
                if (lVar.invoke(this) == objF) {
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

    public static final b2 a(o0 o0Var, h context, l<? super Continuation<? super j0>, ? extends Object> block) {
        s.i(o0Var, "<this>");
        s.i(context, "context");
        s.i(block, "block");
        return k.d(o0Var, context.plus(new a(l0.INSTANCE)), null, new b(block, null), 2, null);
    }

    public static /* synthetic */ b2 b(o0 o0Var, h hVar, l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = e1.a();
        }
        return a(o0Var, hVar, lVar);
    }

    /* JADX INFO: renamed from: ca0.h$a */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"ca0/h$a", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends p30.a implements l0 {
        public a(l0.Companion companion) {
            super(companion);
        }

        @Override // f70.l0
        public void handleException(h context, Throwable exception) {
        }
    }
}
