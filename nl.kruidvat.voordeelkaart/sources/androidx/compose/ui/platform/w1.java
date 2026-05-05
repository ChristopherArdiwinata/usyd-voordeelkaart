package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import kotlin.C3791a2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: InfiniteAnimationPolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a*\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"R", "Lkotlin/Function1;", "", "onFrame", "a", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w1 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: InfiniteAnimationPolicy.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", f = "InfiniteAnimationPolicy.kt", l = {R.styleable.AppCompatTheme_dropDownListViewStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<R> extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Long, R> f4970b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super Long, ? extends R> lVar, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f4970b = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new a(this.f4970b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f4969a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            z30.l<Long, R> lVar = this.f4970b;
            this.f4969a = 1;
            Object objC = C3791a2.c(lVar, this);
            return objC == objF ? objF : objC;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super R> continuation) {
            return ((a) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    public static final <R> Object a(z30.l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) {
        v1 v1Var = (v1) continuation.getContext().get(v1.INSTANCE);
        return v1Var == null ? C3791a2.c(lVar, continuation) : v1Var.d1(new a(lVar, null), continuation);
    }
}
