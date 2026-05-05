package g5;

import com.adyen.threeds2.R;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;

/* JADX INFO: compiled from: NestedScrollModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R*\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0016\u0010/\u001a\u0004\u0018\u00010,8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lg5/b;", "", "<init>", "()V", "Lu4/e;", "available", "Lg5/g;", "source", "d", "(JI)J", "consumed", "b", "(JJI)J", "Ll6/z;", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg5/e;", "Lg5/e;", "f", "()Lg5/e;", "k", "(Lg5/e;)V", "nestedScrollNode", "getLastKnownParentNode$ui", "j", "lastKnownParentNode", "Lkotlin/Function0;", "Lf70/o0;", "Lz30/a;", "getCalculateNestedScrollScope$ui", "()Lz30/a;", "i", "(Lz30/a;)V", "calculateNestedScrollScope", "Lf70/o0;", "h", "()Lf70/o0;", "l", "(Lf70/o0;)V", "scope", "e", "coroutineScope", "Lg5/a;", "g", "()Lg5/a;", "parent", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private e nestedScrollNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private e lastKnownParentNode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private z30.a<? extends o0> calculateNestedScrollScope = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private o0 scope;

    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lf70/o0;", "a", "()Lf70/o0;"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.a<o0> {
        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o0 invoke() {
            return b.this.getScope();
        }
    }

    /* JADX INFO: renamed from: g5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", l = {222, 224}, m = "dispatchPostFling-RZ2iAVY", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0433b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f31228a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f31230c;

        C0433b(Continuation<? super C0433b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f31228a = obj;
            this.f31230c |= Integer.MIN_VALUE;
            return b.this.a(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", l = {199}, m = "dispatchPreFling-QWom1Mo", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f31231a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f31233c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f31231a = obj;
            this.f31233c |= Integer.MIN_VALUE;
            return b.this.c(0L, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (r12 == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r12 == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r8, long r10, kotlin.coroutines.Continuation<? super l6.z> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof g5.b.C0433b
            if (r0 == 0) goto L14
            r0 = r12
            g5.b$b r0 = (g5.b.C0433b) r0
            int r1 = r0.f31230c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f31230c = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            g5.b$b r0 = new g5.b$b
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f31228a
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f31230c
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            l30.v.b(r12)
            goto L71
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            l30.v.b(r12)
            goto L52
        L3a:
            l30.v.b(r12)
            g5.a r12 = r7.g()
            if (r12 != 0) goto L60
            g5.e r1 = r7.lastKnownParentNode
            if (r1 == 0) goto L59
            r6.f31230c = r3
            r2 = r8
            r4 = r10
            java.lang.Object r12 = r1.W(r2, r4, r6)
            if (r12 != r0) goto L52
            goto L70
        L52:
            l6.z r12 = (l6.z) r12
            long r8 = r12.getPackedValue()
            goto L7e
        L59:
            l6.z$a r8 = l6.z.INSTANCE
            long r8 = r8.a()
            goto L7e
        L60:
            r4 = r10
            g5.a r1 = r7.g()
            if (r1 == 0) goto L78
            r6.f31230c = r2
            r2 = r8
            java.lang.Object r12 = r1.W(r2, r4, r6)
            if (r12 != r0) goto L71
        L70:
            return r0
        L71:
            l6.z r12 = (l6.z) r12
            long r8 = r12.getPackedValue()
            goto L7e
        L78:
            l6.z$a r8 = l6.z.INSTANCE
            long r8 = r8.a()
        L7e:
            l6.z r8 = l6.z.b(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.b.a(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long b(long consumed, long available, int source) {
        g5.a aVarG = g();
        return aVarG != null ? aVarG.W0(consumed, available, source) : u4.e.INSTANCE.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r5, kotlin.coroutines.Continuation<? super l6.z> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof g5.b.c
            if (r0 == 0) goto L13
            r0 = r7
            g5.b$c r0 = (g5.b.c) r0
            int r1 = r0.f31233c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31233c = r1
            goto L18
        L13:
            g5.b$c r0 = new g5.b$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f31231a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f31233c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r7)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            l30.v.b(r7)
            g5.a r7 = r4.g()
            if (r7 == 0) goto L4a
            r0.f31233c = r3
            java.lang.Object r7 = r7.T1(r5, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            l6.z r7 = (l6.z) r7
            long r5 = r7.getPackedValue()
            goto L50
        L4a:
            l6.z$a r5 = l6.z.INSTANCE
            long r5 = r5.a()
        L50:
            l6.z r5 = l6.z.b(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.b.c(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long d(long available, int source) {
        g5.a aVarG = g();
        return aVarG != null ? aVarG.M1(available, source) : u4.e.INSTANCE.c();
    }

    public final o0 e() {
        o0 o0VarInvoke = this.calculateNestedScrollScope.invoke();
        if (o0VarInvoke != null) {
            return o0VarInvoke;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final e getNestedScrollNode() {
        return this.nestedScrollNode;
    }

    public final g5.a g() {
        e eVar = this.nestedScrollNode;
        if (eVar != null) {
            return eVar.c3();
        }
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final o0 getScope() {
        return this.scope;
    }

    public final void i(z30.a<? extends o0> aVar) {
        this.calculateNestedScrollScope = aVar;
    }

    public final void j(e eVar) {
        this.lastKnownParentNode = eVar;
    }

    public final void k(e eVar) {
        this.nestedScrollNode = eVar;
    }

    public final void l(o0 o0Var) {
        this.scope = o0Var;
    }
}
