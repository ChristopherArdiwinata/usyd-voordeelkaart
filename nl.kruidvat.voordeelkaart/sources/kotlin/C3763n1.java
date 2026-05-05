package kotlin;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2527c3;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC2555i1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import l30.j0;

/* JADX INFO: renamed from: y2.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ly2/n1;", "Lp2/i1;", "Lp2/c3;", "originalFlingBehavior", "Ly2/h1;", "pagerState", "<init>", "(Lp2/c3;Ly2/h1;)V", "Lp2/f2;", "", "initialVelocity", "a", "(Lp2/f2;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp2/c3;", "getOriginalFlingBehavior", "()Lp2/c3;", "b", "Ly2/h1;", "getPagerState", "()Ly2/h1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3763n1 implements InterfaceC2555i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2527c3 originalFlingBehavior;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3745h1 pagerState;

    /* JADX INFO: renamed from: y2.n1$a */
    /* JADX INFO: compiled from: LazyLayoutPager.kt */
    @f(c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", f = "LazyLayoutPager.kt", l = {384}, m = "performFling", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f88772a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f88774c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f88772a = obj;
            this.f88774c |= Integer.MIN_VALUE;
            return C3763n1.this.a(null, 0.0f, this);
        }
    }

    public C3763n1(InterfaceC2527c3 interfaceC2527c3, AbstractC3745h1 abstractC3745h1) {
        this.originalFlingBehavior = interfaceC2527c3;
        this.pagerState = abstractC3745h1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(C3763n1 c3763n1, InterfaceC2541f2 interfaceC2541f2, float f11) {
        c3763n1.pagerState.y0(interfaceC2541f2, b40.a.e(c3763n1.pagerState.P() != 0 ? f11 / c3763n1.pagerState.P() : 0.0f) + c3763n1.pagerState.A());
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.InterfaceC2555i1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(final kotlin.InterfaceC2541f2 r5, float r6, kotlin.coroutines.Continuation<? super java.lang.Float> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof kotlin.C3763n1.a
            if (r0 == 0) goto L13
            r0 = r7
            y2.n1$a r0 = (kotlin.C3763n1.a) r0
            int r1 = r0.f88774c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f88774c = r1
            goto L18
        L13:
            y2.n1$a r0 = new y2.n1$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f88772a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f88774c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r7)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            l30.v.b(r7)
            p2.c3 r7 = r4.originalFlingBehavior
            y2.m1 r2 = new y2.m1
            r2.<init>()
            r0.f88774c = r3
            java.lang.Object r7 = r7.d(r5, r6, r2, r0)
            if (r7 != r1) goto L44
            return r1
        L44:
            java.lang.Number r7 = (java.lang.Number) r7
            float r5 = r7.floatValue()
            y2.h1 r6 = r4.pagerState
            float r6 = r6.B()
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L56
            goto L76
        L56:
            y2.h1 r6 = r4.pagerState
            float r6 = r6.B()
            float r6 = java.lang.Math.abs(r6)
            double r0 = (double) r6
            r2 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L76
            y2.h1 r6 = r4.pagerState
            int r0 = r6.A()
            r1 = 2
            r2 = 0
            kotlin.AbstractC3745h1.h0(r6, r0, r7, r1, r2)
            goto L7f
        L76:
            y2.h1 r6 = r4.pagerState
            float r6 = r6.B()
            kotlin.coroutines.jvm.internal.b.c(r6)
        L7f:
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.b.c(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3763n1.a(p2.f2, float, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
