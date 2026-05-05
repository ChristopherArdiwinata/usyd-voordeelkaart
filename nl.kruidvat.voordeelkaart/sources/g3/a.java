package g3;

import com.adyen.threeds2.R;
import h5.c;
import h5.h0;
import kotlin.C2560j1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import l30.j0;
import u4.e;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: RightClickGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0080@¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0014\u0010\t\u001a\u00020\b*\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lh5/h0;", "Lkotlin/Function1;", "Lu4/e;", "Ll30/j0;", "onDown", "c", "(Lh5/h0;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/c;", "Lh5/z;", "b", "(Lh5/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RightClickGestures.kt */
    @f(c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt", f = "RightClickGestures.kt", l = {45}, m = "awaitFirstRightClickDown", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0430a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f31185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f31186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f31187c;

        C0430a(Continuation<? super C0430a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f31186b = obj;
            this.f31187c |= Integer.MIN_VALUE;
            return a.b(null, this);
        }
    }

    /* JADX INFO: compiled from: RightClickGestures.kt */
    @f(c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt$onRightClickDown$2", f = "RightClickGestures.kt", l = {32, 35}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends k implements p<c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f31188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f31189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<e, j0> f31190d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(l<? super e, j0> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f31190d = lVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, Continuation<? super j0> continuation) {
            return ((b) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f31190d, continuation);
            bVar.f31189c = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r8 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r7.f31188b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r8)
                goto L53
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                java.lang.Object r1 = r7.f31189c
                h5.c r1 = (h5.c) r1
                l30.v.b(r8)
                goto L35
            L22:
                l30.v.b(r8)
                java.lang.Object r8 = r7.f31189c
                r1 = r8
                h5.c r1 = (h5.c) r1
                r7.f31189c = r1
                r7.f31188b = r3
                java.lang.Object r8 = g3.a.a(r1, r7)
                if (r8 != r0) goto L35
                goto L52
            L35:
                h5.z r8 = (h5.PointerInputChange) r8
                r8.a()
                z30.l<u4.e, l30.j0> r4 = r7.f31190d
                long r5 = r8.getPosition()
                u4.e r8 = u4.e.d(r5)
                r4.invoke(r8)
                r8 = 0
                r7.f31189c = r8
                r7.f31188b = r2
                java.lang.Object r8 = kotlin.C2517a3.t(r1, r8, r7, r3, r8)
                if (r8 != r0) goto L53
            L52:
                return r0
            L53:
                h5.z r8 = (h5.PointerInputChange) r8
                if (r8 == 0) goto L5a
                r8.a()
            L5a:
                l30.j0 r8 = l30.j0.f45804a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: g3.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(h5.c r8, kotlin.coroutines.Continuation<? super h5.PointerInputChange> r9) {
        /*
            boolean r0 = r9 instanceof g3.a.C0430a
            if (r0 == 0) goto L13
            r0 = r9
            g3.a$a r0 = (g3.a.C0430a) r0
            int r1 = r0.f31187c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31187c = r1
            goto L18
        L13:
            g3.a$a r0 = new g3.a$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f31186b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f31187c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f31185a
            h5.c r8 = (h5.c) r8
            l30.v.b(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            l30.v.b(r9)
        L38:
            r0.f31185a = r8
            r0.f31187c = r3
            r9 = 0
            java.lang.Object r9 = h5.c.R(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            h5.n r9 = (h5.n) r9
            int r2 = r9.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_BUTTONS java.lang.String()
            boolean r2 = h5.r.f(r2)
            if (r2 == 0) goto L38
            java.util.List r2 = r9.c()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5a:
            if (r6 >= r4) goto L6c
            java.lang.Object r7 = r2.get(r6)
            h5.z r7 = (h5.PointerInputChange) r7
            boolean r7 = h5.o.a(r7)
            if (r7 != 0) goto L69
            goto L38
        L69:
            int r6 = r6 + 1
            goto L5a
        L6c:
            java.util.List r8 = r9.c()
            java.lang.Object r8 = r8.get(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.a.b(h5.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object c(h0 h0Var, l<? super e, j0> lVar, Continuation<? super j0> continuation) {
        Object objD = C2560j1.d(h0Var, new b(lVar, null), continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }
}
