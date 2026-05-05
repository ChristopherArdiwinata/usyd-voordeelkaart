package w9;

import com.adyen.threeds2.R;
import f70.o0;
import f70.q0;
import f70.u1;
import f70.x;
import f70.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import p30.h;
import z30.p;

/* JADX INFO: compiled from: RunBlockingUninterruptible.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a9\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lz30/p;)Ljava/lang/Object;", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: RunBlockingUninterruptible.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", f = "RunBlockingUninterruptible.android.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class a<T> extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f83553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<o0, Continuation<? super T>, Object> f83554c;

        /* JADX INFO: renamed from: w9.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RunBlockingUninterruptible.android.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", f = "RunBlockingUninterruptible.android.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C1242a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f83555a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f83556b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x<T> f83557c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ p<o0, Continuation<? super T>, Object> f83558d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1242a(x<T> xVar, p<? super o0, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super C1242a> continuation) {
                super(2, continuation);
                this.f83557c = xVar;
                this.f83558d = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C1242a c1242a = new C1242a(this.f83557c, this.f83558d, continuation);
                c1242a.f83556b = obj;
                return c1242a;
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1242a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                x<T> xVar;
                Object objB;
                Object objF = q30.b.f();
                int i11 = this.f83555a;
                if (i11 == 0) {
                    v.b(obj);
                    o0 o0Var = (o0) this.f83556b;
                    x<T> xVar2 = this.f83557c;
                    p<o0, Continuation<? super T>, Object> pVar = this.f83558d;
                    try {
                        u.Companion companion = u.INSTANCE;
                        this.f83556b = xVar2;
                        this.f83555a = 1;
                        obj = pVar.invoke(o0Var, this);
                        if (obj == objF) {
                            return objF;
                        }
                        xVar = xVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        xVar = xVar2;
                        u.Companion companion2 = u.INSTANCE;
                        objB = u.b(v.a(th));
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xVar = (x) this.f83556b;
                    try {
                        v.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        u.Companion companion22 = u.INSTANCE;
                        objB = u.b(v.a(th));
                    }
                }
                objB = u.b(obj);
                z.c(xVar, objB);
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: RunBlockingUninterruptible.android.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", f = "RunBlockingUninterruptible.android.kt", l = {R.styleable.AppCompatTheme_colorPrimaryDark}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f83559a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x<T> f83560b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(x<T> xVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f83560b = xVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f83560b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super T> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f83559a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    return obj;
                }
                v.b(obj);
                x<T> xVar = this.f83560b;
                this.f83559a = 1;
                Object objA0 = xVar.a0(this);
                return objA0 == objF ? objF : objA0;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super o0, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f83554c = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f83554c, continuation);
            aVar.f83553b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super T> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f83552a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            h.b bVar = ((o0) this.f83553b).getCoroutineContext().get(p30.e.INSTANCE);
            s.f(bVar);
            p30.e eVar = (p30.e) bVar;
            x xVarB = z.b(null, 1, null);
            f70.i.c(u1.f27567a, eVar, q0.UNDISPATCHED, new C1242a(xVarB, this.f83554c, null));
            while (!xVarB.s()) {
                try {
                    return f70.i.e(eVar, new b(xVarB, null));
                } catch (InterruptedException unused) {
                }
            }
            return xVarB.E();
        }
    }

    public static final <T> T a(p<? super o0, ? super Continuation<? super T>, ? extends Object> block) {
        s.i(block, "block");
        Thread.interrupted();
        return (T) f70.j.b(null, new a(block, null), 1, null);
    }
}
