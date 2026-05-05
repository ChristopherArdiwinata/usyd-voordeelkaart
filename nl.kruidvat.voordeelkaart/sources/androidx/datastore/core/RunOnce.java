package androidx.datastore.core;

import f70.x;
import f70.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H¤@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/datastore/core/RunOnce;", "", "<init>", "()V", "Ll30/j0;", "doRun", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitComplete", "runIfNeeded", "Lo70/a;", "runMutex", "Lo70/a;", "Lf70/x;", "didRun", "Lf70/x;", "datastore-core"}, k = 1, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public abstract class RunOnce {
    private final o70.a runMutex = o70.g.b(false, 1, null);
    private final x<j0> didRun = z.b(null, 1, null);

    /* JADX INFO: renamed from: androidx.datastore.core.RunOnce$runIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", l = {566, 517}, m = "runIfNeeded", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.d {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunOnce.this.runIfNeeded(this);
        }
    }

    public final Object awaitComplete(Continuation<? super j0> continuation) {
        Object objA0 = this.didRun.a0(continuation);
        return objA0 == q30.b.f() ? objA0 : j0.f45804a;
    }

    protected abstract Object doRun(Continuation<? super j0> continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runIfNeeded(kotlin.coroutines.Continuation<? super l30.j0> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.datastore.core.RunOnce.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = (androidx.datastore.core.RunOnce.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = new androidx.datastore.core.RunOnce$runIfNeeded$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r0 = r0.L$0
            o70.a r0 = (o70.a) r0
            l30.v.b(r8)     // Catch: java.lang.Throwable -> L31
            goto L7e
        L31:
            r8 = move-exception
            goto L89
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3b:
            java.lang.Object r2 = r0.L$0
            o70.a r2 = (o70.a) r2
            l30.v.b(r8)
            r8 = r2
            goto L5f
        L44:
            l30.v.b(r8)
            f70.x<l30.j0> r8 = r7.didRun
            boolean r8 = r8.s()
            if (r8 == 0) goto L52
            l30.j0 r8 = l30.j0.f45804a
            return r8
        L52:
            o70.a r8 = r7.runMutex
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r2 = r8.g(r5, r0)
            if (r2 != r1) goto L5f
            goto L7c
        L5f:
            f70.x<l30.j0> r2 = r7.didRun     // Catch: java.lang.Throwable -> L6d
            boolean r2 = r2.s()     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L72
            l30.j0 r0 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L6d
            r8.k(r5)
            return r0
        L6d:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
            goto L89
        L72:
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L6d
            r0.label = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r7.doRun(r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 != r1) goto L7d
        L7c:
            return r1
        L7d:
            r0 = r8
        L7e:
            f70.x<l30.j0> r8 = r7.didRun     // Catch: java.lang.Throwable -> L31
            l30.j0 r1 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L31
            r8.v0(r1)     // Catch: java.lang.Throwable -> L31
            r0.k(r5)
            return r1
        L89:
            r0.k(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.RunOnce.runIfNeeded(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
