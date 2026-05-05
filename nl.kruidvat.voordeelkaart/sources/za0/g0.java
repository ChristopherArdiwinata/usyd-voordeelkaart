package za0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import f70.b2;
import fc0.BecomeMemberState;
import fc0.y0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2179c;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3007e2;
import kotlin.C3013e8;
import kotlin.C3232b1;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3559x2;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ToolbarItem;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.rg;
import kotlin.ug;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.app.ui.account.mycard.a;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import uc0.e1;
import v4.r1;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;
import za0.g0;

/* JADX INFO: compiled from: MyCardComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u007f\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aw\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001am\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010\"\u001a\u00020\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0097\u0001\u0010.\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00050'2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050'2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b.\u0010/¨\u00062²\u0006\u000e\u00100\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lnl/kruidvat/customer/app/ui/account/mycard/a$a;", "myCardUiState", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "onShowKruidvatClubDialog", "onScanCardDialog", "onJoinKVClub", "addCardToWallet", "", "isModal", "enableCardScanner", "W", "(Lo4/m;Lnl/kruidvat/customer/app/ui/account/mycard/a$a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;ZZLz3/q;II)V", "onCardNumberCopied", "f0", "(Lo4/m;Lnl/kruidvat/customer/app/ui/account/mycard/a$a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;ZLz3/q;II)V", "", "cardNumber", "userPoints", "isLoading", "m0", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;ZZLz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "T", "(Lo4/m;Lz30/a;Lz3/q;II)V", "k0", "(Lo4/m;Lz3/q;II)V", "", "Luc0/b;", "advantages", "onDismiss", "onGoToMyKv", "N", "(Ljava/util/List;Lz30/a;Lz30/a;Lz3/q;I)V", "Lfc0/e0;", "uiState", "onClose", "Lkotlin/Function1;", "onScanDone", "Lfc0/y0;", "onChangeEnrollment", "onCardAdded", "onEnrollmentDone", "onClearErrors", "C", "(Lo4/m;Lfc0/e0;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz3/q;II)V", "showCopyConfirmationToast", "isManualFlow", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {

    /* JADX INFO: compiled from: MyCardComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardComposableKt$CardScanDialog$1$1", f = "MyCardComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<y0, l30.j0> f92337b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super y0, l30.j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f92337b = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f92337b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f92336a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f92337b.invoke(y0.CAMERA);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyCardComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardComposableKt$CardScanDialog$2$1", f = "MyCardComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BecomeMemberState f92339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f70.o0 f92340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f92341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C3493s7 f92342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f92343f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f92344g;

        /* JADX INFO: compiled from: MyCardComposable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardComposableKt$CardScanDialog$2$1$1", f = "MyCardComposable.kt", l = {564}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f92345a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C3493s7 f92346b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C3493s7 c3493s7, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f92346b = c3493s7;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f92346b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f92345a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    C3493s7 c3493s7 = this.f92346b;
                    this.f92345a = 1;
                    if (c3493s7.o(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(BecomeMemberState becomeMemberState, f70.o0 o0Var, InterfaceC3848i2<Boolean> interfaceC3848i2, C3493s7 c3493s7, z30.a<l30.j0> aVar, z30.a<l30.j0> aVar2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f92339b = becomeMemberState;
            this.f92340c = o0Var;
            this.f92341d = interfaceC3848i2;
            this.f92342e = c3493s7;
            this.f92343f = aVar;
            this.f92344g = aVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 l(C3493s7 c3493s7, z30.a aVar, z30.a aVar2, Throwable th2) {
            if (!c3493s7.p()) {
                if (aVar == null) {
                    aVar = aVar2;
                }
                aVar.invoke();
            }
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f92339b, this.f92340c, this.f92341d, this.f92342e, this.f92343f, this.f92344g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f92338a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f92339b.getRequest() == y0.ACTIVATED && !g0.G(this.f92341d)) {
                b2 b2VarD = f70.k.d(this.f92340c, null, null, new a(this.f92342e, null), 3, null);
                final C3493s7 c3493s7 = this.f92342e;
                final z30.a<l30.j0> aVar = this.f92343f;
                final z30.a<l30.j0> aVar2 = this.f92344g;
                b2VarD.W0(new z30.l() { // from class: za0.h0
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return g0.b.l(c3493s7, aVar, aVar2, (Throwable) obj2);
                    }
                });
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyCardComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardComposableKt$ClubUSPComponent$1$1", f = "MyCardComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92347a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f92347a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.KVClubBenefits(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyCardComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardComposableKt$ClubUSPComponent$2$1$1$1$1", f = "MyCardComposable.kt", l = {520}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f92349b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C3493s7 c3493s7, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f92349b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f92349b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f92348a;
            if (i11 == 0) {
                l30.v.b(obj);
                C3493s7 c3493s7 = this.f92349b;
                this.f92348a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class e implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f92351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f92352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f92353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92354e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f92355b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f92356c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f92357d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f92355b = c2512z;
                this.f92356c = list;
                this.f92357d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f92355b.h(aVar, this.f92356c, this.f92357d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public e(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f92350a = interfaceC3848i2;
            this.f92351b = c2512z;
            this.f92352c = c2502p;
            this.f92353d = i11;
            this.f92354e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f92350a.getValue();
            long jI = this.f92351b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f92352c, list, linkedHashMap, this.f92353d);
            this.f92354e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f92351b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f92359c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f92358b = interfaceC3848i2;
            this.f92359c = c2502p;
        }

        public final void a() {
            this.f92358b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f92359c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f92360b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2512z c2512z) {
            super(1);
            this.f92360b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f92360b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class h extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f92362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f92363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f92364e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a f92365f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f92366g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a f92367h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, String str, z30.a aVar2, String str2, z30.a aVar3) {
            super(2);
            this.f92361b = interfaceC3848i2;
            this.f92362c = c2498l;
            this.f92363d = aVar;
            this.f92364e = str;
            this.f92365f = aVar2;
            this.f92366g = str2;
            this.f92367h = aVar3;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f92361b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f92362c.getHelpersHashCode();
            this.f92362c.d();
            C2498l c2498l = this.f92362c;
            interfaceC3901q.Y(-1859477628);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            bVarG.b();
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = i.f92368a;
                interfaceC3901q.w(objE);
            }
            o4.m mVarE = c2498l.e(companion, c2491fA, (z30.l) objE);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarE);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE2, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f11 = 16;
            o4.m mVarN = e3.n(x3.h(companion, 0.0f, 1, null), l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.h(), companion2.i(), interfaceC3901q, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901q, mVarN);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE3, companion3.e());
            u3 u3Var = u3.f70811a;
            InterfaceC2455v0 interfaceC2455v0B2 = q3.b(jVar.j(), companion2.i(), interfaceC3901q, 48);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901q, companion);
            z30.a<n5.g> aVarB3 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB3);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0B2, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE4, companion3.e());
            o4.m mVarR = x3.r(e3.r(companion, 0.0f, 0.0f, l6.i.j(4), 0.0f, 11, null), l6.i.j(24));
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.logo_icon, interfaceC3901q, 6);
            r1.Companion companion4 = r1.INSTANCE;
            long jH = companion4.h();
            int i12 = z4.c.f91912g;
            C3559x2.e(cVarC, "logo", mVarR, jH, interfaceC3901q, i12 | 3504, 0);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.home_label, interfaceC3901q, 6);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion5 = FontWeight.INSTANCE;
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), jG, companion5.k(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 0, 0, 131070);
            interfaceC3901q.y();
            interfaceC3901q.Y(35828489);
            e.b bVar = new e.b(0, 1, null);
            int iQ = bVar.q(new SpanStyle(ce0.a.t0(), l6.x.g(24), companion5.l(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
            try {
                String str = this.f92366g;
                if (str.length() == 0) {
                    str = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
                }
                bVar.h(str);
                bVar.n(iQ);
                bVar.h(" ");
                interfaceC3901q.Y(35843475);
                iQ = bVar.q(new SpanStyle(ce0.a.t0(), l6.x.g(21), companion5.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
                try {
                    bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.user_points, interfaceC3901q, 6));
                    bVar.n(iQ);
                    interfaceC3901q.R();
                    x5.e eVarR = bVar.r();
                    interfaceC3901q.R();
                    C3423nc.p(eVarR, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, interfaceC3901q, 0, 0, 524286);
                    interfaceC3901q.y();
                    C3013e8.s(this.f92364e, e3.p(x3.h(companion, 0.0f, 1, null), l6.i.j(f11), 0.0f, 2, null), true, true, 0.0f, 0.0f, null, this.f92365f, null, interfaceC3901q, 3504, 368);
                    o4.m mVarH = x3.h(companion, 0.0f, 1, null);
                    InterfaceC2455v0 interfaceC2455v0B3 = q3.b(jVar.j(), companion2.i(), interfaceC3901q, 48);
                    int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                    InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q.t();
                    o4.m mVarE5 = o4.k.e(interfaceC3901q, mVarH);
                    z30.a<n5.g> aVarB4 = companion3.b();
                    if (interfaceC3901q.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q.J();
                    if (interfaceC3901q.getInserting()) {
                        interfaceC3901q.M(aVarB4);
                    } else {
                        interfaceC3901q.u();
                    }
                    InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q);
                    C3970z5.i(interfaceC3901qC4, interfaceC2455v0B3, companion3.d());
                    C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion3.f());
                    C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion3.c());
                    C3970z5.g(interfaceC3901qC4, companion3.a());
                    C3970z5.i(interfaceC3901qC4, mVarE5, companion3.e());
                    o4.m mVarO = e3.o(t3.e(u3Var, companion, 1.0f, false, 2, null), l6.i.j(f11), l6.i.j(f11));
                    InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.h(), companion2.k(), interfaceC3901q, 6);
                    int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                    InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q.t();
                    o4.m mVarE6 = o4.k.e(interfaceC3901q, mVarO);
                    z30.a<n5.g> aVarB5 = companion3.b();
                    if (interfaceC3901q.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q.J();
                    if (interfaceC3901q.getInserting()) {
                        interfaceC3901q.M(aVarB5);
                    } else {
                        interfaceC3901q.u();
                    }
                    InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901q);
                    C3970z5.i(interfaceC3901qC5, interfaceC2455v0A2, companion3.d());
                    C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion3.f());
                    C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion3.c());
                    C3970z5.g(interfaceC3901qC5, companion3.a());
                    C3970z5.i(interfaceC3901qC5, mVarE6, companion3.e());
                    String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.my_card_scan_hint, interfaceC3901q, 6);
                    long jG3 = l6.x.g(16);
                    long jG4 = l6.x.g(20);
                    C3423nc.o(strB2, e3.r(companion, 0.0f, 0.0f, 0.0f, l6.i.j(8), 7, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), jG3, companion5.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
                    InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
                    if (this.f92367h == null) {
                        interfaceC3901q2.Y(1898197624);
                    } else {
                        interfaceC3901q2.Y(1898197625);
                        C2179c.c(this.f92367h, null, null, null, interfaceC3901q, 0, 14);
                        interfaceC3901q2 = interfaceC3901q;
                    }
                    interfaceC3901q2.R();
                    interfaceC3901q2.y();
                    C3559x2.e(s5.d.c(2131165791, interfaceC3901q2, 6), "activate card image", x3.r(companion, l6.i.j(R.styleable.AppCompatTheme_windowFixedHeightMajor)), companion4.h(), interfaceC3901q2, i12 | 3504, 0);
                    interfaceC3901q2.y();
                    interfaceC3901q2.y();
                    interfaceC3901q2.R();
                    if (this.f92362c.getHelpersHashCode() != helpersHashCode) {
                        C3833g1.h(this.f92363d, interfaceC3901q2, 6);
                    }
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                } finally {
                    bVar.n(iQ);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyCardComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f92368a = new i();

        i() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyCardComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f92369a;

        static {
            int[] iArr = new int[y0.values().length];
            try {
                iArr[y0.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y0.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y0.OPT_IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[y0.ACTIVATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[y0.ACTIVATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f92369a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [z30.a] */
    /* JADX WARN: Type inference failed for: r31v2 */
    public static final void C(o4.m mVar, final BecomeMemberState uiState, z30.a<l30.j0> aVar, final z30.a<l30.j0> onClose, final z30.l<? super String, l30.j0> onScanDone, final z30.l<? super y0, l30.j0> onChangeEnrollment, final z30.l<? super String, l30.j0> onCardAdded, final z30.a<l30.j0> onEnrollmentDone, final z30.a<l30.j0> onClearErrors, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final z30.a<l30.j0> aVar2;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar2;
        int i14;
        int i15;
        int i16;
        int i17;
        z30.p<InterfaceC3901q, Integer, l30.j0> pVarF;
        final z30.a<l30.j0> aVar3;
        final InterfaceC3848i2 interfaceC3848i2;
        Object obj;
        ?? r31;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onClose, "onClose");
        kotlin.jvm.internal.s.i(onScanDone, "onScanDone");
        kotlin.jvm.internal.s.i(onChangeEnrollment, "onChangeEnrollment");
        kotlin.jvm.internal.s.i(onCardAdded, "onCardAdded");
        kotlin.jvm.internal.s.i(onEnrollmentDone, "onEnrollmentDone");
        kotlin.jvm.internal.s.i(onClearErrors, "onClearErrors");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2008838691);
        if ((i11 & 48) == 0) {
            i13 = (interfaceC3901qJ.G(uiState) ? 32 : 16) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onClose) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onScanDone) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onChangeEnrollment) ? 131072 : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onCardAdded) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onEnrollmentDone) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onClearErrors) ? 67108864 : 33554432;
        }
        if (interfaceC3901qJ.q((38347921 & i13) != 38347920, i13 & 1)) {
            o4.m mVar3 = (i12 & 1) != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(2008838691, i13, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.CardScanDialog (MyCardComposable.kt:544)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            int i18 = 458752 & i13;
            boolean z11 = i18 == 131072;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(onChangeEnrollment, null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE3);
            }
            f70.o0 o0Var = (f70.o0) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new z30.l() { // from class: za0.e
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(g0.I((EnumC3523u7) obj2));
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE4, interfaceC3901qJ, 54, 0);
            y0 request = uiState.getRequest();
            int i19 = i13 & 7168;
            boolean zG = interfaceC3901qJ.G(uiState) | interfaceC3901qJ.G(o0Var) | interfaceC3901qJ.X(c3493s7T) | ((i13 & 896) == 256) | (i19 == 2048);
            Object objE5 = interfaceC3901qJ.E();
            if (zG || objE5 == companion.a()) {
                i14 = i13;
                i15 = i19;
                i16 = i18;
                i17 = 0;
                pVarF = null;
                b bVar = new b(uiState, o0Var, interfaceC3848i22, c3493s7T, aVar, onClose, null);
                aVar2 = aVar;
                aVar3 = onClose;
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901qJ.w(bVar);
                objE5 = bVar;
            } else {
                i14 = i13;
                i15 = i19;
                aVar2 = aVar;
                interfaceC3848i2 = interfaceC3848i22;
                i16 = i18;
                i17 = 0;
                pVarF = null;
                aVar3 = onClose;
            }
            C3833g1.f(request, (z30.p) objE5, interfaceC3901qJ, i17);
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion.a()) {
                objE6 = new z30.l() { // from class: za0.p
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(g0.J((EnumC3523u7) obj2));
                    }
                };
                interfaceC3901qJ.w(objE6);
            }
            C3493s7 c3493s7T2 = C3430o4.T(true, (z30.l) objE6, interfaceC3901qJ, 54, i17);
            float fJ = l6.i.j(16);
            ?? r27 = uiState.getRequest() != y0.ACTIVATING ? 1 : i17;
            y0 request2 = uiState.getRequest();
            int[] iArr = j.f92369a;
            long jU = iArr[request2.ordinal()] == 1 ? ce0.a.u() : ce0.a.J();
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close2, interfaceC3901qJ, 6);
            long jC = iArr[uiState.getRequest().ordinal()] == 1 ? ce0.a.C() : ce0.a.B();
            ?? errorMsg = iArr[uiState.getRequest().ordinal()] == 1 ? uiState.getErrorMsg() : pVarF;
            if (iArr[uiState.getRequest().ordinal()] == 2) {
                interfaceC3901qJ.Y(-758756492);
                int i21 = i16 == 131072 ? 1 : i17;
                Object objE7 = interfaceC3901qJ.E();
                if (i21 != 0 || objE7 == companion.a()) {
                    objE7 = new z30.a() { // from class: za0.y
                        @Override // z30.a
                        public final Object invoke() {
                            return g0.K(onChangeEnrollment);
                        }
                    };
                    interfaceC3901qJ.w(objE7);
                }
                interfaceC3901qJ.R();
                r31 = (z30.a) objE7;
            } else {
                interfaceC3901qJ.Y(-758653076);
                if (aVar2 == null) {
                    interfaceC3901qJ.Y(-758653077);
                    interfaceC3901qJ.R();
                    obj = pVarF;
                } else {
                    interfaceC3901qJ.Y(-758653076);
                    boolean zX = interfaceC3901qJ.X(aVar2);
                    Object objE8 = interfaceC3901qJ.E();
                    if (zX || objE8 == companion.a()) {
                        objE8 = new z30.a() { // from class: za0.z
                            @Override // z30.a
                            public final Object invoke() {
                                return g0.L(aVar2);
                            }
                        };
                        interfaceC3901qJ.w(objE8);
                    }
                    interfaceC3901qJ.R();
                    obj = (z30.a) objE8;
                }
                interfaceC3901qJ.R();
                r31 = obj;
            }
            if (iArr[uiState.getRequest().ordinal()] == 3) {
                pVarF = za0.d.f92310a.f();
            }
            int i22 = (interfaceC3901qJ.G(uiState) ? 1 : 0) | ((i14 & 29360128) == 8388608 ? 1 : i17);
            if (i15 == 2048) {
                i17 = 1;
            }
            int i23 = i22 | i17;
            Object objE9 = interfaceC3901qJ.E();
            if (i23 != 0 || objE9 == companion.a()) {
                objE9 = new z30.a() { // from class: za0.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return g0.M(uiState, onEnrollmentDone, aVar3);
                    }
                };
                interfaceC3901qJ.w(objE9);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, c3493s7T2, cVarC, null, jU, 0L, pVarF, errorMsg, jC, 0.0f, r27, fJ, false, null, r31, (z30.a) objE9, null, null, null, null, h4.m.e(-2040805861, true, new z30.r() { // from class: za0.b0
                @Override // z30.r
                public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                    return g0.D(uiState, onScanDone, onChangeEnrollment, onClearErrors, onCardAdded, interfaceC3848i2, (o4.m) obj2, (z30.a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, z4.c.f91912g << 6, 432, 6, 991785);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            aVar2 = aVar;
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final z30.a<l30.j0> aVar4 = aVar2;
            interfaceC3878m4M.a(new z30.p() { // from class: za0.c0
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return g0.F(mVar2, uiState, aVar4, onClose, onScanDone, onChangeEnrollment, onCardAdded, onEnrollmentDone, onClearErrors, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(BecomeMemberState becomeMemberState, z30.l lVar, final z30.l lVar2, z30.a aVar, z30.l lVar3, InterfaceC3848i2 interfaceC3848i2, o4.m modifier, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2040805861, i12, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.CardScanDialog.<anonymous> (MyCardComposable.kt:618)");
            }
            int i13 = j.f92369a[becomeMemberState.getRequest().ordinal()];
            if (i13 == 1) {
                interfaceC3901q.Y(1909812246);
                H(interfaceC3848i2, false);
                o4.m mVarH = x3.h(e3.r(modifier, 0.0f, 0.0f, 0.0f, l6.i.j(16), 7, null), 0.0f, 1, null);
                String errorMsg = becomeMemberState.getErrorMsg();
                boolean zX = interfaceC3901q.X(lVar2);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: za0.d0
                        @Override // z30.a
                        public final Object invoke() {
                            return g0.E(lVar2);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                hc0.c.c(mVarH, errorMsg, lVar, (z30.a) objE, aVar, interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            } else if (i13 == 2) {
                interfaceC3901q.Y(1910341261);
                H(interfaceC3848i2, true);
                ic0.g.g(e3.r(modifier, 0.0f, 0.0f, 0.0f, l6.i.j(16), 7, null), null, becomeMemberState.getErrorMsg(), 0, lVar3, aVar, interfaceC3901q, 0, 10);
                interfaceC3901q.R();
            } else if (i13 == 3) {
                interfaceC3901q.Y(1909736947);
                interfaceC3901q.R();
            } else if (i13 == 4) {
                interfaceC3901q.Y(1910721414);
                gc0.b.b(true, modifier, interfaceC3901q, ((i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
                interfaceC3901q.R();
            } else {
                if (i13 != 5) {
                    interfaceC3901q.Y(1585624279);
                    interfaceC3901q.R();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3901q.Y(1910861317);
                gc0.b.b(false, modifier, interfaceC3901q, ((i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(z30.l lVar) {
        lVar.invoke(y0.MANUAL);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(o4.m mVar, BecomeMemberState becomeMemberState, z30.a aVar, z30.a aVar2, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar3, z30.a aVar4, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        C(mVar, becomeMemberState, aVar, aVar2, lVar, lVar2, lVar3, aVar3, aVar4, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void H(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(z30.l lVar) {
        lVar.invoke(y0.CAMERA);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(BecomeMemberState becomeMemberState, z30.a aVar, z30.a aVar2) {
        if (becomeMemberState.getRequest() == y0.ACTIVATED) {
            aVar.invoke();
        }
        aVar2.invoke();
        return l30.j0.f45804a;
    }

    public static final void N(final List<? extends uc0.b> advantages, z30.a<l30.j0> aVar, final z30.a<l30.j0> onGoToMyKv, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<l30.j0> onDismiss = aVar;
        kotlin.jvm.internal.s.i(advantages, "advantages");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        kotlin.jvm.internal.s.i(onGoToMyKv, "onGoToMyKv");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1447089573);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(advantages) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onGoToMyKv) ? 256 : 128;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1447089573, i13, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.ClubUSPComponent (MyCardComposable.kt:467)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new c(null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE2);
            }
            final f70.o0 o0Var = (f70.o0) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = new z30.l() { // from class: za0.h
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(g0.O((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            final C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE3, interfaceC3901qJ, 54, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.A(x3.h(o4.m.INSTANCE, 0.0f, 1, null), null, false, 3, null), c3493s7T, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, 0L, ce0.a.j0(), null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(133601363, true, new z30.r() { // from class: za0.i
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return g0.P(advantages, o0Var, c3493s7T, onGoToMyKv, onDismiss, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 196614, ((i13 << 12) & 458752) | 6, 6, 1014744);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: za0.j
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g0.S(advantages, onDismiss, onGoToMyKv, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(List list, final f70.o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, final z30.a aVar2, o4.m modifier, z30.a aVar3, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(133601363, i12, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.ClubUSPComponent.<anonymous> (MyCardComposable.kt:490)");
            }
            o4.m mVarR = e3.r(v2.i(modifier, v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null), 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarR);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3559x2.e(s5.d.c(2131165330, interfaceC3901q, 6), "top image", null, r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3120, 4);
            m.Companion companion2 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarR2 = e3.r(companion2, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.club_usp_text, interfaceC3901q, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: za0.k
                    @Override // z30.a
                    public final Object invoke() {
                        return g0.Q(o0Var, c3493s7, aVar, aVar2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            e1.K(companion2, list, null, null, false, false, nl.kruidvat.voordeelkaart.R.string.go_to_my_kv, (z30.a) objE, interfaceC3901q, 1597446, 44);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(f70.o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, final z30.a aVar2) {
        f70.k.d(o0Var, null, null, new d(c3493s7, null), 3, null).W0(new z30.l() { // from class: za0.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g0.R(c3493s7, aVar, aVar2, (Throwable) obj);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(C3493s7 c3493s7, z30.a aVar, z30.a aVar2, Throwable th2) {
        if (!c3493s7.p()) {
            aVar.invoke();
            aVar2.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(List list, z30.a aVar, z30.a aVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        N(list, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void T(o4.m mVar, final z30.a<l30.j0> onJoinKVClub, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        kotlin.jvm.internal.s.i(onJoinKVClub, "onJoinKVClub");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(735635743);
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
            i13 |= interfaceC3901qJ.G(onJoinKVClub) ? 32 : 16;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 19) != 18, i15 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(735635743, i15, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.JoinKVClubBannerComponent (MyCardComposable.kt:370)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVar4 = mVar3;
            C3559x2.e(s5.d.c(2131165323, interfaceC3901qJ, 6), "top banner", null, r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
            m.Companion companion2 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarR = e3.r(companion2, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.join_kv_club, interfaceC3901qJ, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(32), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(38), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.loyalty_signup_action, interfaceC3901qJ, 6);
            TextStyle textStyle = new TextStyle(ce0.a.r(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null);
            float fG = k00.a.g(40, interfaceC3901qJ, 6);
            float fJ = l6.i.j(f11);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, null, null, null, 14, null);
            o4.m mVarR2 = e3.r(companion2, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            boolean z11 = (i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: za0.u
                    @Override // z30.a
                    public final Object invoke() {
                        return g0.U(onJoinKVClub);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3007e2.h(strB, textStyle, mVarR2, 0L, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, fG, fJ, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE, interfaceC3901qJ, 0, 24576, 0, 8363512);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: za0.v
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g0.V(mVar2, onJoinKVClub, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        T(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void W(o4.m r39, final nl.kruidvat.customer.app.ui.account.mycard.a.MyCardUiState r40, final z30.a<l30.j0> r41, final z30.a<l30.j0> r42, final z30.a<l30.j0> r43, final z30.a<l30.j0> r44, z30.a<l30.j0> r45, boolean r46, boolean r47, kotlin.InterfaceC3901q r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za0.g0.W(o4.m, nl.kruidvat.customer.app.ui.account.mycard.a$a, z30.a, z30.a, z30.a, z30.a, z30.a, boolean, boolean, z3.q, int, int):void");
    }

    private static final boolean X(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void Y(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(boolean z11, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(483067340, i11, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardComposable.<anonymous> (MyCardComposable.kt:118)");
            }
            if (z11) {
                interfaceC3901q.Y(-1376214537);
                rg.h(x3.h(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.j0(), false, null, null, null, null, ce0.a.u0(), kotlin.collections.u.e(new ToolbarItem(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901q, 6), ce0.a.B(), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_close, interfaceC3901q, 6), aVar, false, null, 48, null)), true, null, aVar, interfaceC3901q, (z4.c.f91912g << 24) | 818086326, 0, 1112);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1375424254);
                ug.c(x3.h(o4.m.INSTANCE, 0.0f, 1, null), s5.f.b(nl.kruidvat.voordeelkaart.R.string.my_kruidvat_club_card_title, interfaceC3901q, 6), null, null, null, null, false, 0L, 0L, l6.i.j(16), l6.i.j(8), null, false, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_arrow_back, interfaceC3901q, 6), ce0.a.u0(), null, false, aVar, null, interfaceC3901q, 805306374, (z4.c.f91912g << 9) | 24966, 363004);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2009552781, i12, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardComposable.<anonymous> (MyCardComposable.kt:156)");
            }
            boolean zX = X(interfaceC3848i2);
            o4.m mVarH = x3.h(KVScaffold.j(o4.m.INSTANCE, o4.e.INSTANCE.m()), 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: za0.l
                    @Override // z30.a
                    public final Object invoke() {
                        return g0.b0(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.o(mVarH, zX, 0L, nl.kruidvat.voordeelkaart.R.string.clipboard_card_number_copied, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 3072, 48, 2036);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(InterfaceC3848i2 interfaceC3848i2) {
        Y(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(a.MyCardUiState myCardUiState, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, boolean z11, final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(244811237, i11, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardComposable.<anonymous> (MyCardComposable.kt:166)");
            }
            o4.m mVarN = e3.n(x3.f(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16));
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: za0.m
                    @Override // z30.a
                    public final Object invoke() {
                        return g0.d0(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            f0(mVarN, myCardUiState, aVar, aVar2, aVar3, aVar4, (z30.a) objE, z11, interfaceC3901q, 1572870, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d0(InterfaceC3848i2 interfaceC3848i2) {
        Y(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(o4.m mVar, a.MyCardUiState myCardUiState, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, boolean z11, boolean z12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        W(mVar, myCardUiState, aVar, aVar2, aVar3, aVar4, aVar5, z11, z12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void f0(o4.m r30, final nl.kruidvat.customer.app.ui.account.mycard.a.MyCardUiState r31, final z30.a<l30.j0> r32, final z30.a<l30.j0> r33, final z30.a<l30.j0> r34, z30.a<l30.j0> r35, z30.a<l30.j0> r36, boolean r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za0.g0.f0(o4.m, nl.kruidvat.customer.app.ui.account.mycard.a$a, z30.a, z30.a, z30.a, z30.a, z30.a, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i0(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j0(o4.m mVar, a.MyCardUiState myCardUiState, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f0(mVar, myCardUiState, aVar, aVar2, aVar3, aVar4, aVar5, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void k0(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(840749103);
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
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(840749103, i13, -1, "nl.kruidvat.customer.app.ui.account.mycard.composable.RegisterCardComponent (MyCardComposable.kt:406)");
            }
            mVar3 = mVar4;
            C3232b1.b(mVar3, b3.g.c(l6.i.j(16)), C3571y0.f79730a.b(ce0.a.c0(), 0L, 0L, 0L, interfaceC3901qJ, (C3571y0.f79731b << 12) | 6, 14), null, null, za0.d.f92310a.d(), interfaceC3901qJ, (i13 & 14) | 196608, 24);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: za0.t
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g0.l0(mVar3, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l0(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k0(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m0(o4.m r26, final java.lang.String r27, final java.lang.String r28, boolean r29, boolean r30, final z30.a<l30.j0> r31, z30.a<l30.j0> r32, z30.a<l30.j0> r33, kotlin.InterfaceC3901q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za0.g0.m0(o4.m, java.lang.String, java.lang.String, boolean, boolean, z30.a, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o0(o4.m mVar, String str, String str2, boolean z11, boolean z12, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        m0(mVar, str, str2, z11, z12, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
