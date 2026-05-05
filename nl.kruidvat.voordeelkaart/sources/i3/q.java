package i3;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f3.TextContextMenuData;
import f70.b2;
import f70.o0;
import f70.q0;
import kotlin.C3837g5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Be\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u001e\u0010\u000b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0013R:\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R:\u0010\u000b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010(\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010:\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010!R\u0016\u0010=\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Li3/q;", "Ln5/m;", "Ln5/h;", "Lj3/j;", "Li3/s;", "requester", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onShow", "onHide", "Ll5/a0;", "Lu4/g;", "computeContentBounds", "<init>", "(Li3/s;Lz30/l;Lz30/l;Lz30/l;)V", "toolbarRequester", "p3", "(Li3/s;)V", "I2", "()V", "J2", "o3", "k3", "destinationCoordinates", "Lu4/e;", "y1", "(Ll5/a0;)J", "D1", "(Ll5/a0;)Lu4/g;", "Lf3/c;", "u0", "()Lf3/c;", "r", "Li3/s;", "getRequester", "()Li3/s;", "setRequester", "x", "Lz30/l;", "j3", "()Lz30/l;", "n3", "(Lz30/l;)V", "y", "i3", "m3", "A", "getComputeContentBounds", "l3", "Lf70/b2;", "B", "Lf70/b2;", "textToolbarJob", "C", "Lz3/t5;", "h3", "derivedData", m20.a.f49006c, "Lu4/g;", "previousContentBounds", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q extends n5.m implements n5.h, j3.j {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private z30.l<? super InterfaceC2371a0, u4.g> computeContentBounds;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private b2 textToolbarJob;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final InterfaceC3928t5 derivedData = C3837g5.e(new z30.a() { // from class: i3.p
        @Override // z30.a
        public final Object invoke() {
            return q.g3(this.f36533a);
        }
    });

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private u4.g previousContentBounds = u4.g.INSTANCE.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private s requester;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super Continuation<? super j0>, ? extends Object> onShow;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super Continuation<? super j0>, ? extends Object> onHide;

    /* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", f = "TextContextMenuToolbarHandlerModifier.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36538b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j3.k f36540d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j3.k kVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f36540d = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return q.this.new a(this.f36540d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
        
            if (r7.invoke(r6) == r0) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f36538b
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L32
                if (r1 == r5) goto L2e
                if (r1 == r4) goto L28
                if (r1 == r3) goto L24
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1c:
                java.lang.Object r0 = r6.f36537a
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                l30.v.b(r7)
                goto L7b
            L24:
                l30.v.b(r7)
                goto L64
            L28:
                l30.v.b(r7)     // Catch: java.lang.Throwable -> L2c
                goto L53
            L2c:
                r7 = move-exception
                goto L67
            L2e:
                l30.v.b(r7)     // Catch: java.lang.Throwable -> L2c
                goto L46
            L32:
                l30.v.b(r7)
                i3.q r7 = i3.q.this     // Catch: java.lang.Throwable -> L2c
                z30.l r7 = r7.j3()     // Catch: java.lang.Throwable -> L2c
                if (r7 == 0) goto L46
                r6.f36538b = r5     // Catch: java.lang.Throwable -> L2c
                java.lang.Object r7 = r7.invoke(r6)     // Catch: java.lang.Throwable -> L2c
                if (r7 != r0) goto L46
                goto L79
            L46:
                j3.k r7 = r6.f36540d     // Catch: java.lang.Throwable -> L2c
                i3.q r1 = i3.q.this     // Catch: java.lang.Throwable -> L2c
                r6.f36538b = r4     // Catch: java.lang.Throwable -> L2c
                java.lang.Object r7 = r7.a(r1, r6)     // Catch: java.lang.Throwable -> L2c
                if (r7 != r0) goto L53
                goto L79
            L53:
                i3.q r7 = i3.q.this
                z30.l r7 = r7.i3()
                if (r7 == 0) goto L64
                r6.f36538b = r3
                java.lang.Object r7 = r7.invoke(r6)
                if (r7 != r0) goto L64
                goto L79
            L64:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            L67:
                i3.q r1 = i3.q.this
                z30.l r1 = r1.i3()
                if (r1 == 0) goto L7c
                r6.f36537a = r7
                r6.f36538b = r2
                java.lang.Object r1 = r1.invoke(r6)
                if (r1 != r0) goto L7a
            L79:
                return r0
            L7a:
                r0 = r7
            L7b:
                r7 = r0
            L7c:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: i3.q.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public q(s sVar, z30.l<? super Continuation<? super j0>, ? extends Object> lVar, z30.l<? super Continuation<? super j0>, ? extends Object> lVar2, z30.l<? super InterfaceC2371a0, u4.g> lVar3) {
        this.requester = sVar;
        this.onShow = lVar;
        this.onHide = lVar2;
        this.computeContentBounds = lVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextContextMenuData g3(q qVar) {
        return qVar.getIsAttached() ? l.c(qVar) : TextContextMenuData.INSTANCE.a();
    }

    private final TextContextMenuData h3() {
        return (TextContextMenuData) this.derivedData.getValue();
    }

    @Override // j3.j
    public u4.g D1(InterfaceC2371a0 destinationCoordinates) {
        if (!getIsAttached()) {
            return this.previousContentBounds;
        }
        u4.g gVarInvoke = this.computeContentBounds.invoke(destinationCoordinates);
        if (gVarInvoke == null) {
            return this.previousContentBounds;
        }
        this.previousContentBounds = gVarInvoke;
        return gVarInvoke;
    }

    @Override // o4.m.c
    public void I2() {
        super.I2();
        this.requester.e(r.Attached);
        this.requester.d(this);
    }

    @Override // o4.m.c
    public void J2() {
        this.requester.e(r.Detached);
        this.requester.d(null);
        super.J2();
    }

    public final z30.l<Continuation<? super j0>, Object> i3() {
        return this.onHide;
    }

    public final z30.l<Continuation<? super j0>, Object> j3() {
        return this.onShow;
    }

    public final void k3() {
        b2 b2Var = this.textToolbarJob;
        if (b2Var == null) {
            return;
        }
        b2.a.a(b2Var, null, 1, null);
        this.textToolbarJob = null;
    }

    public final void l3(z30.l<? super InterfaceC2371a0, u4.g> lVar) {
        this.computeContentBounds = lVar;
    }

    public final void m3(z30.l<? super Continuation<? super j0>, ? extends Object> lVar) {
        this.onHide = lVar;
    }

    public final void n3(z30.l<? super Continuation<? super j0>, ? extends Object> lVar) {
        this.onShow = lVar;
    }

    public final void o3() {
        j3.k kVar;
        if (getIsAttached()) {
            b2 b2Var = this.textToolbarJob;
            if ((b2Var == null || !b2Var.e()) && (kVar = (j3.k) n5.i.a(this, j3.n.f())) != null) {
                this.textToolbarJob = f70.k.d(y2(), null, q0.UNDISPATCHED, new a(kVar, null), 1, null);
            }
        }
    }

    public final void p3(s toolbarRequester) {
        this.requester.d(null);
        this.requester = toolbarRequester;
        toolbarRequester.d(this);
        this.requester.e(getIsAttached() ? r.Attached : r.Detached);
    }

    @Override // j3.j
    public TextContextMenuData u0() {
        return h3();
    }

    @Override // j3.j
    public long y1(InterfaceC2371a0 destinationCoordinates) {
        return D1(destinationCoordinates).l();
    }
}
