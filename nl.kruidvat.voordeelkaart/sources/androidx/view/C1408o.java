package androidx.view;

import androidx.view.C1408o;
import com.adyen.threeds2.R;
import f70.e1;
import f70.i;
import f70.k2;
import f70.m2;
import f70.o0;
import f70.y0;
import h70.u;
import i70.g;
import i70.p0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n0.c;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlowLiveData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Li70/g;", "Lp30/h;", "context", "", "timeoutInMs", "Landroidx/lifecycle/f0;", "b", "(Li70/g;Lp30/h;J)Landroidx/lifecycle/f0;", "a", "(Landroidx/lifecycle/f0;)Li70/g;", "lifecycle-livedata"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1408o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.o$a */
    /* JADX INFO: compiled from: FlowLiveData.kt */
    @f(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", l = {105, 106, 108}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lh70/u;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 0, 0})
    static final class a<T> extends m implements p<u<? super T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC1396f0<T> f7693c;

        /* JADX INFO: renamed from: androidx.lifecycle.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowLiveData.kt */
        @f(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0097a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7694a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC1396f0<T> f7695b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l0<T> f7696c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0097a(AbstractC1396f0<T> abstractC1396f0, l0<T> l0Var, Continuation<? super C0097a> continuation) {
                super(2, continuation);
                this.f7695b = abstractC1396f0;
                this.f7696c = l0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0097a(this.f7695b, this.f7696c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0097a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f7694a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f7695b.i((l0<? super T>) this.f7696c);
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.o$a$b */
        /* JADX INFO: compiled from: FlowLiveData.kt */
        @f(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC1396f0<T> f7698b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l0<T> f7699c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(AbstractC1396f0<T> abstractC1396f0, l0<T> l0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f7698b = abstractC1396f0;
                this.f7699c = l0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f7698b, this.f7699c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f7697a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f7698b.m((l0<? super T>) this.f7699c);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC1396f0<T> abstractC1396f0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7693c = abstractC1396f0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(u uVar, Object obj) {
            uVar.a(obj);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f7693c, continuation);
            aVar.f7692b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(u<? super T> uVar, Continuation<? super j0> continuation) {
            return ((a) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.l0] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            l0 l0Var;
            Object objF = q30.b.f();
            ?? r12 = this.f7691a;
            try {
            } catch (Throwable th2) {
                h hVarPlus = e1.c().Z1().plus(m2.f27541a);
                b bVar = new b(this.f7693c, r12, null);
                this.f7692b = th2;
                this.f7691a = 3;
                if (i.g(hVarPlus, bVar, this) != objF) {
                    throw th2;
                }
            }
            if (r12 == 0) {
                v.b(obj);
                final u uVar = (u) this.f7692b;
                l0 l0Var2 = new l0() { // from class: androidx.lifecycle.n
                    @Override // androidx.view.l0
                    public final void a(Object obj2) {
                        C1408o.a.l(uVar, obj2);
                    }
                };
                k2 k2VarZ1 = e1.c().Z1();
                C0097a c0097a = new C0097a(this.f7693c, l0Var2, null);
                this.f7692b = l0Var2;
                this.f7691a = 1;
                l0Var = l0Var2;
                if (i.g(k2VarZ1, c0097a, this) == objF) {
                }
                return objF;
            }
            if (r12 != 1) {
                if (r12 == 2) {
                    l0 l0Var3 = (l0) this.f7692b;
                    v.b(obj);
                    r12 = l0Var3;
                    throw new KotlinNothingValueException();
                }
                if (r12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th3 = (Throwable) this.f7692b;
                v.b(obj);
                throw th3;
            }
            l0 l0Var4 = (l0) this.f7692b;
            v.b(obj);
            l0Var = l0Var4;
            this.f7692b = l0Var;
            this.f7691a = 2;
            r12 = l0Var;
            if (y0.a(this) == objF) {
                return objF;
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.o$b */
    /* JADX INFO: compiled from: FlowLiveData.kt */
    @f(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", l = {R.styleable.AppCompatTheme_listPopupWindowStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/lifecycle/g0;", "Ll30/j0;", "<anonymous>", "(Landroidx/lifecycle/g0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b<T> extends m implements p<InterfaceC1398g0<T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g<T> f7702c;

        /* JADX INFO: renamed from: androidx.lifecycle.o$b$a */
        /* JADX INFO: compiled from: FlowLiveData.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC1398g0<T> f7703a;

            a(InterfaceC1398g0<T> interfaceC1398g0) {
                this.f7703a = interfaceC1398g0;
            }

            @Override // i70.h
            public final Object emit(T t11, Continuation<? super j0> continuation) {
                Object objEmit = this.f7703a.emit(t11, continuation);
                return objEmit == q30.b.f() ? objEmit : j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(g<? extends T> gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f7702c = gVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1398g0<T> interfaceC1398g0, Continuation<? super j0> continuation) {
            return ((b) create(interfaceC1398g0, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f7702c, continuation);
            bVar.f7701b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f7700a;
            if (i11 == 0) {
                v.b(obj);
                InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) this.f7701b;
                g<T> gVar = this.f7702c;
                a aVar = new a(interfaceC1398g0);
                this.f7700a = 1;
                if (gVar.collect(aVar, this) == objF) {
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

    public static final <T> g<T> a(AbstractC1396f0<T> abstractC1396f0) {
        s.i(abstractC1396f0, "<this>");
        return i70.i.n(i70.i.e(new a(abstractC1396f0, null)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> AbstractC1396f0<T> b(g<? extends T> gVar, h context, long j11) {
        s.i(gVar, "<this>");
        s.i(context, "context");
        j1.s sVar = (AbstractC1396f0<T>) C1401i.a(context, j11, new b(gVar, null));
        if (gVar instanceof p0) {
            if (c.g().b()) {
                sVar.n(((p0) gVar).getValue());
                return sVar;
            }
            sVar.l(((p0) gVar).getValue());
        }
        return sVar;
    }

    public static /* synthetic */ AbstractC1396f0 c(g gVar, h hVar, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = p30.i.f60821a;
        }
        if ((i11 & 2) != 0) {
            j11 = 5000;
        }
        return b(gVar, hVar, j11);
    }
}
