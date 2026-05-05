package androidx.view;

import androidx.view.Lifecycle;
import com.adyen.threeds2.R;
import f70.o0;
import h70.u;
import h70.x;
import i70.g;
import i70.h;
import i70.i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Li70/g;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/lifecycle/Lifecycle$State;", "minActiveState", "a", "(Li70/g;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;)Li70/g;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1406m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.m$a */
    /* JADX INFO: compiled from: FlowExt.kt */
    @f(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {R.styleable.AppCompatTheme_ratingBarStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lh70/u;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 0, 0})
    static final class a<T> extends m implements p<u<? super T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Lifecycle f7682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Lifecycle.State f7683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g<T> f7684e;

        /* JADX INFO: renamed from: androidx.lifecycle.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowExt.kt */
        @f(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {R.styleable.AppCompatTheme_ratingBarStyle}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0095a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7685a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g<T> f7686b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u<T> f7687c;

            /* JADX INFO: renamed from: androidx.lifecycle.m$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0096a<T> implements h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ u<T> f7688a;

                /* JADX WARN: Multi-variable type inference failed */
                C0096a(u<? super T> uVar) {
                    this.f7688a = uVar;
                }

                @Override // i70.h
                public final Object emit(T t11, Continuation<? super j0> continuation) {
                    Object objJ = this.f7688a.j(t11, continuation);
                    return objJ == b.f() ? objJ : j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0095a(g<? extends T> gVar, u<? super T> uVar, Continuation<? super C0095a> continuation) {
                super(2, continuation);
                this.f7686b = gVar;
                this.f7687c = uVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0095a(this.f7686b, this.f7687c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0095a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = b.f();
                int i11 = this.f7685a;
                if (i11 == 0) {
                    v.b(obj);
                    g<T> gVar = this.f7686b;
                    C0096a c0096a = new C0096a(this.f7687c);
                    this.f7685a = 1;
                    if (gVar.collect(c0096a, this) == objF) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Lifecycle lifecycle, Lifecycle.State state, g<? extends T> gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7682c = lifecycle;
            this.f7683d = state;
            this.f7684e = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f7682c, this.f7683d, this.f7684e, continuation);
            aVar.f7681b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(u<? super T> uVar, Continuation<? super j0> continuation) {
            return ((a) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            u uVar;
            Object objF = b.f();
            int i11 = this.f7680a;
            if (i11 == 0) {
                v.b(obj);
                u uVar2 = (u) this.f7681b;
                Lifecycle lifecycle = this.f7682c;
                Lifecycle.State state = this.f7683d;
                C0095a c0095a = new C0095a(this.f7684e, uVar2, null);
                this.f7681b = uVar2;
                this.f7680a = 1;
                if (q0.a(lifecycle, state, c0095a, this) == objF) {
                    return objF;
                }
                uVar = uVar2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uVar = (u) this.f7681b;
                v.b(obj);
            }
            x.a.a(uVar, null, 1, null);
            return j0.f45804a;
        }
    }

    public static final <T> g<T> a(g<? extends T> gVar, Lifecycle lifecycle, Lifecycle.State minActiveState) {
        s.i(gVar, "<this>");
        s.i(lifecycle, "lifecycle");
        s.i(minActiveState, "minActiveState");
        return i.e(new a(lifecycle, minActiveState, gVar, null));
    }

    public static /* synthetic */ g b(g gVar, Lifecycle lifecycle, Lifecycle.State state, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return a(gVar, lifecycle, state);
    }
}
