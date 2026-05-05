package f00;

import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import nz.a;
import qz.i0;
import u5.g0;
import z30.l;
import z30.p;
import z30.s;

/* JADX INFO: compiled from: GandalfKVPromoBannerComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a»\u0001\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062,\u0010\u000b\u001a(\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\b2,\u0010\f\u001a(\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u000e0\r2\u0016\u0010\u0011\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\n0\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015²\u0006\u000e\u0010\u0014\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lqz/i0;", "component", "", "index", "", "creativeSlotPrefix", "Lkotlin/Function5;", "Lpz/a;", "Ll30/j0;", "trackPromotionViewed", "trackPromotionSelected", "Lkotlin/Function1;", "", "isFolder", "Lnz/a;", "onClick", "e", "(Lo4/m;Lqz/i0;ILjava/lang/String;Lz30/s;Lz30/s;Lz30/l;Lz30/l;Lz3/q;II)V", "isVisible", "kv_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: compiled from: GandalfKVPromoBannerComponent.kt */
    @f(c = "com.ovolab.aswgandalf.ui.kv.components.promoBanner.GandalfKVPromoBannerComponentKt$GandalfKVPromoBannerComponent$1$1", f = "GandalfKVPromoBannerComponent.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s<String, pz.a, pz.a, Integer, String, j0> f26845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f26846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i0 f26847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f26848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f26849f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(s<? super String, ? super pz.a, ? super pz.a, ? super Integer, ? super String, j0> sVar, String str, i0 i0Var, int i11, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f26845b = sVar;
            this.f26846c = str;
            this.f26847d = i0Var;
            this.f26848e = i11;
            this.f26849f = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26845b, this.f26846c, this.f26847d, this.f26848e, this.f26849f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f26844a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            s<String, pz.a, pz.a, Integer, String, j0> sVar = this.f26845b;
            String str = this.f26846c;
            i0 i0Var = this.f26847d;
            sVar.y(str, i0Var, i0Var, kotlin.coroutines.jvm.internal.b.d(this.f26848e), this.f26849f);
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02d2 A[PHI: r0
      0x02d2: PHI (r0v34 java.lang.String) = (r0v33 java.lang.String), (r0v63 java.lang.String), (r0v65 java.lang.String), (r0v67 java.lang.String) binds: [B:187:0x02ac, B:192:0x02ba, B:196:0x02c4, B:200:0x02ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02f8 A[PHI: r0
      0x02f8: PHI (r0v58 v4.r1) = (r0v38 v4.r1), (r0v40 v4.r1) binds: [B:212:0x02f6, B:217:0x0305] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0314 A[PHI: r0
      0x0314: PHI (r0v57 v4.r1) = (r0v43 v4.r1), (r0v45 v4.r1) binds: [B:221:0x0312, B:226:0x0321] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013a A[PHI: r2
      0x013a: PHI (r2v10 java.lang.String) = (r2v9 java.lang.String), (r2v11 java.lang.String) binds: [B:100:0x0146, B:94:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(o4.m r32, final qz.i0 r33, final int r34, final java.lang.String r35, final z30.s<? super java.lang.String, ? super pz.a, ? super pz.a, ? super java.lang.Integer, ? super java.lang.String, l30.j0> r36, final z30.s<? super java.lang.String, ? super pz.a, ? super pz.a, ? super java.lang.Integer, ? super java.lang.String, l30.j0> r37, final z30.l<? super java.lang.String, java.lang.Boolean> r38, final z30.l<? super nz.a<?>, l30.j0> r39, kotlin.InterfaceC3901q r40, final int r41, final int r42) {
        /*
            Method dump skipped, instruction units count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f00.e.e(o4.m, qz.i0, int, java.lang.String, z30.s, z30.s, z30.l, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(String str, s sVar, i0 i0Var, int i11, String str2, l lVar) {
        if (str != null) {
            sVar.y(str, i0Var, i0Var, Integer.valueOf(i11), str2);
            lVar.invoke(new a.C0864a(i0Var, i11, str));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(o4.m mVar, i0 i0Var, int i11, String str, s sVar, s sVar2, l lVar, l lVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        e(mVar, i0Var, i11, str, sVar, sVar2, lVar, lVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    private static final boolean h(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void i(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        i(interfaceC3848i2, z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }
}
