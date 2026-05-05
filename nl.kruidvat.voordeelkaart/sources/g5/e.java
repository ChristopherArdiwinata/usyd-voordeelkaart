package g5;

import com.adyen.threeds2.R;
import f70.o0;
import f70.p0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import n5.i2;
import n5.j2;
import o4.m;

/* JADX INFO: compiled from: NestedScrollNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ!\u0010 \u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b \u0010\bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00106\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u00108\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010$R\u001a\u0010=\u001a\u0002098BX\u0082\u0004¢\u0006\f\u0012\u0004\b<\u0010\u000e\u001a\u0004\b:\u0010;R\u0016\u0010?\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010-¨\u0006@"}, d2 = {"Lg5/e;", "Ln5/i2;", "Lg5/a;", "Lo4/m$c;", "connection", "Lg5/b;", "dispatcher", "<init>", "(Lg5/a;Lg5/b;)V", "newDispatcher", "Ll30/j0;", "e3", "(Lg5/b;)V", "f3", "()V", "d3", "Lu4/e;", "available", "Lg5/g;", "source", "M1", "(JI)J", "consumed", "W0", "(JJI)J", "Ll6/z;", "T1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I2", "J2", "g3", "p", "Lg5/a;", "getConnection", "()Lg5/a;", "setConnection", "(Lg5/a;)V", "q", "Lg5/b;", "resolvedDispatcher", "r", "Lg5/e;", "getLastKnownParentNode$ui", "()Lg5/e;", "setLastKnownParentNode$ui", "(Lg5/e;)V", "lastKnownParentNode", "", "x", "Ljava/lang/Object;", "U", "()Ljava/lang/Object;", "traverseKey", "b3", "parentConnection", "Lf70/o0;", "a3", "()Lf70/o0;", "getNestedCoroutineScope$annotations", "nestedCoroutineScope", "c3", "parentNestedScrollNode", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends m.c implements i2, g5.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private g5.a connection;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private g5.b resolvedDispatcher;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private e lastKnownParentNode;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Object traverseKey;

    /* JADX INFO: compiled from: NestedScrollNode.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", l = {R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_windowActionBarOverlay}, m = "onPostFling-RZ2iAVY", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f31240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f31241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f31242c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f31244e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f31242c = obj;
            this.f31244e |= Integer.MIN_VALUE;
            return e.this.W(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: NestedScrollNode.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", l = {106, 107}, m = "onPreFling-QWom1Mo", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f31245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f31246b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f31248d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f31246b = obj;
            this.f31248d |= Integer.MIN_VALUE;
            return e.this.T1(0L, this);
        }
    }

    /* JADX INFO: compiled from: NestedScrollNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lf70/o0;", "a", "()Lf70/o0;"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements z30.a<o0> {
        c() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o0 invoke() {
            return e.this.a3();
        }
    }

    public e(g5.a aVar, g5.b bVar) {
        this.connection = aVar;
        this.resolvedDispatcher = bVar == null ? new g5.b() : bVar;
        this.traverseKey = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o0 a3() {
        e eVarC3 = c3();
        o0 o0VarA3 = eVarC3 != null ? eVarC3.a3() : null;
        if (o0VarA3 != null && p0.h(o0VarA3)) {
            return o0VarA3;
        }
        o0 scope = this.resolvedDispatcher.getScope();
        if (scope != null) {
            return scope;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    private final g5.a b3() {
        if (getIsAttached()) {
            return c3();
        }
        return null;
    }

    private final void d3() {
        if (this.resolvedDispatcher.getNestedScrollNode() == this) {
            this.resolvedDispatcher.k(null);
        }
    }

    private final void e3(g5.b newDispatcher) {
        d3();
        if (newDispatcher == null) {
            this.resolvedDispatcher = new g5.b();
        } else if (!s.e(newDispatcher, this.resolvedDispatcher)) {
            this.resolvedDispatcher = newDispatcher;
        }
        if (getIsAttached()) {
            f3();
        }
    }

    private final void f3() {
        this.resolvedDispatcher.k(this);
        this.resolvedDispatcher.j(null);
        this.lastKnownParentNode = null;
        this.resolvedDispatcher.i(new c());
        this.resolvedDispatcher.l(y2());
    }

    @Override // o4.m.c
    public void I2() {
        f3();
    }

    @Override // o4.m.c
    public void J2() {
        e eVar = (e) f.b(this);
        this.lastKnownParentNode = eVar;
        this.resolvedDispatcher.j(eVar);
        d3();
    }

    @Override // g5.a
    public long M1(long available, int source) {
        g5.a aVarB3 = b3();
        long jM1 = aVarB3 != null ? aVarB3.M1(available, source) : u4.e.INSTANCE.c();
        return u4.e.q(jM1, this.connection.M1(u4.e.p(available, jM1), source));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r11 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        if (r11 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // g5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object T1(long r9, kotlin.coroutines.Continuation<? super l6.z> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof g5.e.b
            if (r0 == 0) goto L13
            r0 = r11
            g5.e$b r0 = (g5.e.b) r0
            int r1 = r0.f31248d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31248d = r1
            goto L18
        L13:
            g5.e$b r0 = new g5.e$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f31246b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f31248d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            long r9 = r0.f31245a
            l30.v.b(r11)
            goto L72
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            long r9 = r0.f31245a
            l30.v.b(r11)
            goto L50
        L3c:
            l30.v.b(r11)
            g5.a r11 = r8.b3()
            if (r11 == 0) goto L5a
            r0.f31245a = r9
            r0.f31248d = r4
            java.lang.Object r11 = r11.T1(r9, r0)
            if (r11 != r1) goto L50
            goto L71
        L50:
            l6.z r11 = (l6.z) r11
            long r4 = r11.getPackedValue()
        L56:
            r6 = r4
            r4 = r9
            r9 = r6
            goto L61
        L5a:
            l6.z$a r11 = l6.z.INSTANCE
            long r4 = r11.a()
            goto L56
        L61:
            g5.a r11 = r8.connection
            long r4 = l6.z.k(r4, r9)
            r0.f31245a = r9
            r0.f31248d = r3
            java.lang.Object r11 = r11.T1(r4, r0)
            if (r11 != r1) goto L72
        L71:
            return r1
        L72:
            l6.z r11 = (l6.z) r11
            long r0 = r11.getPackedValue()
            long r9 = l6.z.l(r9, r0)
            l6.z r9 = l6.z.b(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.e.T1(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: U, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // g5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object W(long r11, long r13, kotlin.coroutines.Continuation<? super l6.z> r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof g5.e.a
            if (r0 == 0) goto L14
            r0 = r15
            g5.e$a r0 = (g5.e.a) r0
            int r1 = r0.f31244e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f31244e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            g5.e$a r0 = new g5.e$a
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.f31242c
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f31244e
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L40
            if (r1 == r2) goto L38
            if (r1 != r7) goto L30
            long r11 = r6.f31240a
            l30.v.b(r15)
            goto L81
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L38:
            long r13 = r6.f31241b
            long r11 = r6.f31240a
            l30.v.b(r15)
            goto L56
        L40:
            l30.v.b(r15)
            g5.a r1 = r10.connection
            r6.f31240a = r11
            r6.f31241b = r13
            r6.f31244e = r2
            r2 = r11
            r4 = r13
            java.lang.Object r15 = r1.W(r2, r4, r6)
            if (r15 != r0) goto L54
            goto L7f
        L54:
            r11 = r2
            r13 = r4
        L56:
            l6.z r15 = (l6.z) r15
            long r8 = r15.getPackedValue()
            boolean r15 = r10.getIsAttached()
            if (r15 == 0) goto L68
            g5.a r15 = r10.b3()
        L66:
            r1 = r15
            goto L6b
        L68:
            g5.e r15 = r10.lastKnownParentNode
            goto L66
        L6b:
            if (r1 == 0) goto L89
            long r2 = l6.z.l(r11, r8)
            long r4 = l6.z.k(r13, r8)
            r6.f31240a = r8
            r6.f31244e = r7
            java.lang.Object r15 = r1.W(r2, r4, r6)
            if (r15 != r0) goto L80
        L7f:
            return r0
        L80:
            r11 = r8
        L81:
            l6.z r15 = (l6.z) r15
            long r13 = r15.getPackedValue()
            r8 = r11
            goto L8f
        L89:
            l6.z$a r11 = l6.z.INSTANCE
            long r13 = r11.a()
        L8f:
            long r11 = l6.z.l(r8, r13)
            l6.z r11 = l6.z.b(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.e.W(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // g5.a
    public long W0(long consumed, long available, int source) {
        long jW0 = this.connection.W0(consumed, available, source);
        g5.a aVarB3 = b3();
        return u4.e.q(jW0, aVarB3 != null ? aVarB3.W0(u4.e.q(consumed, jW0), u4.e.p(available, jW0), source) : u4.e.INSTANCE.c());
    }

    public final e c3() {
        if (getIsAttached()) {
            return (e) j2.b(this);
        }
        return null;
    }

    public final void g3(g5.a connection, g5.b dispatcher) {
        this.connection = connection;
        e3(dispatcher);
    }
}
