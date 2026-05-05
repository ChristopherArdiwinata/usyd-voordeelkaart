package o8;

import com.adyen.threeds2.R;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: compiled from: GlobalSnapshotManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0087@¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Ll30/j0;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: GlobalSnapshotManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.GlobalSnapshotManagerKt", f = "GlobalSnapshotManager.kt", l = {R.styleable.AppCompatTheme_popupMenuStyle}, m = "globalSnapshotMonitor")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f56841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f56842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f56843d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f56844e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f56845f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56844e = obj;
            this.f56845f |= Integer.MIN_VALUE;
            return c.a(this);
        }
    }

    /* JADX INFO: compiled from: GlobalSnapshotManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.l<Object, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f56846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h70.g<j0> f56847c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AtomicBoolean atomicBoolean, h70.g<j0> gVar) {
            super(1);
            this.f56846b = atomicBoolean;
            this.f56847c = gVar;
        }

        public final void a(Object obj) {
            if (this.f56846b.compareAndSet(false, true)) {
                this.f56847c.a(j0.f45804a);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Object obj) {
            a(obj);
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0037, B:23:0x0073, B:25:0x007b, B:20:0x0062, B:19:0x005d), top: B:38:0x0023, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[Catch: all -> 0x0093, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0093, blocks: (B:27:0x008a, B:34:0x0097, B:35:0x009a, B:32:0x0095, B:12:0x0037, B:23:0x0073, B:25:0x007b, B:20:0x0062, B:19:0x005d), top: B:38:0x0023, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0070 -> B:23:0x0073). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            boolean r0 = r9 instanceof o8.c.a
            if (r0 == 0) goto L13
            r0 = r9
            o8.c$a r0 = (o8.c.a) r0
            int r1 = r0.f56845f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56845f = r1
            goto L18
        L13:
            o8.c$a r0 = new o8.c$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f56844e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f56845f
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 != r4) goto L3d
            java.lang.Object r2 = r0.f56843d
            h70.i r2 = (h70.i) r2
            java.lang.Object r6 = r0.f56842c
            h70.w r6 = (h70.w) r6
            java.lang.Object r7 = r0.f56841b
            l4.c r7 = (l4.c) r7
            java.lang.Object r8 = r0.f56840a
            java.util.concurrent.atomic.AtomicBoolean r8 = (java.util.concurrent.atomic.AtomicBoolean) r8
            l30.v.b(r9)     // Catch: java.lang.Throwable -> L3b
            goto L73
        L3b:
            r9 = move-exception
            goto L95
        L3d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L45:
            l30.v.b(r9)
            r9 = 6
            h70.g r6 = h70.j.b(r4, r5, r5, r9, r5)
            java.util.concurrent.atomic.AtomicBoolean r9 = new java.util.concurrent.atomic.AtomicBoolean
            r9.<init>(r3)
            androidx.compose.runtime.snapshots.g$a r2 = androidx.compose.runtime.snapshots.g.INSTANCE
            o8.c$b r7 = new o8.c$b
            r7.<init>(r9, r6)
            l4.c r7 = r2.j(r7)
            h70.i r2 = r6.iterator()     // Catch: java.lang.Throwable -> L3b
            r8 = r9
        L62:
            r0.f56840a = r8     // Catch: java.lang.Throwable -> L3b
            r0.f56841b = r7     // Catch: java.lang.Throwable -> L3b
            r0.f56842c = r6     // Catch: java.lang.Throwable -> L3b
            r0.f56843d = r2     // Catch: java.lang.Throwable -> L3b
            r0.f56845f = r4     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r9 = r2.a(r0)     // Catch: java.lang.Throwable -> L3b
            if (r9 != r1) goto L73
            return r1
        L73:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3b
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L8a
            java.lang.Object r9 = r2.next()     // Catch: java.lang.Throwable -> L3b
            l30.j0 r9 = (l30.j0) r9     // Catch: java.lang.Throwable -> L3b
            r8.set(r3)     // Catch: java.lang.Throwable -> L3b
            androidx.compose.runtime.snapshots.g$a r9 = androidx.compose.runtime.snapshots.g.INSTANCE     // Catch: java.lang.Throwable -> L3b
            r9.m()     // Catch: java.lang.Throwable -> L3b
            goto L62
        L8a:
            h70.n.a(r6, r5)     // Catch: java.lang.Throwable -> L93
            r7.d()
            l30.j0 r9 = l30.j0.f45804a
            return r9
        L93:
            r9 = move-exception
            goto L9b
        L95:
            throw r9     // Catch: java.lang.Throwable -> L96
        L96:
            r0 = move-exception
            h70.n.a(r6, r9)     // Catch: java.lang.Throwable -> L93
            throw r0     // Catch: java.lang.Throwable -> L93
        L9b:
            r7.d()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.c.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
