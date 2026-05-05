package kotlin;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.OrderWarning;
import da0.QuantityUpdate;
import da0.i;
import f70.b2;
import f70.o0;
import f70.y0;
import ie0.ProductMedicalInfo;
import kotlin.C3423nc;
import kotlin.C3503t2;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l00.a;
import l30.j0;
import l30.v;
import l6.x;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import u5.CustomAccessibilityAction;
import u5.ProgressBarRangeInfo;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import x5.TextStyle;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: tb0.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVCartButtons.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aí\u0002\u0010.\u001a\u00020$2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\u00072\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020$0\"2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020$0\"2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020$0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020$0*2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020$0\"H\u0007¢\u0006\u0004\b.\u0010/\u001a9\u00103\u001a\u00020$2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u000f2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020$0*H\u0007¢\u0006\u0004\b3\u00104\u001aA\u00107\u001a\u00020$2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u00010\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020$0*H\u0007¢\u0006\u0004\b7\u00108\u001aA\u00109\u001a\u00020$2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u00010\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020$0*H\u0007¢\u0006\u0004\b9\u00108\u001aA\u0010:\u001a\u00020$2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u00010\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020$0*H\u0007¢\u0006\u0004\b:\u00108¨\u0006B²\u0006\u000e\u0010;\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010<\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010>\u001a\u0004\u0018\u00010=8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "initialQuantity", "maxQuantity", "minQuantity", "stockQuantity", "", "isOutOfStock", "isOfflineNotesEnabled", "Lie0/d0;", "medicalInfo", "", "accessibilityProductName", "isScrolling", "Ll6/i;", OTUXParamsKeys.OT_UX_HEIGHT, "padding", "spacer", "showBorder", "useAddToCartButton", "expandQuantityText", "", "overlayDurationMillis", "shouldReturnCompact", "showSelectorDefault", "showMinQuantityLabel", "isMultiBuyEnabled", "Ltb0/y;", "cartProductType", "priceLoyaltyPoints", "userLoyaltyPoints", "isLoyaltyUser", "isFullWidth", "Lkotlin/Function1;", "Lda0/p;", "Ll30/j0;", "onUpdateQuantity", "Lda0/k;", "onQuantityWarning", "Lda0/i;", "onLoyaltyWarning", "Lkotlin/Function0;", "onMultiBuy", "onAddNote", "onClickUrl", "F", "(Lo4/m;ILjava/lang/Integer;ILjava/lang/Integer;ZZLie0/d0;Ljava/lang/String;ZFFFZZZJZZZZLtb0/y;IIZZLz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz3/q;IIIIII)V", "quantity", "size", "onClick", "z0", "(Lo4/m;IFLz30/a;Lz3/q;II)V", "isEnabled", "accessibilityDescription", "n0", "(Lo4/m;ZFLjava/lang/String;Lz30/a;Lz3/q;II)V", "v0", "r0", "actualQuantity", "showCartControls", "Lf70/b2;", "job", "showMinQuantityRemoveWarning", "showMedicalWarning", "isTalkBackEnabled", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3210z3 {

    /* JADX INFO: renamed from: tb0.z3$a */
    /* JADX INFO: compiled from: KVCartButtons.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVCartButtonsKt$KVCartButtons$3$1", f = "KVCartButtons.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f73364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f73365c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f73364b = z11;
            this.f73365c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f73364b, this.f73365c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73363a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f73364b) {
                C3210z3.j0(this.f73365c, false);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: tb0.z3$b */
    /* JADX INFO: compiled from: KVCartButtons.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVCartButtonsKt$KVCartButtons$openControlsOverlay$1", f = "KVCartButtons.kt", l = {171}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f73367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f73368c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j11, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f73367b = j11;
            this.f73368c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f73367b, this.f73368c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f73366a;
            if (i11 == 0) {
                v.b(obj);
                C3210z3.j0(this.f73368c, true);
                long j11 = this.f73367b;
                this.f73366a = 1;
                if (y0.b(j11, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            C3210z3.j0(this.f73368c, false);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: tb0.z3$c */
    /* JADX INFO: compiled from: KVCartButtons.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVCartButtonsKt$KVCartButtons$scheduleUpdate$1", f = "KVCartButtons.kt", l = {181, 184}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f73370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f73371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<QuantityUpdate, j0> f73372d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f73373e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f73374f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ InterfaceC3834g2 f73375g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(boolean z11, long j11, l<? super QuantityUpdate, j0> lVar, int i11, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3834g2 interfaceC3834g2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f73370b = z11;
            this.f73371c = j11;
            this.f73372d = lVar;
            this.f73373e = i11;
            this.f73374f = interfaceC3848i2;
            this.f73375g = interfaceC3834g2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f73370b, this.f73371c, this.f73372d, this.f73373e, this.f73374f, this.f73375g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
        
            if (f70.y0.b(r1, r4) == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        
            if (f70.y0.b(500, r4) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f73369a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r5)
                goto L47
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                l30.v.b(r5)
                goto L35
            L1e:
                l30.v.b(r5)
                z3.i2<java.lang.Boolean> r5 = r4.f73374f
                kotlin.C3210z3.F0(r5, r3)
                boolean r5 = r4.f73370b
                if (r5 == 0) goto L3c
                long r1 = r4.f73371c
                r4.f73369a = r3
                java.lang.Object r5 = f70.y0.b(r1, r4)
                if (r5 != r0) goto L35
                goto L46
            L35:
                z3.i2<java.lang.Boolean> r5 = r4.f73374f
                r0 = 0
                kotlin.C3210z3.F0(r5, r0)
                goto L47
            L3c:
                r4.f73369a = r2
                r1 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r5 = f70.y0.b(r1, r4)
                if (r5 != r0) goto L47
            L46:
                return r0
            L47:
                z30.l<da0.p, l30.j0> r5 = r4.f73372d
                da0.p r0 = new da0.p
                int r1 = r4.f73373e
                z3.g2 r2 = r4.f73375g
                int r2 = kotlin.C3210z3.E0(r2)
                r0.<init>(r1, r2)
                r5.invoke(r0)
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3210z3.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: tb0.z3$d */
    /* JADX INFO: compiled from: KVCartButtons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73376a;

        static {
            int[] iArr = new int[EnumC3197y.values().length];
            try {
                iArr[EnumC3197y.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3197y.MULTI_BUY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3197y.LOYALTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f73376a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A0() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B0(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C0(String str, i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        g0.v0(clearAndSetSemantics, str);
        g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D0(o4.m mVar, int i11, float f11, z30.a aVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        z0(mVar, i11, f11, aVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:487:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void F(o4.m r61, final int r62, final java.lang.Integer r63, final int r64, final java.lang.Integer r65, final boolean r66, final boolean r67, final ie0.ProductMedicalInfo r68, final java.lang.String r69, final boolean r70, final float r71, final float r72, float r73, final boolean r74, final boolean r75, final boolean r76, long r77, boolean r79, boolean r80, boolean r81, boolean r82, final kotlin.EnumC3197y r83, int r84, int r85, boolean r86, boolean r87, final z30.l<? super da0.QuantityUpdate, l30.j0> r88, final z30.l<? super da0.OrderWarning, l30.j0> r89, z30.l<? super da0.i, l30.j0> r90, z30.a<l30.j0> r91, final z30.a<l30.j0> r92, final z30.l<? super java.lang.String, l30.j0> r93, kotlin.InterfaceC3901q r94, final int r95, final int r96, final int r97, final int r98, final int r99, final int r100) {
        /*
            Method dump skipped, instruction units count: 2432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3210z3.F(o4.m, int, java.lang.Integer, int, java.lang.Integer, boolean, boolean, ie0.d0, java.lang.String, boolean, float, float, float, boolean, boolean, boolean, long, boolean, boolean, boolean, boolean, tb0.y, int, int, boolean, boolean, z30.l, z30.l, z30.l, z30.a, z30.a, z30.l, z3.q, int, int, int, int, int, int):void");
    }

    private static final boolean G(c5.a aVar, int i11, InterfaceC3834g2 interfaceC3834g2, InterfaceC3848i2<Boolean> interfaceC3848i2, o0 o0Var, InterfaceC3848i2<b2> interfaceC3848i22, boolean z11, long j11, l<? super QuantityUpdate, j0> lVar, int i12, InterfaceC3848i2<Boolean> interfaceC3848i23) {
        aVar.a(c5.b.INSTANCE.f());
        if (g0(interfaceC3834g2) <= 0) {
            return false;
        }
        if (i11 > 1 && g0(interfaceC3834g2) == i11) {
            M(interfaceC3848i2, true);
            return false;
        }
        h0(interfaceC3834g2, g0(interfaceC3834g2) - 1);
        m0(o0Var, interfaceC3848i22, z11, j11, lVar, i12, interfaceC3848i23, interfaceC3834g2);
        return true;
    }

    private static final boolean H(c5.a aVar, Integer num, Integer num2, l<? super OrderWarning, j0> lVar, EnumC3197y enumC3197y, int i11, int i12, int i13, InterfaceC3834g2 interfaceC3834g2, o0 o0Var, InterfaceC3848i2<b2> interfaceC3848i2, boolean z11, long j11, l<? super QuantityUpdate, j0> lVar2, int i14, InterfaceC3848i2<Boolean> interfaceC3848i22) {
        aVar.a(c5.b.INSTANCE.f());
        if ((num != null && g0(interfaceC3834g2) >= num.intValue()) || (num2 != null && g0(interfaceC3834g2) >= num2.intValue())) {
            if (num != null && g0(interfaceC3834g2) >= num.intValue()) {
                lVar.invoke(new OrderWarning(num.intValue(), OrderWarning.a.MAXIMALE));
            } else if (num2 != null && g0(interfaceC3834g2) >= num2.intValue()) {
                lVar.invoke(new OrderWarning(num2.intValue(), OrderWarning.a.STOCK_LIMIT));
            }
            return false;
        }
        int i15 = d.f73376a[enumC3197y.ordinal()];
        if (i15 == 1 || i15 == 2) {
            h0(interfaceC3834g2, g0(interfaceC3834g2) == 0 ? i11 : g0(interfaceC3834g2) + 1);
            m0(o0Var, interfaceC3848i2, z11, j11, lVar2, i14, interfaceC3848i22, interfaceC3834g2);
            int iG0 = g0(interfaceC3834g2);
            if (num2 != null && iG0 == num2.intValue()) {
                lVar.invoke(new OrderWarning(num2.intValue(), OrderWarning.a.STOCK_LIMIT));
            } else if (num != null && iG0 == num.intValue()) {
                lVar.invoke(new OrderWarning(num.intValue(), OrderWarning.a.MAXIMALE));
            } else if (iG0 == i11 && i11 > 1) {
                lVar.invoke(new OrderWarning(i11, OrderWarning.a.MINIMALE));
            }
        } else {
            if (i15 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int iG02 = g0(interfaceC3834g2) + 1;
            if (iG02 * i12 >= i13) {
                lVar.invoke(new OrderWarning(-1, OrderWarning.a.POINTS_LIMIT));
                return false;
            }
            h0(interfaceC3834g2, iG02);
            m0(o0Var, interfaceC3848i2, z11, j11, lVar2, i14, interfaceC3848i22, interfaceC3834g2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(i it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J() {
        return j0.f45804a;
    }

    private static final void K(InterfaceC3848i2<b2> interfaceC3848i2, b2 b2Var) {
        interfaceC3848i2.setValue(b2Var);
    }

    private static final boolean L(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void M(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean N(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void O(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean P(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q(boolean z11, boolean z12, String str, boolean z13, boolean z14, float f11, float f12, z30.a aVar, boolean z15, final String str2, final InterfaceC3834g2 interfaceC3834g2, final int i11, final int i12, final c5.a aVar2, final Integer num, final Integer num2, final l lVar, final EnumC3197y enumC3197y, final o0 o0Var, final boolean z16, long j11, final l lVar2, final int i13, final int i14, final int i15, final String str3, final String str4, final InterfaceC3848i2 interfaceC3848i2, final ProductMedicalInfo productMedicalInfo, final boolean z17, final z30.a aVar3, final boolean z18, final l lVar3, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, final InterfaceC3848i2 interfaceC3848i25, boolean z19, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i16) {
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901q3;
        int i17;
        String str5;
        o4.m mVar;
        o4.m mVarC;
        m.Companion companion;
        String strC;
        TextStyle textStyle;
        final c5.a aVar4 = aVar2;
        final long j12 = j11;
        InterfaceC3901q interfaceC3901q4 = interfaceC3901q;
        s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-81956679, i16, -1, "nl.kruidvat.customer.app.ui.common.KVCartButtons.<anonymous>.<anonymous> (KVCartButtons.kt:294)");
        }
        if (z11 && z12) {
            interfaceC3901q4.Y(-2029835535);
            if (str == null) {
                interfaceC3901q4.Y(-2029830700);
                interfaceC3901q4.R();
                strC = null;
            } else {
                interfaceC3901q4.Y(-2029830699);
                strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_buttons_add_note, new Object[]{str}, interfaceC3901q4, 6);
                interfaceC3901q4.R();
            }
            if (z13) {
                interfaceC3901q4.Y(-2029583691);
                String strB = s5.f.b(z14 ? nl.kruidvat.voordeelkaart.R.string.product_add_note_action : nl.kruidvat.voordeelkaart.R.string.product_add_note_action_short, interfaceC3901q4, 0);
                if (z14) {
                    textStyle = new TextStyle(ce0.a.s(), x.g(21), FontWeight.INSTANCE.b(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null);
                } else {
                    textStyle = new TextStyle(ce0.a.v0(), x.g(16), FontWeight.INSTANCE.b(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
                }
                C3007e2.h(strB, textStyle, e3.n(x3.h(o4.m.INSTANCE, 0.0f, 1, null), f11), ce0.a.Y(), 0L, z14 ? ce0.a.i() : ce0.a.v0(), l6.i.j(z14 ? 1 : 2), null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_notes, r1.j(z14 ? ce0.a.B() : r1.INSTANCE.h()), null, null, 12, null), null, null, false, f12, 0.0f, 0.0f, null, 0, null, false, false, strC, null, aVar, interfaceC3901q4, 3072, 0, 0, 6282640);
                interfaceC3901q4.R();
            } else {
                interfaceC3901q4.Y(-2027501545);
                r0(e3.n(o4.m.INSTANCE, f11), true, f12, strC, aVar, interfaceC3901q4, 48, 0);
                interfaceC3901q4.R();
            }
            interfaceC3901q4.R();
        } else if (g0(interfaceC3834g2) > 0) {
            interfaceC3901q4.Y(-2027000058);
            int iG0 = g0(interfaceC3834g2);
            o4.m mVarN = z15 ? e3.n(x3.h(o4.m.INSTANCE, 0.0f, 1, null), f11) : e3.n(o4.m.INSTANCE, f11);
            if (P(interfaceC3848i2)) {
                interfaceC3901q4.Y(-2026372556);
                m.Companion companion2 = o4.m.INSTANCE;
                o4.m mVar2 = mVarN;
                boolean zD = interfaceC3901q4.d(enumC3197y.ordinal()) | interfaceC3901q4.X(str2) | interfaceC3901q4.X(interfaceC3834g2) | interfaceC3901q4.d(i11) | interfaceC3901q4.d(i12) | interfaceC3901q4.G(aVar4) | interfaceC3901q4.X(num) | interfaceC3901q4.X(num2) | interfaceC3901q4.X(lVar) | interfaceC3901q4.G(o0Var) | interfaceC3901q4.b(z16) | interfaceC3901q4.e(j12) | interfaceC3901q4.X(lVar2) | interfaceC3901q4.d(i13) | interfaceC3901q4.d(i14) | interfaceC3901q4.d(i15) | interfaceC3901q4.X(str3) | interfaceC3901q4.X(str4);
                Object objE = interfaceC3901q4.E();
                if (zD || objE == InterfaceC3901q.INSTANCE.a()) {
                    mVar = mVar2;
                    companion = companion2;
                    objE = new l() { // from class: tb0.y3
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3210z3.R(str2, i11, i12, str3, str4, interfaceC3834g2, aVar2, num, num2, lVar, enumC3197y, i14, i15, o0Var, interfaceC3848i22, z16, j12, lVar2, i13, interfaceC3848i23, interfaceC3848i24, (i0) obj);
                        }
                    };
                    interfaceC3901q4 = interfaceC3901q;
                    aVar4 = aVar2;
                    j12 = j12;
                    interfaceC3901q4.w(objE);
                } else {
                    mVar = mVar2;
                    aVar4 = aVar2;
                    companion = companion2;
                }
                mVarC = w.c(companion, true, (l) objE);
                interfaceC3901q4.R();
            } else {
                mVar = mVarN;
                interfaceC3901q4.Y(-1450786751);
                interfaceC3901q4.R();
                mVarC = o4.m.INSTANCE;
            }
            o4.m mVarX = mVar.x(mVarC);
            boolean zG = interfaceC3901q4.G(aVar4) | interfaceC3901q4.X(interfaceC3848i2) | interfaceC3901q4.G(o0Var) | interfaceC3901q4.e(j12);
            Object objE2 = interfaceC3901q4.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                final long j13 = j12;
                z30.a aVar5 = new z30.a() { // from class: tb0.v2
                    @Override // z30.a
                    public final Object invoke() {
                        return C3210z3.V(aVar4, o0Var, interfaceC3848i2, interfaceC3848i22, j13, interfaceC3848i23);
                    }
                };
                interfaceC3901q4.w(aVar5);
                objE2 = aVar5;
            }
            InterfaceC3901q interfaceC3901q5 = interfaceC3901q4;
            z0(mVarX, iG0, f12, (z30.a) objE2, interfaceC3901q5, 0, 0);
            interfaceC3901q5.R();
        } else {
            if (z11) {
                interfaceC3901q2 = interfaceC3901q4;
                interfaceC3901q2.Y(-2040690743);
            } else {
                interfaceC3901q4.Y(-2024430344);
                boolean zD2 = interfaceC3901q4.d(enumC3197y.ordinal()) | interfaceC3901q4.X(interfaceC3834g2) | interfaceC3901q4.d(i12) | interfaceC3901q4.X(lVar) | interfaceC3901q4.G(productMedicalInfo) | interfaceC3901q4.d(i11) | interfaceC3901q4.G(o0Var) | interfaceC3901q4.b(z16) | interfaceC3901q4.e(j12) | interfaceC3901q4.X(lVar2) | interfaceC3901q4.d(i13) | interfaceC3901q4.G(aVar4) | interfaceC3901q4.b(z17) | interfaceC3901q4.X(aVar3) | interfaceC3901q4.b(z18) | interfaceC3901q4.d(i14) | interfaceC3901q4.d(i15) | interfaceC3901q4.X(lVar3);
                Object objE3 = interfaceC3901q.E();
                if (zD2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    interfaceC3901q3 = interfaceC3901q;
                    objE3 = new z30.a() { // from class: tb0.w2
                        @Override // z30.a
                        public final Object invoke() {
                            return C3210z3.W(aVar2, enumC3197y, z17, aVar3, z18, i11, i14, i15, lVar3, i12, lVar, productMedicalInfo, interfaceC3834g2, interfaceC3848i25, o0Var, interfaceC3848i22, z16, j12, lVar2, i13, interfaceC3848i23);
                        }
                    };
                    interfaceC3901q3.w(objE3);
                } else {
                    interfaceC3901q3 = interfaceC3901q;
                }
                z30.a aVar6 = (z30.a) objE3;
                if (str == null) {
                    interfaceC3901q3.Y(-2021650575);
                    interfaceC3901q3.R();
                    i17 = 6;
                    str5 = null;
                } else {
                    interfaceC3901q3.Y(-2021650574);
                    i17 = 6;
                    String strC2 = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_buttons_add_to_cart, new Object[]{str}, interfaceC3901q3, 6);
                    interfaceC3901q3.R();
                    str5 = strC2;
                }
                if (z13) {
                    interfaceC3901q3.Y(-2021423592);
                    m.Companion companion3 = o4.m.INSTANCE;
                    InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.k(), interfaceC3901q3, 0);
                    int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q3, 0));
                    InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q3.t();
                    o4.m mVarE = k.e(interfaceC3901q3, companion3);
                    g.Companion companion4 = g.INSTANCE;
                    z30.a<g> aVarB = companion4.b();
                    if (interfaceC3901q3.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q3.J();
                    if (interfaceC3901q3.getInserting()) {
                        interfaceC3901q3.M(aVarB);
                    } else {
                        interfaceC3901q3.u();
                    }
                    InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q3);
                    C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
                    C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
                    C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
                    C3970z5.g(interfaceC3901qC, companion4.a());
                    C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
                    t2.j0 j0Var = t2.j0.f70646a;
                    InterfaceC3901q interfaceC3901q6 = interfaceC3901q3;
                    C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_add_to_cart, interfaceC3901q3, i17), new TextStyle(ce0.a.r(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), e3.n(x3.h(companion3, 0.0f, 1, null), f11), 0L, 0L, 0L, 0.0f, null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_add_small, null, null, null, 14, null), null, null, false, f12, 0.0f, 0.0f, null, 0, null, false, false, str5, null, aVar6, interfaceC3901q6, 0, 0, 0, 6282744);
                    interfaceC3901q2 = interfaceC3901q6;
                    if (!z19 || i11 <= 1) {
                        interfaceC3901q2.Y(878365562);
                    } else {
                        interfaceC3901q2.Y(898733523);
                        C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.product_cart_buttons_min_quantity, new Object[]{Integer.valueOf(i11)}, interfaceC3901q2, 6), e3.n(x3.h(companion3, 0.0f, 1, null), f11), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 0, 0, 131068);
                    }
                    interfaceC3901q2.R();
                    interfaceC3901q2.y();
                    interfaceC3901q2.R();
                } else {
                    interfaceC3901q2 = interfaceC3901q3;
                    interfaceC3901q2.Y(-2019304649);
                    v0(e3.n(o4.m.INSTANCE, f11), true, f12, str5, aVar6, interfaceC3901q2, 48, 0);
                    interfaceC3901q2.R();
                }
            }
            interfaceC3901q2.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(String str, final int i11, int i12, String str2, String str3, final InterfaceC3834g2 interfaceC3834g2, final c5.a aVar, final Integer num, final Integer num2, final l lVar, final EnumC3197y enumC3197y, final int i13, final int i14, final o0 o0Var, final InterfaceC3848i2 interfaceC3848i2, final boolean z11, final long j11, final l lVar2, final int i15, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        g0.E0(semantics, true);
        g0.p0(semantics, u5.l.INSTANCE.i());
        g0.o0(semantics, new ProgressBarRangeInfo(g0(interfaceC3834g2), f40.k.c(i11, i12), Math.max(0, (i12 - i11) - 1)));
        g0.n0(semantics, null, new l() { // from class: tb0.o3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C3210z3.S(interfaceC3834g2, aVar, num, num2, lVar, enumC3197y, i11, i13, i14, o0Var, interfaceC3848i2, z11, j11, lVar2, i15, interfaceC3848i22, interfaceC3848i23, ((Float) obj).floatValue()));
            }
        }, 1, null);
        g0.d0(semantics, u.q(new CustomAccessibilityAction(str2, new z30.a() { // from class: tb0.p3
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C3210z3.T(aVar, num, num2, lVar, enumC3197y, i11, i13, i14, interfaceC3834g2, o0Var, interfaceC3848i2, z11, j11, lVar2, i15, interfaceC3848i22));
            }
        }), new CustomAccessibilityAction(str3, new z30.a() { // from class: tb0.r3
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C3210z3.U(aVar, i11, interfaceC3834g2, interfaceC3848i23, o0Var, interfaceC3848i2, z11, j11, lVar2, i15, interfaceC3848i22));
            }
        })));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S(InterfaceC3834g2 interfaceC3834g2, c5.a aVar, Integer num, Integer num2, l lVar, EnumC3197y enumC3197y, int i11, int i12, int i13, o0 o0Var, InterfaceC3848i2 interfaceC3848i2, boolean z11, long j11, l lVar2, int i14, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23, float f11) {
        int i15 = (int) f11;
        if (i15 > g0(interfaceC3834g2)) {
            return H(aVar, num, num2, lVar, enumC3197y, i11, i12, i13, interfaceC3834g2, o0Var, interfaceC3848i2, z11, j11, lVar2, i14, interfaceC3848i22);
        }
        if (i15 < g0(interfaceC3834g2)) {
            return G(aVar, i11, interfaceC3834g2, interfaceC3848i23, o0Var, interfaceC3848i2, z11, j11, lVar2, i14, interfaceC3848i22);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T(c5.a aVar, Integer num, Integer num2, l lVar, EnumC3197y enumC3197y, int i11, int i12, int i13, InterfaceC3834g2 interfaceC3834g2, o0 o0Var, InterfaceC3848i2 interfaceC3848i2, boolean z11, long j11, l lVar2, int i14, InterfaceC3848i2 interfaceC3848i22) {
        return H(aVar, num, num2, lVar, enumC3197y, i11, i12, i13, interfaceC3834g2, o0Var, interfaceC3848i2, z11, j11, lVar2, i14, interfaceC3848i22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U(c5.a aVar, int i11, InterfaceC3834g2 interfaceC3834g2, InterfaceC3848i2 interfaceC3848i2, o0 o0Var, InterfaceC3848i2 interfaceC3848i22, boolean z11, long j11, l lVar, int i12, InterfaceC3848i2 interfaceC3848i23) {
        return G(aVar, i11, interfaceC3834g2, interfaceC3848i2, o0Var, interfaceC3848i22, z11, j11, lVar, i12, interfaceC3848i23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(c5.a aVar, o0 o0Var, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, long j11, InterfaceC3848i2 interfaceC3848i23) {
        aVar.a(c5.b.INSTANCE.f());
        l0(o0Var, interfaceC3848i2, interfaceC3848i22, j11, interfaceC3848i23);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(c5.a aVar, EnumC3197y enumC3197y, boolean z11, z30.a aVar2, boolean z12, final int i11, int i12, int i13, l lVar, final int i14, final l lVar2, final ProductMedicalInfo productMedicalInfo, final InterfaceC3834g2 interfaceC3834g2, final InterfaceC3848i2 interfaceC3848i2, final o0 o0Var, final InterfaceC3848i2 interfaceC3848i22, final boolean z13, final long j11, final l lVar3, final int i15, final InterfaceC3848i2 interfaceC3848i23) {
        z30.a aVar3 = new z30.a() { // from class: tb0.h3
            @Override // z30.a
            public final Object invoke() {
                return C3210z3.X(i14, lVar2, productMedicalInfo, i11, interfaceC3834g2, interfaceC3848i2, o0Var, interfaceC3848i22, z13, j11, lVar3, i15, interfaceC3848i23);
            }
        };
        aVar.a(c5.b.INSTANCE.f());
        int i16 = d.f73376a[enumC3197y.ordinal()];
        if (i16 == 1) {
            aVar3.invoke();
        } else if (i16 != 2) {
            if (i16 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (z12) {
                int i17 = i11 * i12;
                if (i17 < i13) {
                    h0(interfaceC3834g2, i11);
                    m0(o0Var, interfaceC3848i22, z13, j11, lVar3, i15, interfaceC3848i23, interfaceC3834g2);
                } else {
                    lVar.invoke(new i.InsufficientPoints(i17, i13));
                }
            } else {
                lVar.invoke(i.b.f23712a);
            }
        } else if (z11) {
            aVar2.invoke();
        } else {
            aVar3.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(int i11, l lVar, ProductMedicalInfo productMedicalInfo, int i12, InterfaceC3834g2 interfaceC3834g2, InterfaceC3848i2 interfaceC3848i2, o0 o0Var, InterfaceC3848i2 interfaceC3848i22, boolean z11, long j11, l lVar2, int i13, InterfaceC3848i2 interfaceC3848i23) {
        if (g0(interfaceC3834g2) >= i11) {
            lVar.invoke(new OrderWarning(g0(interfaceC3834g2), OrderWarning.a.CANNOT_ADD));
        } else if (productMedicalInfo != null) {
            O(interfaceC3848i2, true);
        } else {
            h0(interfaceC3834g2, i12);
            m0(o0Var, interfaceC3848i22, z11, j11, lVar2, i13, interfaceC3848i23, interfaceC3834g2);
            if (i12 > 1) {
                lVar.invoke(new OrderWarning(i12, OrderWarning.a.MINIMALE));
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(float f11, float f12, boolean z11, float f13, String str, final c5.a aVar, final InterfaceC3834g2 interfaceC3834g2, final int i11, final o0 o0Var, final boolean z12, final long j11, final l lVar, final int i12, boolean z13, final Integer num, final Integer num2, final l lVar2, final EnumC3197y enumC3197y, final int i13, final int i14, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i15) {
        int i16;
        String str2;
        u3 u3Var;
        InterfaceC3901q interfaceC3901q2;
        int i17;
        c5.a aVar2;
        InterfaceC3834g2 interfaceC3834g22;
        int i18;
        o4.m mVarE;
        InterfaceC3901q interfaceC3901q3;
        s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-1147763358, i15, -1, "nl.kruidvat.customer.app.ui.common.KVCartButtons.<anonymous>.<anonymous> (KVCartButtons.kt:520)");
        }
        j.f fVarR = j.f70622a.r(f11);
        e.c cVarI = e.INSTANCE.i();
        interfaceC3901q.Y(806016888);
        m.Companion companion = o4.m.INSTANCE;
        o4.m mVarD = n2.j.d(companion, ce0.a.e0(), null, 2, null);
        if (z11) {
            interfaceC3901q.Y(-1759851228);
            mVarD = n2.p.i(mVarD, k00.a.g(1, interfaceC3901q, 6), ce0.a.x(), null, 4, null);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(497426330);
            interfaceC3901q.R();
        }
        o4.m mVar = mVarD;
        interfaceC3901q.R();
        o4.m mVarN = e3.n(mVar, f12);
        InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901q, 48);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE2 = k.e(interfaceC3901q, mVarN);
        g.Companion companion2 = g.INSTANCE;
        z30.a<g> aVarB = companion2.b();
        if (interfaceC3901q.l() == null) {
            C3873m.d();
        }
        interfaceC3901q.J();
        if (interfaceC3901q.getInserting()) {
            interfaceC3901q.M(aVarB);
        } else {
            interfaceC3901q.u();
        }
        InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
        C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
        C3970z5.g(interfaceC3901qC, companion2.a());
        C3970z5.i(interfaceC3901qC, mVarE2, companion2.e());
        u3 u3Var2 = u3.f70811a;
        boolean z14 = g0(interfaceC3834g2) > 0;
        String strC = null;
        if (str == null) {
            interfaceC3901q.Y(-1499439543);
            interfaceC3901q.R();
            str2 = null;
            i16 = 6;
        } else {
            interfaceC3901q.Y(-1499439542);
            i16 = 6;
            String strC2 = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_buttons_minus, new Object[]{String.valueOf(g0(interfaceC3834g2)), str}, interfaceC3901q, 6);
            interfaceC3901q.R();
            str2 = strC2;
        }
        boolean zG = interfaceC3901q.G(aVar) | interfaceC3901q.X(interfaceC3834g2) | interfaceC3901q.d(i11) | interfaceC3901q.G(o0Var) | interfaceC3901q.b(z12) | interfaceC3901q.e(j11) | interfaceC3901q.X(lVar) | interfaceC3901q.d(i12);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            u3Var = u3Var2;
            interfaceC3901q2 = interfaceC3901q;
            i17 = i16;
            z30.a aVar3 = new z30.a() { // from class: tb0.x2
                @Override // z30.a
                public final Object invoke() {
                    return C3210z3.Z(aVar, i11, interfaceC3834g2, interfaceC3848i2, o0Var, interfaceC3848i22, z12, j11, lVar, i12, interfaceC3848i23);
                }
            };
            aVar2 = aVar;
            interfaceC3834g22 = interfaceC3834g2;
            interfaceC3901q2.w(aVar3);
            objE = aVar3;
        } else {
            aVar2 = aVar;
            i17 = i16;
            interfaceC3834g22 = interfaceC3834g2;
            u3Var = u3Var2;
            interfaceC3901q2 = interfaceC3901q;
        }
        n0(null, z14, f13, str2, (z30.a) objE, interfaceC3901q2, 0, 1);
        int iG0 = g0(interfaceC3834g22);
        if (z13) {
            i18 = i11;
            mVarE = t3.e(u3Var, companion, 1.0f, false, 2, null);
        } else {
            i18 = i11;
            mVarE = companion;
        }
        z0(mVarE, iG0, f13, null, interfaceC3901q, 0, 8);
        boolean z15 = (num == null || g0(interfaceC3834g22) < num.intValue()) && (num2 == null || g0(interfaceC3834g22) < num2.intValue());
        if (str == null) {
            interfaceC3901q.Y(-1498501142);
        } else {
            interfaceC3901q.Y(-1498501141);
            strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_buttons_plus, new Object[]{String.valueOf(g0(interfaceC3834g22)), str}, interfaceC3901q, i17);
        }
        interfaceC3901q.R();
        boolean zG2 = interfaceC3901q.G(aVar2) | interfaceC3901q.X(num) | interfaceC3901q.X(interfaceC3834g22) | interfaceC3901q.X(num2) | interfaceC3901q.X(lVar2) | interfaceC3901q.d(enumC3197y.ordinal()) | interfaceC3901q.d(i18) | interfaceC3901q.G(o0Var) | interfaceC3901q.b(z12) | interfaceC3901q.e(j11) | interfaceC3901q.X(lVar) | interfaceC3901q.d(i12) | interfaceC3901q.d(i13) | interfaceC3901q.d(i14);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            final c5.a aVar4 = aVar2;
            final InterfaceC3834g2 interfaceC3834g23 = interfaceC3834g22;
            final int i19 = i18;
            objE2 = new z30.a() { // from class: tb0.y2
                @Override // z30.a
                public final Object invoke() {
                    return C3210z3.a0(aVar4, num, num2, lVar2, enumC3197y, i19, i13, i14, interfaceC3834g23, o0Var, interfaceC3848i22, z12, j11, lVar, i12, interfaceC3848i23);
                }
            };
            interfaceC3901q3 = interfaceC3901q;
            interfaceC3901q3.w(objE2);
        } else {
            interfaceC3901q3 = interfaceC3901q;
        }
        v0(null, z15, f13, strC, (z30.a) objE2, interfaceC3901q3, 0, 1);
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(c5.a aVar, int i11, InterfaceC3834g2 interfaceC3834g2, InterfaceC3848i2 interfaceC3848i2, o0 o0Var, InterfaceC3848i2 interfaceC3848i22, boolean z11, long j11, l lVar, int i12, InterfaceC3848i2 interfaceC3848i23) {
        G(aVar, i11, interfaceC3834g2, interfaceC3848i2, o0Var, interfaceC3848i22, z11, j11, lVar, i12, interfaceC3848i23);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(c5.a aVar, Integer num, Integer num2, l lVar, EnumC3197y enumC3197y, int i11, int i12, int i13, InterfaceC3834g2 interfaceC3834g2, o0 o0Var, InterfaceC3848i2 interfaceC3848i2, boolean z11, long j11, l lVar2, int i14, InterfaceC3848i2 interfaceC3848i22) {
        H(aVar, num, num2, lVar, enumC3197y, i11, i12, i13, interfaceC3834g2, o0Var, interfaceC3848i2, z11, j11, lVar2, i14, interfaceC3848i22);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(InterfaceC3848i2 interfaceC3848i2) {
        M(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(InterfaceC3834g2 interfaceC3834g2, o0 o0Var, InterfaceC3848i2 interfaceC3848i2, boolean z11, long j11, l lVar, int i11, InterfaceC3848i2 interfaceC3848i22) {
        h0(interfaceC3834g2, 0);
        m0(o0Var, interfaceC3848i2, z11, j11, lVar, i11, interfaceC3848i22, interfaceC3834g2);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(int i11, l lVar, int i12, InterfaceC3834g2 interfaceC3834g2) {
        h0(interfaceC3834g2, i11);
        lVar.invoke(new QuantityUpdate(i12, g0(interfaceC3834g2)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(InterfaceC3848i2 interfaceC3848i2) {
        O(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(o4.m mVar, int i11, Integer num, int i12, Integer num2, boolean z11, boolean z12, ProductMedicalInfo productMedicalInfo, String str, boolean z13, float f11, float f12, float f13, boolean z14, boolean z15, boolean z16, long j11, boolean z17, boolean z18, boolean z19, boolean z21, EnumC3197y enumC3197y, int i13, int i14, boolean z22, boolean z23, l lVar, l lVar2, l lVar3, z30.a aVar, z30.a aVar2, l lVar4, int i15, int i16, int i17, int i18, int i19, int i21, InterfaceC3901q interfaceC3901q, int i22) {
        F(mVar, i11, num, i12, num2, z11, z12, productMedicalInfo, str, z13, f11, f12, f13, z14, z15, z16, j11, z17, z18, z19, z21, enumC3197y, i13, i14, z22, z23, lVar, lVar2, lVar3, aVar, aVar2, lVar4, interfaceC3901q, C3905q3.a(i15 | 1), C3905q3.a(i16), C3905q3.a(i17), C3905q3.a(i18), i19, i21);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g0(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    private static final void h0(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    private static final boolean i0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final b2 k0(InterfaceC3848i2<b2> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void l0(o0 o0Var, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<b2> interfaceC3848i22, long j11, InterfaceC3848i2<Boolean> interfaceC3848i23) {
        if (P(interfaceC3848i2)) {
            return;
        }
        b2 b2VarK0 = k0(interfaceC3848i22);
        if (b2VarK0 != null) {
            b2.a.a(b2VarK0, null, 1, null);
        }
        K(interfaceC3848i22, f70.k.d(o0Var, null, null, new b(j11, interfaceC3848i23, null), 3, null));
    }

    private static final void m0(o0 o0Var, InterfaceC3848i2<b2> interfaceC3848i2, boolean z11, long j11, l<? super QuantityUpdate, j0> lVar, int i11, InterfaceC3848i2<Boolean> interfaceC3848i22, InterfaceC3834g2 interfaceC3834g2) {
        b2 b2VarK0 = k0(interfaceC3848i2);
        if (b2VarK0 != null) {
            b2.a.a(b2VarK0, null, 1, null);
        }
        K(interfaceC3848i2, f70.k.d(o0Var, null, null, new c(z11, j11, lVar, i11, interfaceC3848i22, interfaceC3834g2, null), 3, null));
    }

    public static final void n0(o4.m mVar, final boolean z11, final float f11, final String str, final z30.a<j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1435831567);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.c(f11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1435831567, i13, -1, "nl.kruidvat.customer.app.ui.common.KVCartMinusButton (KVCartButtons.kt:666)");
            }
            o4.m mVarR = x3.r(n2.p.h(mVar4, l6.i.j(1), z11 ? ce0.a.U() : ce0.a.V(), b3.g.f()), f11);
            boolean z12 = (i13 & 7168) == 2048;
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: tb0.d3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3210z3.o0(str, (i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3503t2.c(onClick, w.d(mVarR, false, (l) objE, 1, null), z11, null, null, null, h4.m.e(2139027505, true, new p() { // from class: tb0.e3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3210z3.p0(z11, f11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i13 >> 12) & 14) | 1572864 | ((i13 << 3) & 896), 56);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.g3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3210z3.q0(mVar3, z11, f11, str, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        if (str != null) {
            g0.b0(semantics, str);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(boolean z11, float f11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2139027505, i11, -1, "nl.kruidvat.customer.app.ui.common.KVCartMinusButton.<anonymous> (KVCartButtons.kt:687)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_minus, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_icon_remove_from_cart, interfaceC3901q, 6), x3.r(o4.m.INSTANCE, k00.a.d(24, 0.0f, new a.Max(l6.i.j(f11 - l6.i.j(10)), null), interfaceC3901q, 6, 1)), z11 ? ce0.a.U() : ce0.a.V(), interfaceC3901q, z4.c.f91912g, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q0(o4.m mVar, boolean z11, float f11, String str, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n0(mVar, z11, f11, str, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void r0(o4.m mVar, final boolean z11, final float f11, final String str, final z30.a<j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1750918277);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.c(f11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(-1750918277, i13, -1, "nl.kruidvat.customer.app.ui.common.KVCartNoteButton (KVCartButtons.kt:744)");
            }
            o4.m mVarR = x3.r(n2.p.h(n2.j.c(mVar3, ce0.a.Y(), b3.g.f()), l6.i.j(1), ce0.a.i(), b3.g.f()), f11);
            boolean z12 = (i13 & 7168) == 2048;
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: tb0.l3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3210z3.s0(str, (i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3503t2.c(onClick, w.d(mVarR, false, (l) objE, 1, null), z11, null, null, null, h4.m.e(488522777, true, new p() { // from class: tb0.m3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3210z3.t0(f11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i13 >> 12) & 14) | 1572864 | ((i13 << 3) & 896), 56);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.n3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3210z3.u0(mVar2, z11, f11, str, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        if (str != null) {
            g0.b0(semantics, str);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t0(float f11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(488522777, i11, -1, "nl.kruidvat.customer.app.ui.common.KVCartNoteButton.<anonymous> (KVCartButtons.kt:765)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_notes, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_icon_note, interfaceC3901q, 6), x3.r(o4.m.INSTANCE, k00.a.d(24, 0.0f, new a.Max(l6.i.j(f11 - l6.i.j(10)), null), interfaceC3901q, 6, 1)), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u0(o4.m mVar, boolean z11, float f11, String str, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r0(mVar, z11, f11, str, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void v0(o4.m mVar, final boolean z11, final float f11, final String str, final z30.a<j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(705924819);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.c(f11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(705924819, i13, -1, "nl.kruidvat.customer.app.ui.common.KVCartPlusButton (KVCartButtons.kt:708)");
            }
            o4.m mVarR = x3.r(n2.j.c(mVar4, z11 ? ce0.a.U() : ce0.a.V(), b3.g.f()), f11);
            boolean z12 = (i13 & 7168) == 2048;
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: tb0.i3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3210z3.w0(str, (i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3503t2.c(onClick, w.d(mVarR, false, (l) objE, 1, null), z11, null, null, null, h4.m.e(-1349601423, true, new p() { // from class: tb0.j3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3210z3.x0(f11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i13 >> 12) & 14) | 1572864 | ((i13 << 3) & 896), 56);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.k3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3210z3.y0(mVar3, z11, f11, str, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w0(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        if (str != null) {
            g0.b0(semantics, str);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x0(float f11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1349601423, i11, -1, "nl.kruidvat.customer.app.ui.common.KVCartPlusButton.<anonymous> (KVCartButtons.kt:728)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_plus, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_icon_add_to_cart, interfaceC3901q, 6), x3.r(o4.m.INSTANCE, k00.a.d(24, 0.0f, new a.Max(l6.i.j(f11 - l6.i.j(10)), null), interfaceC3901q, 6, 1)), r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y0(o4.m mVar, boolean z11, float f11, String str, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        v0(mVar, z11, f11, str, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void z0(o4.m r48, final int r49, final float r50, z30.a<l30.j0> r51, kotlin.InterfaceC3901q r52, final int r53, final int r54) {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3210z3.z0(o4.m, int, float, z30.a, z3.q, int, int):void");
    }
}
