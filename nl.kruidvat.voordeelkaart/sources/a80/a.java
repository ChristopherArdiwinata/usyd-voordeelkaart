package a80;

import com.adyen.threeds2.R;
import h5.h0;
import h5.l0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: DetectMouseWheelZoom.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aB\u0010\n\u001a\u00020\b*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005H\u0080@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lh5/h0;", "Lkotlin/Function1;", "Lh5/l0;", "", "canZoom", "Lkotlin/Function2;", "", "Lu4/e;", "Ll30/j0;", "onZoom", "a", "(Lh5/h0;Lz30/l;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "zoomable"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DetectMouseWheelZoom.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.DetectMouseWheelZoomKt$detectMouseWheelZoom$2", f = "DetectMouseWheelZoom.kt", l = {17}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 3, 0})
    static final class C0005a extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f1047c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<l0, Boolean> f1048d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p<Float, u4.e, j0> f1049e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0005a(z30.l<? super l0, Boolean> lVar, z30.p<? super Float, ? super u4.e, j0> pVar, Continuation<? super C0005a> continuation) {
            super(2, continuation);
            this.f1048d = lVar;
            this.f1049e = pVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super j0> continuation) {
            return ((C0005a) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0005a c0005a = new C0005a(this.f1048d, this.f1049e, continuation);
            c0005a.f1047c = obj;
            return c0005a;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:12:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.f1047c
                h5.c r0 = (h5.c) r0
                java.lang.Object r1 = q30.b.f()
                int r2 = r8.f1046b
                r3 = 1
                if (r2 == 0) goto L1b
                if (r2 != r3) goto L13
                l30.v.b(r9)
                goto L2a
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1b:
                l30.v.b(r9)
            L1e:
                r8.f1047c = r0
                r8.f1046b = r3
                r9 = 0
                java.lang.Object r9 = h5.c.R(r0, r9, r8, r3, r9)
                if (r9 != r1) goto L2a
                return r1
            L2a:
                h5.n r9 = (h5.n) r9
                int r2 = r9.getType()
                h5.q$a r4 = h5.q.INSTANCE
                int r4 = r4.f()
                boolean r2 = h5.q.i(r2, r4)
                if (r2 == 0) goto L1e
                z30.l<h5.l0, java.lang.Boolean> r2 = r8.f1048d
                int r4 = r9.getKeyboardModifiers()
                h5.l0 r4 = h5.l0.a(r4)
                java.lang.Object r2 = r2.invoke(r4)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L1e
                java.util.List r9 = r9.c()
                r2 = 0
                java.lang.Object r9 = r9.get(r2)
                h5.z r9 = (h5.PointerInputChange) r9
                long r4 = r9.getScrollDelta()
                r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r4 = r4 & r6
                int r2 = (int) r4
                float r2 = java.lang.Float.intBitsToFloat(r2)
                r4 = -1097229926(0xffffffffbe99999a, float:-0.3)
                float r2 = r2 * r4
                r4 = 1065353216(0x3f800000, float:1.0)
                float r2 = r2 + r4
                r5 = 1059648963(0x3f28f5c3, float:0.66)
                r6 = 1069547520(0x3fc00000, float:1.5)
                float r2 = f40.k.m(r2, r5, r6)
                int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r4 != 0) goto L81
                goto L1e
            L81:
                z30.p<java.lang.Float, u4.e, l30.j0> r4 = r8.f1049e
                java.lang.Float r2 = kotlin.coroutines.jvm.internal.b.c(r2)
                long r5 = r9.getPosition()
                u4.e r5 = u4.e.d(r5)
                r4.invoke(r2, r5)
                r9.a()
                goto L1e
            */
            throw new UnsupportedOperationException("Method not decompiled: a80.a.C0005a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object a(h0 h0Var, z30.l<? super l0, Boolean> lVar, z30.p<? super Float, ? super u4.e, j0> pVar, Continuation<? super j0> continuation) {
        Object objF0 = h0Var.f0(new C0005a(lVar, pVar, null), continuation);
        return objF0 == q30.b.f() ? objF0 : j0.f45804a;
    }
}
