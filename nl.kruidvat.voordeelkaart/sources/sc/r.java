package sc;

import androidx.view.InterfaceC1403j;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.u;

/* JADX INFO: compiled from: lifecycles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/Lifecycle;", "Ll30/j0;", "a", "(Landroidx/lifecycle/Lifecycle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/x;", "observer", "b", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/x;)V", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: compiled from: lifecycles.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.util.LifecyclesKt", f = "lifecycles.kt", l = {R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle}, m = "awaitStarted")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f68819d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f68820e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f68819d = obj;
            this.f68820e |= Integer.MIN_VALUE;
            return r.a(null, this);
        }
    }

    /* JADX INFO: compiled from: lifecycles.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"sc/r$b", "Landroidx/lifecycle/j;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Ll30/j0;", "onStart", "(Landroidx/lifecycle/LifecycleOwner;)V", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC1403j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<j0> f68821a;

        /* JADX WARN: Multi-variable type inference failed */
        b(f70.n<? super j0> nVar) {
            this.f68821a = nVar;
        }

        @Override // androidx.view.InterfaceC1403j
        public void onStart(LifecycleOwner owner) {
            f70.n<j0> nVar = this.f68821a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(j0.f45804a));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, sc.r$b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(androidx.view.Lifecycle r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            boolean r0 = r7 instanceof sc.r.a
            if (r0 == 0) goto L13
            r0 = r7
            sc.r$a r0 = (sc.r.a) r0
            int r1 = r0.f68820e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68820e = r1
            goto L18
        L13:
            sc.r$a r0 = new sc.r$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f68819d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f68820e
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.f68817b
            kotlin.jvm.internal.n0 r6 = (kotlin.jvm.internal.n0) r6
            java.lang.Object r0 = r0.f68816a
            androidx.lifecycle.Lifecycle r0 = (androidx.view.Lifecycle) r0
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L31
            goto L8f
        L31:
            r7 = move-exception
            goto L9b
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            l30.v.b(r7)
            androidx.lifecycle.Lifecycle$State r7 = r6.getState()
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r7 = r7.b(r2)
            if (r7 == 0) goto L4d
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L4d:
            kotlin.jvm.internal.n0 r7 = new kotlin.jvm.internal.n0
            r7.<init>()
            r0.f68816a = r6     // Catch: java.lang.Throwable -> L84
            r0.f68817b = r7     // Catch: java.lang.Throwable -> L84
            r2 = 0
            r0.f68818c = r2     // Catch: java.lang.Throwable -> L84
            r0.f68820e = r3     // Catch: java.lang.Throwable -> L84
            f70.p r2 = new f70.p     // Catch: java.lang.Throwable -> L84
            kotlin.coroutines.Continuation r4 = q30.b.c(r0)     // Catch: java.lang.Throwable -> L84
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L84
            r2.B()     // Catch: java.lang.Throwable -> L84
            sc.r$b r3 = new sc.r$b     // Catch: java.lang.Throwable -> L84
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L84
            r7.f45123a = r3     // Catch: java.lang.Throwable -> L84
            kotlin.jvm.internal.s.f(r3)     // Catch: java.lang.Throwable -> L84
            androidx.lifecycle.x r3 = (androidx.view.InterfaceC1417x) r3     // Catch: java.lang.Throwable -> L84
            r6.a(r3)     // Catch: java.lang.Throwable -> L84
            java.lang.Object r2 = r2.u()     // Catch: java.lang.Throwable -> L84
            java.lang.Object r3 = q30.b.f()     // Catch: java.lang.Throwable -> L84
            if (r2 != r3) goto L8a
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch: java.lang.Throwable -> L84
            goto L8a
        L84:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
            goto L9b
        L8a:
            if (r2 != r1) goto L8d
            return r1
        L8d:
            r0 = r6
            r6 = r7
        L8f:
            T r6 = r6.f45123a
            androidx.lifecycle.x r6 = (androidx.view.InterfaceC1417x) r6
            if (r6 == 0) goto L98
            r0.d(r6)
        L98:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L9b:
            T r6 = r6.f45123a
            androidx.lifecycle.x r6 = (androidx.view.InterfaceC1417x) r6
            if (r6 == 0) goto La4
            r0.d(r6)
        La4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: sc.r.a(androidx.lifecycle.Lifecycle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void b(Lifecycle lifecycle, InterfaceC1417x interfaceC1417x) {
        lifecycle.d(interfaceC1417x);
        lifecycle.a(interfaceC1417x);
    }
}
