package kotlin;

import com.adyen.threeds2.R;
import i2.a0;
import i2.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import u4.e;

/* JADX INFO: renamed from: v3.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0013\u0010\u001fR\"\u0010'\u001a\u00020!8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u000f\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lv3/k2;", "Lv3/md;", "Lv3/pd;", "state", "Li2/k;", "", "snapAnimationSpec", "Li2/a0;", "flingAnimationSpec", "Lkotlin/Function0;", "", "canScroll", "reverseLayout", "<init>", "(Lv3/pd;Li2/k;Li2/a0;Lz30/a;Z)V", "a", "Lv3/pd;", "getState", "()Lv3/pd;", "b", "Li2/k;", "d", "()Li2/k;", "c", "Li2/a0;", "()Li2/a0;", "Lz30/a;", "e", "()Lz30/a;", "Z", "f", "()Z", "isPinned", "Lg5/a;", "g", "Lg5/a;", "()Lg5/a;", "setNestedScrollConnection", "(Lg5/a;)V", "nestedScrollConnection", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3368k2 implements InterfaceC3409md {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3454pd state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k<Float> snapAnimationSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a0<Float> flingAnimationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.a<Boolean> canScroll;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean isPinned;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private g5.a nestedScrollConnection = new a();

    /* JADX INFO: renamed from: v3.k2$a */
    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"v3/k2$a", "Lg5/a;", "Lu4/e;", "available", "Lg5/g;", "source", "M1", "(JI)J", "consumed", "W0", "(JJI)J", "Ll6/z;", "W", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements g5.a {

        /* JADX INFO: renamed from: v3.k2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppBar.kt */
        @f(c = "androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1", f = "AppBar.kt", l = {3354, 3356}, m = "onPostFling-RZ2iAVY")
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1162a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f78428a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f78429b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f78431d;

            C1162a(Continuation<? super C1162a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f78429b = obj;
                this.f78431d |= Integer.MIN_VALUE;
                return a.this.W(0L, 0L, this);
            }
        }

        a() {
        }

        @Override // g5.a
        public long M1(long available, int source) {
            if (!C3368k2.this.e().invoke().booleanValue()) {
                return e.INSTANCE.c();
            }
            float fH = C3368k2.this.getState().h();
            C3454pd state = C3368k2.this.getState();
            state.l(state.h() + Float.intBitsToFloat((int) (4294967295L & available)));
            return (C3368k2.this.getReverseLayout() || fH == C3368k2.this.getState().h()) ? e.INSTANCE.c() : e.g(available, 0.0f, 0.0f, 2, null);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
        
            if (r13 == r0) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @Override // g5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object W(long r9, long r11, kotlin.coroutines.Continuation<? super l6.z> r13) {
            /*
                r8 = this;
                boolean r0 = r13 instanceof kotlin.C3368k2.a.C1162a
                if (r0 == 0) goto L14
                r0 = r13
                v3.k2$a$a r0 = (kotlin.C3368k2.a.C1162a) r0
                int r1 = r0.f78431d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L14
                int r1 = r1 - r2
                r0.f78431d = r1
            L12:
                r6 = r0
                goto L1a
            L14:
                v3.k2$a$a r0 = new v3.k2$a$a
                r0.<init>(r13)
                goto L12
            L1a:
                java.lang.Object r13 = r6.f78429b
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f78431d
                r7 = 2
                r2 = 1
                if (r1 == 0) goto L41
                if (r1 == r2) goto L3a
                if (r1 != r7) goto L32
                long r9 = r6.f78428a
                l30.v.b(r13)
                r1 = r8
                goto Lb3
            L32:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3a:
                long r11 = r6.f78428a
                l30.v.b(r13)
                r1 = r8
                goto L8c
            L41:
                l30.v.b(r13)
                float r13 = l6.z.i(r11)
                r1 = 0
                int r13 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
                if (r13 <= 0) goto L7d
                v3.k2 r13 = kotlin.C3368k2.this
                v3.pd r13 = r13.getState()
                float r13 = r13.h()
                int r13 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
                if (r13 != 0) goto L5c
                goto L74
            L5c:
                v3.k2 r13 = kotlin.C3368k2.this
                v3.pd r13 = r13.getState()
                float r13 = r13.h()
                v3.k2 r3 = kotlin.C3368k2.this
                v3.pd r3 = r3.getState()
                float r3 = r3.getHeightOffsetLimit()
                int r13 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
                if (r13 != 0) goto L7d
            L74:
                v3.k2 r13 = kotlin.C3368k2.this
                v3.pd r13 = r13.getState()
                r13.k(r1)
            L7d:
                r6.f78428a = r11
                r6.f78431d = r2
                r1 = r8
                r2 = r9
                r4 = r11
                java.lang.Object r13 = super.W(r2, r4, r6)
                if (r13 != r0) goto L8b
                goto Lb2
            L8b:
                r11 = r4
            L8c:
                l6.z r13 = (l6.z) r13
                long r9 = r13.getPackedValue()
                v3.k2 r13 = kotlin.C3368k2.this
                v3.pd r13 = r13.getState()
                float r11 = l6.z.i(r11)
                v3.k2 r12 = kotlin.C3368k2.this
                i2.a0 r12 = r12.c()
                v3.k2 r2 = kotlin.C3368k2.this
                i2.k r2 = r2.d()
                r6.f78428a = r9
                r6.f78431d = r7
                java.lang.Object r13 = kotlin.C3246c0.F(r13, r11, r12, r2, r6)
                if (r13 != r0) goto Lb3
            Lb2:
                return r0
            Lb3:
                l6.z r13 = (l6.z) r13
                long r11 = r13.getPackedValue()
                long r9 = l6.z.l(r9, r11)
                l6.z r9 = l6.z.b(r9)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3368k2.a.W(long, long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // g5.a
        public long W0(long consumed, long available, int source) {
            if (!C3368k2.this.e().invoke().booleanValue()) {
                return e.INSTANCE.c();
            }
            C3454pd state = C3368k2.this.getState();
            int i11 = (int) (consumed & 4294967295L);
            state.k(state.g() + Float.intBitsToFloat(i11));
            if (!C3368k2.this.getReverseLayout()) {
                C3454pd state2 = C3368k2.this.getState();
                state2.l(state2.h() + Float.intBitsToFloat(i11));
            }
            return e.INSTANCE.c();
        }
    }

    public C3368k2(C3454pd c3454pd, k<Float> kVar, a0<Float> a0Var, z30.a<Boolean> aVar, boolean z11) {
        this.state = c3454pd;
        this.snapAnimationSpec = kVar;
        this.flingAnimationSpec = a0Var;
        this.canScroll = aVar;
        this.reverseLayout = z11;
    }

    @Override // kotlin.InterfaceC3409md
    /* JADX INFO: renamed from: a, reason: from getter */
    public g5.a getNestedScrollConnection() {
        return this.nestedScrollConnection;
    }

    @Override // kotlin.InterfaceC3409md
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getIsPinned() {
        return this.isPinned;
    }

    @Override // kotlin.InterfaceC3409md
    public a0<Float> c() {
        return this.flingAnimationSpec;
    }

    @Override // kotlin.InterfaceC3409md
    public k<Float> d() {
        return this.snapAnimationSpec;
    }

    public final z30.a<Boolean> e() {
        return this.canScroll;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getReverseLayout() {
        return this.reverseLayout;
    }

    @Override // kotlin.InterfaceC3409md
    public C3454pd getState() {
        return this.state;
    }
}
