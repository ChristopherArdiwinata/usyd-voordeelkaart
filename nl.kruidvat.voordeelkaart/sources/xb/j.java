package xb;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2407j0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.u;

/* JADX INFO: compiled from: ConstraintsSizeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\"\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lxb/j;", "Lmc/i;", "Ll5/j0;", "<init>", "()V", "Lmc/g;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll30/j0;", "I", "(J)V", "J", "latestConstraints", "", "Lkotlin/coroutines/Continuation;", "e", "Ljava/util/List;", "continuations", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j implements mc.i, InterfaceC2407j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long latestConstraints = yb.o.g();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<Continuation<j0>> continuations = new ArrayList();

    /* JADX INFO: compiled from: ConstraintsSizeResolver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.compose.ConstraintsSizeResolver", f = "ConstraintsSizeResolver.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle}, m = "size")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f86556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f86557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f86558c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f86560e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f86558c = obj;
            this.f86560e |= Integer.MIN_VALUE;
            return j.this.g(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    public final void I(long constraints) {
        this.latestConstraints = constraints;
        if (l6.c.p(constraints)) {
            return;
        }
        List<Continuation<j0>> list = this.continuations;
        if (list.isEmpty()) {
            return;
        }
        this.continuations = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Continuation continuation = (Continuation) it.next();
            u.Companion companion = l30.u.INSTANCE;
            continuation.resumeWith(l30.u.b(j0.f45804a));
        }
    }

    @Override // kotlin.InterfaceC2407j0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        I(j11);
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: xb.i
            @Override // z30.l
            public final Object invoke(Object obj) {
                return j.H(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, f70.p, java.lang.Object] */
    @Override // mc.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(kotlin.coroutines.Continuation<? super mc.Size> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof xb.j.a
            if (r0 == 0) goto L13
            r0 = r8
            xb.j$a r0 = (xb.j.a) r0
            int r1 = r0.f86560e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f86560e = r1
            goto L18
        L13:
            xb.j$a r0 = new xb.j$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f86558c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f86560e
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.f86556a
            kotlin.jvm.internal.n0 r0 = (kotlin.jvm.internal.n0) r0
            l30.v.b(r8)     // Catch: java.lang.Throwable -> L2d
            goto L7a
        L2d:
            r8 = move-exception
            goto L86
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            l30.v.b(r8)
            long r4 = r7.latestConstraints
            boolean r8 = l6.c.p(r4)
            if (r8 == 0) goto L92
            kotlin.jvm.internal.n0 r8 = new kotlin.jvm.internal.n0
            r8.<init>()
            r0.f86556a = r8     // Catch: java.lang.Throwable -> L71
            r2 = 0
            r0.f86557b = r2     // Catch: java.lang.Throwable -> L71
            r0.f86560e = r3     // Catch: java.lang.Throwable -> L71
            f70.p r2 = new f70.p     // Catch: java.lang.Throwable -> L71
            kotlin.coroutines.Continuation r4 = q30.b.c(r0)     // Catch: java.lang.Throwable -> L71
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L71
            r2.B()     // Catch: java.lang.Throwable -> L71
            r8.f45123a = r2     // Catch: java.lang.Throwable -> L71
            java.util.List r3 = E(r7)     // Catch: java.lang.Throwable -> L71
            r3.add(r2)     // Catch: java.lang.Throwable -> L71
            java.lang.Object r2 = r2.u()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r3 = q30.b.f()     // Catch: java.lang.Throwable -> L71
            if (r2 != r3) goto L76
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch: java.lang.Throwable -> L71
            goto L76
        L71:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
            goto L86
        L76:
            if (r2 != r1) goto L79
            return r1
        L79:
            r0 = r8
        L7a:
            java.util.List<kotlin.coroutines.Continuation<l30.j0>> r8 = r7.continuations
            T r0 = r0.f45123a
            java.util.Collection r8 = kotlin.jvm.internal.u0.a(r8)
            r8.remove(r0)
            goto L92
        L86:
            java.util.List<kotlin.coroutines.Continuation<l30.j0>> r1 = r7.continuations
            T r0 = r0.f45123a
            java.util.Collection r1 = kotlin.jvm.internal.u0.a(r1)
            r1.remove(r0)
            throw r8
        L92:
            long r0 = r7.latestConstraints
            mc.g r8 = yb.o.q(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: xb.j.g(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
