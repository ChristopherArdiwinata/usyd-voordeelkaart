package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l9.f0;

/* JADX INFO: compiled from: CachedPagingData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ll9/a0;", "", "T", "Lf70/o0;", "scope", "Ll9/n0;", "parent", "Ll9/a;", "tracker", "<init>", "(Lf70/o0;Ll9/n0;Ll9/a;)V", "b", "()Ll9/n0;", "Ll30/j0;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lf70/o0;", "getScope", "()Lf70/o0;", "Ll9/n0;", "getParent", "Ll9/c;", "c", "Ll9/c;", "accumulated", "Ll9/a;", "e", "()Ll9/a;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class a0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 scope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n0<T> parent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c<T> accumulated;

    /* JADX INFO: compiled from: CachedPagingData.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.MulticastedPagingData$asPagingData$1", f = "CachedPagingData.kt", l = {R.styleable.AppCompatTheme_colorControlActivated}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Li70/h;", "Ll9/f0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super f0<T>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0<T> f46422b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a0<T> a0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46422b = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46422b, continuation);
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super f0<T>> hVar, Continuation<? super l30.j0> continuation) {
            return ((a) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            int i11 = this.f46421a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f46422b.e();
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CachedPagingData.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.MulticastedPagingData$asPagingData$2", f = "CachedPagingData.kt", l = {R.styleable.AppCompatTheme_colorControlHighlight}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "T", "Li70/h;", "Ll9/f0;", "", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super f0<T>>, Throwable, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0<T> f46424b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0<T> a0Var, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f46424b = a0Var;
        }

        @Override // z30.q
        public final Object invoke(i70.h<? super f0<T>> hVar, Throwable th2, Continuation<? super l30.j0> continuation) {
            return new b(this.f46424b, continuation).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            int i11 = this.f46423a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f46424b.e();
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    public a0(f70.o0 scope, n0<T> parent, l9.a aVar) {
        kotlin.jvm.internal.s.i(scope, "scope");
        kotlin.jvm.internal.s.i(parent, "parent");
        this.scope = scope;
        this.parent = parent;
        this.accumulated = new c<>(parent.d(), scope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0.b c(a0 a0Var) {
        return a0Var.accumulated.g();
    }

    public final n0<T> b() {
        return new n0<>(i70.i.O(i70.i.Q(this.accumulated.h(), new a(this, null)), new b(this, null)), this.parent.getUiReceiver(), this.parent.getHintReceiver(), new z30.a() { // from class: l9.z
            @Override // z30.a
            public final Object invoke() {
                return a0.c(this.f47025a);
            }
        });
    }

    public final Object d(Continuation<? super l30.j0> continuation) {
        this.accumulated.f();
        return l30.j0.f45804a;
    }

    public final l9.a e() {
        return null;
    }
}
