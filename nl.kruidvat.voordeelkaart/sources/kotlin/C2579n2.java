package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import u4.e;

/* JADX INFO: renamed from: p2.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"Lp2/n2;", "Lg5/a;", "Lp2/e2;", "scrollingLogic", "", "enabled", "<init>", "(Lp2/e2;Z)V", "Lu4/e;", "consumed", "available", "Lg5/g;", "source", "W0", "(JJI)J", "Ll6/z;", "W", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lp2/e2;", "getScrollingLogic", "()Lp2/e2;", "b", "Z", "getEnabled", "()Z", "(Z)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2579n2 implements g5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2536e2 scrollingLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: p2.n2$a */
    /* JADX INFO: compiled from: Scrollable.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", f = "Scrollable.kt", l = {977}, m = "onPostFling-RZ2iAVY", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f59804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59805b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59807d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59805b = obj;
            this.f59807d |= Integer.MIN_VALUE;
            return C2579n2.this.W(0L, 0L, this);
        }
    }

    public C2579n2(InterfaceC2536e2 interfaceC2536e2, boolean z11) {
        this.scrollingLogic = interfaceC2536e2;
        this.enabled = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // g5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object W(long r3, long r5, kotlin.coroutines.Continuation<? super l6.z> r7) {
        /*
            r2 = this;
            boolean r3 = r7 instanceof kotlin.C2579n2.a
            if (r3 == 0) goto L13
            r3 = r7
            p2.n2$a r3 = (kotlin.C2579n2.a) r3
            int r4 = r3.f59807d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.f59807d = r4
            goto L18
        L13:
            p2.n2$a r3 = new p2.n2$a
            r3.<init>(r7)
        L18:
            java.lang.Object r4 = r3.f59805b
            java.lang.Object r7 = q30.b.f()
            int r0 = r3.f59807d
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            long r5 = r3.f59804a
            l30.v.b(r4)
            goto L56
        L2b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L33:
            l30.v.b(r4)
            boolean r4 = r2.enabled
            if (r4 == 0) goto L61
            p2.e2 r4 = r2.scrollingLogic
            boolean r4 = r4.a()
            if (r4 == 0) goto L49
            l6.z$a r3 = l6.z.INSTANCE
            long r3 = r3.a()
            goto L5c
        L49:
            p2.e2 r4 = r2.scrollingLogic
            r3.f59804a = r5
            r3.f59807d = r1
            java.lang.Object r4 = r4.c(r5, r3)
            if (r4 != r7) goto L56
            return r7
        L56:
            l6.z r4 = (l6.z) r4
            long r3 = r4.getPackedValue()
        L5c:
            long r3 = l6.z.k(r5, r3)
            goto L67
        L61:
            l6.z$a r3 = l6.z.INSTANCE
            long r3 = r3.a()
        L67:
            l6.z r3 = l6.z.b(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2579n2.W(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // g5.a
    public long W0(long consumed, long available, int source) {
        return this.enabled ? this.scrollingLogic.b(available) : e.INSTANCE.c();
    }

    public final void a(boolean z11) {
        this.enabled = z11;
    }
}
