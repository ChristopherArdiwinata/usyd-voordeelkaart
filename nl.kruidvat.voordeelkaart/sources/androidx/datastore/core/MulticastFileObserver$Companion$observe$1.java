package androidx.datastore.core;

import f70.g1;
import h70.u;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: MulticastFileObserver.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.MulticastFileObserver$Companion$observe$1", f = "MulticastFileObserver.android.kt", l = {com.adyen.threeds2.R.styleable.AppCompatTheme_listPopupWindowStyle, com.adyen.threeds2.R.styleable.AppCompatTheme_listPreferredItemHeight}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/u;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 0, 0})
final class MulticastFileObserver$Companion$observe$1 extends kotlin.coroutines.jvm.internal.m implements p<u<? super j0>, Continuation<? super j0>, Object> {
    final /* synthetic */ File $file;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MulticastFileObserver$Companion$observe$1(File file, Continuation<? super MulticastFileObserver$Companion$observe$1> continuation) {
        super(2, continuation);
        this.$file = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 invokeSuspend$lambda$0(File file, u uVar, String str) {
        if (s.e(str, file.getName())) {
            h70.n.b(uVar, j0.f45804a);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 invokeSuspend$lambda$1(g1 g1Var) {
        g1Var.d();
        return j0.f45804a;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
        MulticastFileObserver$Companion$observe$1 multicastFileObserver$Companion$observe$1 = new MulticastFileObserver$Companion$observe$1(this.$file, continuation);
        multicastFileObserver$Companion$observe$1.L$0 = obj;
        return multicastFileObserver$Companion$observe$1;
    }

    @Override // z30.p
    public final Object invoke(u<? super j0> uVar, Continuation<? super j0> continuation) {
        return ((MulticastFileObserver$Companion$observe$1) create(uVar, continuation)).invokeSuspend(j0.f45804a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
    
        if (h70.s.b(r3, r7, r6) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            l30.v.b(r7)
            goto L66
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            java.lang.Object r1 = r6.L$1
            f70.g1 r1 = (f70.g1) r1
            java.lang.Object r3 = r6.L$0
            h70.u r3 = (h70.u) r3
            l30.v.b(r7)
            goto L53
        L26:
            l30.v.b(r7)
            java.lang.Object r7 = r6.L$0
            h70.u r7 = (h70.u) r7
            java.io.File r1 = r6.$file
            androidx.datastore.core.m r4 = new androidx.datastore.core.m
            r4.<init>()
            androidx.datastore.core.MulticastFileObserver$Companion r1 = androidx.datastore.core.MulticastFileObserver.INSTANCE
            java.io.File r5 = r6.$file
            java.io.File r5 = r5.getParentFile()
            kotlin.jvm.internal.s.f(r5)
            f70.g1 r1 = androidx.datastore.core.MulticastFileObserver.Companion.access$observe(r1, r5, r4)
            l30.j0 r4 = l30.j0.f45804a
            r6.L$0 = r7
            r6.L$1 = r1
            r6.label = r3
            java.lang.Object r3 = r7.j(r4, r6)
            if (r3 != r0) goto L52
            goto L65
        L52:
            r3 = r7
        L53:
            androidx.datastore.core.n r7 = new androidx.datastore.core.n
            r7.<init>()
            r1 = 0
            r6.L$0 = r1
            r6.L$1 = r1
            r6.label = r2
            java.lang.Object r7 = h70.s.b(r3, r7, r6)
            if (r7 != r0) goto L66
        L65:
            return r0
        L66:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.MulticastFileObserver$Companion$observe$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
