package i70;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Li70/o0;", "Li70/l0;", "", "stopTimeout", "replayExpiration", "<init>", "(JJ)V", "Li70/p0;", "", "subscriptionCount", "Li70/g;", "Li70/j0;", "a", "(Li70/p0;)Li70/g;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "J", "c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class o0 implements l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long stopTimeout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long replayExpiration;

    /* JADX INFO: compiled from: SharingStarted.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {174, 176, 178, 179, 181}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li70/h;", "Li70/j0;", "", "count", "Ll30/j0;", "<anonymous>", "(Li70/h;I)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<h<? super j0>, Integer, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f36941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ int f36942c;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public final Object c(h<? super j0> hVar, int i11, Continuation<? super l30.j0> continuation) {
            a aVar = o0.this.new a(continuation);
            aVar.f36941b = hVar;
            aVar.f36942c = i11;
            return aVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(h<? super j0> hVar, Integer num, Continuation<? super l30.j0> continuation) {
            return c(hVar, num.intValue(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        
            if (r1.emit(r10, r9) != r0) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008e A[PHI: r1
          0x008e: PHI (r1v5 i70.h) = (r1v3 i70.h), (r1v4 i70.h), (r1v11 i70.h) binds: [B:25:0x006e, B:30:0x008b, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r9.f36940a
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L3c
                if (r1 == r6) goto L38
                if (r1 == r5) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L38
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.f36941b
                i70.h r1 = (i70.h) r1
                l30.v.b(r10)
                goto L8e
            L28:
                java.lang.Object r1 = r9.f36941b
                i70.h r1 = (i70.h) r1
                l30.v.b(r10)
                goto L7d
            L30:
                java.lang.Object r1 = r9.f36941b
                i70.h r1 = (i70.h) r1
                l30.v.b(r10)
                goto L64
            L38:
                l30.v.b(r10)
                goto L9c
            L3c:
                l30.v.b(r10)
                java.lang.Object r10 = r9.f36941b
                r1 = r10
                i70.h r1 = (i70.h) r1
                int r10 = r9.f36942c
                if (r10 <= 0) goto L53
                i70.j0 r10 = i70.j0.START
                r9.f36940a = r6
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L9c
                goto L9b
            L53:
                i70.o0 r10 = i70.o0.this
                long r6 = i70.o0.c(r10)
                r9.f36941b = r1
                r9.f36940a = r5
                java.lang.Object r10 = f70.y0.b(r6, r9)
                if (r10 != r0) goto L64
                goto L9b
            L64:
                i70.o0 r10 = i70.o0.this
                long r5 = i70.o0.b(r10)
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto L8e
                i70.j0 r10 = i70.j0.STOP
                r9.f36941b = r1
                r9.f36940a = r4
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L7d
                goto L9b
            L7d:
                i70.o0 r10 = i70.o0.this
                long r4 = i70.o0.b(r10)
                r9.f36941b = r1
                r9.f36940a = r3
                java.lang.Object r10 = f70.y0.b(r4, r9)
                if (r10 != r0) goto L8e
                goto L9b
            L8e:
                i70.j0 r10 = i70.j0.STOP_AND_RESET_REPLAY_CACHE
                r3 = 0
                r9.f36941b = r3
                r9.f36940a = r2
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L9c
            L9b:
                return r0
            L9c:
                l30.j0 r10 = l30.j0.f45804a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.o0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SharingStarted.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/j0;", "it", "", "<anonymous>", "(Li70/j0;)Z"}, k = 3, mv = {2, 1, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<j0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36945b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0 j0Var, Continuation<? super Boolean> continuation) {
            return ((b) create(j0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.f36945b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f36944a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(((j0) this.f36945b) != j0.START);
        }
    }

    public o0(long j11, long j12) {
        this.stopTimeout = j11;
        this.replayExpiration = j12;
        if (j11 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j11 + " ms) cannot be negative").toString());
        }
        if (j12 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j12 + " ms) cannot be negative").toString());
    }

    @Override // i70.l0
    public g<j0> a(p0<Integer> subscriptionCount) {
        return i.q(i.u(i.Y(subscriptionCount, new a(null)), new b(null)));
    }

    public boolean equals(Object other) {
        if (!(other instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) other;
        return this.stopTimeout == o0Var.stopTimeout && this.replayExpiration == o0Var.replayExpiration;
    }

    public int hashCode() {
        return (Long.hashCode(this.stopTimeout) * 31) + Long.hashCode(this.replayExpiration);
    }

    public String toString() {
        List listD = kotlin.collections.u.d(2);
        if (this.stopTimeout > 0) {
            listD.add("stopTimeout=" + this.stopTimeout + "ms");
        }
        if (this.replayExpiration < Long.MAX_VALUE) {
            listD.add("replayExpiration=" + this.replayExpiration + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + kotlin.collections.u.C0(kotlin.collections.u.a(listD), null, null, null, 0, null, null, 63, null) + ')';
    }
}
