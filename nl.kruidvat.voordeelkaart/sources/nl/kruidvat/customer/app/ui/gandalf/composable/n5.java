package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PromoBannerComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aE\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001ak\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "component", "", "zeroIndex", "", "creativeSlotPrefix", "Lkotlin/Function1;", "Ll30/j0;", "onClick", "g", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;ILjava/lang/String;Lz30/l;Lz3/q;II)V", "imageUrl", OTUXParamsKeys.OT_UX_TITLE, OTUXParamsKeys.OT_UX_DESCRIPTION, "action", "Lv4/r1;", "titleColor", "subtitleColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Lkotlin/Function0;", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo4/m;JJJLz30/a;Lz3/q;II)V", "", "isVisible", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n5 {

    /* JADX INFO: compiled from: PromoBannerComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.PromoBannerComposableKt$PromoBannerComposable$1$1", f = "PromoBannerComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f53638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ GandalfPromoBannerComponent f53639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GandalfPromoBannerComponent f53640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f53641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f53642f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, GandalfPromoBannerComponent gandalfPromoBannerComponent, GandalfPromoBannerComponent gandalfPromoBannerComponent2, int i11, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53638b = str;
            this.f53639c = gandalfPromoBannerComponent;
            this.f53640d = gandalfPromoBannerComponent2;
            this.f53641e = i11;
            this.f53642f = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f53638b, this.f53639c, this.f53640d, this.f53641e, this.f53642f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53637a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.l(this.f53638b, this.f53639c, this.f53640d, this.f53641e, this.f53642f);
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0294 A[PHI: r4
      0x0294: PHI (r4v35 java.lang.String) = (r4v34 java.lang.String), (r4v59 java.lang.String), (r4v61 java.lang.String), (r4v63 java.lang.String) binds: [B:177:0x026e, B:182:0x027c, B:186:0x0286, B:190:0x0290] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00df A[PHI: r1
      0x00df: PHI (r1v17 java.lang.String) = 
      (r1v9 java.lang.String)
      (r1v11 java.lang.String)
      (r1v13 java.lang.String)
      (r1v14 java.lang.String)
      (r1v18 java.lang.String)
     binds: [B:77:0x00ef, B:85:0x0101, B:93:0x0113, B:98:0x0121, B:68:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(o4.m r31, final com.ovolab.aswgandalf.model.GandalfPromoBannerComponent r32, final int r33, final java.lang.String r34, final z30.l<? super java.lang.String, l30.j0> r35, kotlin.InterfaceC3901q r36, final int r37, final int r38) {
        /*
            Method dump skipped, instruction units count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.n5.g(o4.m, com.ovolab.aswgandalf.model.GandalfPromoBannerComponent, int, java.lang.String, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(String str, GandalfPromoBannerComponent gandalfPromoBannerComponent, GandalfPromoBannerComponent gandalfPromoBannerComponent2, int i11, String str2, z30.l lVar) {
        if (str != null) {
            d80.a.f23479a.j(str, gandalfPromoBannerComponent, gandalfPromoBannerComponent2, i11, str2);
            lVar.invoke(str);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(o4.m mVar, GandalfPromoBannerComponent gandalfPromoBannerComponent, int i11, String str, z30.l lVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        g(mVar, gandalfPromoBannerComponent, i11, str, lVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    private static final boolean j(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void k(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        k(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(final java.lang.String r60, final java.lang.String r61, final java.lang.String r62, final java.lang.String r63, o4.m r64, long r65, long r67, long r69, z30.a<l30.j0> r71, kotlin.InterfaceC3901q r72, final int r73, final int r74) {
        /*
            Method dump skipped, instruction units count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.n5.n(java.lang.String, java.lang.String, java.lang.String, java.lang.String, o4.m, long, long, long, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(String str, String str2, String str3, String str4, o4.m mVar, long j11, long j12, long j13, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(str, str2, str3, str4, mVar, j11, j12, j13, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
