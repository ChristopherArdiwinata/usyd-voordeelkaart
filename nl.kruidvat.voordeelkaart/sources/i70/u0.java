package i70;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B?\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012(\u0010\t\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R6\u0010\t\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Li70/u0;", "T", "Li70/f0;", "sharedFlow", "Lkotlin/Function2;", "Li70/h;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "action", "<init>", "(Li70/f0;Lz30/p;)V", "collector", "", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Li70/f0;", "b", "Lz30/p;", "", "c", "()Ljava/util/List;", "replayCache", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class u0<T> implements f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f0<T> sharedFlow;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.p<h<? super T>, Continuation<? super l30.j0>, Object> action;

    /* JADX INFO: compiled from: Share.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", l = {412}, m = "collect")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f37061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u0<T> f37062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f37063c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u0<T> u0Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f37062b = u0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37061a = obj;
            this.f37063c |= Integer.MIN_VALUE;
            return this.f37062b.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u0(f0<? extends T> f0Var, z30.p<? super h<? super T>, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
        this.sharedFlow = f0Var;
        this.action = pVar;
    }

    @Override // i70.f0
    public List<T> c() {
        return this.sharedFlow.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // i70.f0, i70.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(i70.h<? super T> r6, kotlin.coroutines.Continuation<?> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof i70.u0.a
            if (r0 == 0) goto L13
            r0 = r7
            i70.u0$a r0 = (i70.u0.a) r0
            int r1 = r0.f37063c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37063c = r1
            goto L18
        L13:
            i70.u0$a r0 = new i70.u0$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f37061a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f37063c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2d:
            l30.v.b(r7)
            goto L46
        L31:
            l30.v.b(r7)
            i70.f0<T> r7 = r5.sharedFlow
            i70.t0 r2 = new i70.t0
            z30.p<i70.h<? super T>, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r4 = r5.action
            r2.<init>(r6, r4)
            r0.f37063c = r3
            java.lang.Object r6 = r7.collect(r2, r0)
            if (r6 != r1) goto L46
            return r1
        L46:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.u0.collect(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
