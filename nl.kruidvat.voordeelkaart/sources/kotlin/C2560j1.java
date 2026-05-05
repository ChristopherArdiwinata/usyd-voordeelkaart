package kotlin;

import com.adyen.threeds2.R;
import h5.PointerInputChange;
import h5.c;
import h5.h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import l30.j0;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: p2.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForEachGesture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001e\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0080@¢\u0006\u0004\b\u0007\u0010\b\u001a8\u0010\u000e\u001a\u00020\u0006*\u00020\t2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lh5/c;", "", "a", "(Lh5/c;)Z", "Lh5/p;", "pass", "Ll30/j0;", "b", "(Lh5/c;Lh5/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/h0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "d", "(Lh5/h0;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2560j1 {

    /* JADX INFO: renamed from: p2.j1$a */
    /* JADX INFO: compiled from: ForEachGesture.kt */
    @f(c = "androidx.compose.foundation.gestures.ForEachGestureKt", f = "ForEachGesture.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingRight}, m = "awaitAllPointersUp", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59699d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59698c = obj;
            this.f59699d |= Integer.MIN_VALUE;
            return C2560j1.b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: p2.j1$b */
    /* JADX INFO: compiled from: ForEachGesture.kt */
    @f(c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2", f = "ForEachGesture.kt", l = {102, 105, 110}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends k implements p<c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f59700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f59701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f59702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p<c, Continuation<? super j0>, Object> f59703e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(h hVar, p<? super c, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f59702d = hVar;
            this.f59703e = pVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, Continuation<? super j0> continuation) {
            return ((b) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f59702d, this.f59703e, continuation);
            bVar.f59701c = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
        
            if (r9 != r0) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [h5.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v3, types: [h5.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r9v12 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005a -> B:12:0x0029). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0071 -> B:12:0x0029). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r8.f59700b
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L35
                if (r1 == r5) goto L2d
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r8.f59701c
                h5.c r1 = (h5.c) r1
                l30.v.b(r9)
                goto L29
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L22:
                java.lang.Object r1 = r8.f59701c
                h5.c r1 = (h5.c) r1
                l30.v.b(r9)     // Catch: java.util.concurrent.CancellationException -> L2b
            L29:
                r9 = r1
                goto L3c
            L2b:
                r9 = move-exception
                goto L61
            L2d:
                java.lang.Object r1 = r8.f59701c
                h5.c r1 = (h5.c) r1
                l30.v.b(r9)     // Catch: java.util.concurrent.CancellationException -> L2b
                goto L52
            L35:
                l30.v.b(r9)
                java.lang.Object r9 = r8.f59701c
                h5.c r9 = (h5.c) r9
            L3c:
                p30.h r1 = r8.f59702d
                boolean r1 = f70.d2.n(r1)
                if (r1 == 0) goto L75
                z30.p<h5.c, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r1 = r8.f59703e     // Catch: java.util.concurrent.CancellationException -> L5d
                r8.f59701c = r9     // Catch: java.util.concurrent.CancellationException -> L5d
                r8.f59700b = r5     // Catch: java.util.concurrent.CancellationException -> L5d
                java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5d
                if (r1 != r0) goto L51
                goto L73
            L51:
                r1 = r9
            L52:
                r8.f59701c = r1     // Catch: java.util.concurrent.CancellationException -> L2b
                r8.f59700b = r3     // Catch: java.util.concurrent.CancellationException -> L2b
                java.lang.Object r9 = kotlin.C2560j1.c(r1, r4, r8, r5, r4)     // Catch: java.util.concurrent.CancellationException -> L2b
                if (r9 != r0) goto L29
                goto L73
            L5d:
                r1 = move-exception
                r7 = r1
                r1 = r9
                r9 = r7
            L61:
                p30.h r6 = r8.f59702d
                boolean r6 = f70.d2.n(r6)
                if (r6 == 0) goto L74
                r8.f59701c = r1
                r8.f59700b = r2
                java.lang.Object r9 = kotlin.C2560j1.c(r1, r4, r8, r5, r4)
                if (r9 != r0) goto L29
            L73:
                return r0
            L74:
                throw r9
            L75:
                l30.j0 r9 = l30.j0.f45804a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2560j1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final boolean a(c cVar) {
        List<PointerInputChange> listC = cVar.f1().c();
        int size = listC.size();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                break;
            }
            if (listC.get(i11).getPressed()) {
                z11 = true;
                break;
            }
            i11++;
        }
        return !z11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (a(r7) == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:19:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(h5.c r7, h5.p r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            boolean r0 = r9 instanceof kotlin.C2560j1.a
            if (r0 == 0) goto L13
            r0 = r9
            p2.j1$a r0 = (kotlin.C2560j1.a) r0
            int r1 = r0.f59699d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59699d = r1
            goto L18
        L13:
            p2.j1$a r0 = new p2.j1$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f59698c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59699d
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.f59697b
            h5.p r7 = (h5.p) r7
            java.lang.Object r8 = r0.f59696a
            h5.c r8 = (h5.c) r8
            l30.v.b(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L52
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            l30.v.b(r9)
            boolean r9 = a(r7)
            if (r9 != 0) goto L6f
        L45:
            r0.f59696a = r7
            r0.f59697b = r8
            r0.f59699d = r3
            java.lang.Object r9 = r7.r0(r8, r0)
            if (r9 != r1) goto L52
            return r1
        L52:
            h5.n r9 = (h5.n) r9
            java.util.List r9 = r9.c()
            int r2 = r9.size()
            r4 = 0
        L5d:
            if (r4 >= r2) goto L6f
            java.lang.Object r5 = r9.get(r4)
            h5.z r5 = (h5.PointerInputChange) r5
            boolean r5 = r5.getPressed()
            if (r5 == 0) goto L6c
            goto L45
        L6c:
            int r4 = r4 + 1
            goto L5d
        L6f:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2560j1.b(h5.c, h5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object c(c cVar, h5.p pVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pVar = h5.p.Final;
        }
        return b(cVar, pVar, continuation);
    }

    public static final Object d(h0 h0Var, p<? super c, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objF0 = h0Var.f0(new b(continuation.getContext(), pVar, null), continuation);
        return objF0 == q30.b.f() ? objF0 : j0.f45804a;
    }
}
