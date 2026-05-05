package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import gb0.d;
import ib0.KVOfflineOrderEntryUiModel;
import ib0.h;
import kotlin.C2207g1;
import kotlin.C3226aa;
import kotlin.C3286ea;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3301fa;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import n2.j;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import q3.a;
import t2.e3;
import t2.t3;
import t2.x3;
import t2.y;
import v4.r1;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: OfflineCartItemComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001as\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015²\u0006\u000e\u0010\u0012\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "", "key", "Lib0/i;", "entry", "Lfb0/g5;", "cartType", "Lkotlin/Function1;", "Ll30/j0;", "onDeleteOfflineEntry", "Lkotlin/Function2;", "", "Lib0/h;", "onCheck", "onSearch", "f", "(Lo4/m;Ljava/lang/String;Lib0/i;Lfb0/g5;Lz30/l;Lz30/p;Lz30/l;Lz3/q;II)V", "isDeleted", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k7 {

    /* JADX INFO: compiled from: OfflineCartItemComposable.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.OfflineCartItemComposableKt$OfflineCartItemComposable$1$1", f = "OfflineCartItemComposable.kt", l = {R.styleable.AppCompatTheme_dialogPreferredPadding}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3286ea f29182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f29183c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C3286ea c3286ea, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29182b = c3286ea;
            this.f29183c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29182b, this.f29183c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f29181a;
            if (i11 == 0) {
                v.b(obj);
                k7.h(this.f29183c, false);
                C3286ea c3286ea = this.f29182b;
                EnumC3301fa enumC3301fa = EnumC3301fa.Settled;
                this.f29181a = 1;
                if (c3286ea.k(enumC3301fa, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OfflineCartItemComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29184a;

        static {
            int[] iArr = new int[EnumC3301fa.values().length];
            try {
                iArr[EnumC3301fa.EndToStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f29184a = iArr;
        }
    }

    public static final void f(o4.m mVar, final String key, final KVOfflineOrderEntryUiModel entry, final EnumC2024g5 cartType, final l<? super KVOfflineOrderEntryUiModel, j0> onDeleteOfflineEntry, final p<? super Boolean, ? super h, j0> onCheck, final l<? super String, j0> onSearch, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        s.i(key, "key");
        s.i(entry, "entry");
        s.i(cartType, "cartType");
        s.i(onDeleteOfflineEntry, "onDeleteOfflineEntry");
        s.i(onCheck, "onCheck");
        s.i(onSearch, "onSearch");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-141470640);
        if ((i11 & 48) == 0) {
            i13 = (interfaceC3901qJ.X(key) ? 32 : 16) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(entry) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.d(cartType.ordinal()) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onDeleteOfflineEntry) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onCheck) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onSearch) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599185 & i13) != 599184, i13 & 1)) {
            o4.m mVar3 = (i12 & 1) != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(-141470640, i13, -1, "nl.kruidvat.customer.app.ui.cart.OfflineCartItemComposable (OfflineCartItemComposable.kt:42)");
            }
            boolean z11 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            boolean zX = interfaceC3901qJ.X(interfaceC3848i2) | ((57344 & i13) == 16384) | ((i13 & 896) == 256);
            Object objE2 = interfaceC3901qJ.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new l() { // from class: fb0.f7
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(k7.i(onDeleteOfflineEntry, entry, interfaceC3848i2, (EnumC3301fa) obj));
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            final C3286ea c3286eaM = C3226aa.m(null, (l) objE2, null, interfaceC3901qJ, 0, 5);
            boolean zX2 = interfaceC3901qJ.X(interfaceC3848i2) | interfaceC3901qJ.G(c3286eaM);
            Object objE3 = interfaceC3901qJ.E();
            if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new a(c3286eaM, interfaceC3848i2, null);
                interfaceC3901qJ.w(objE3);
            }
            C3833g1.f(key, (p) objE3, interfaceC3901qJ, (i13 >> 3) & 14);
            C3226aa.g(c3286eaM, h4.m.e(-1353911438, true, new q() { // from class: fb0.g7
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return k7.j(c3286eaM, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), null, false, true, false, null, h4.m.e(2133559724, true, new q() { // from class: fb0.h7
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return k7.l(cartType, entry, onCheck, onSearch, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, C3286ea.f77827d | 12610608, 100);
            interfaceC3901qJ = interfaceC3901qJ;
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
            interfaceC3878m4M.a(new p() { // from class: fb0.i7
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k7.n(mVar2, key, entry, cartType, onDeleteOfflineEntry, onCheck, onSearch, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean g(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(l lVar, KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel, InterfaceC3848i2 interfaceC3848i2, EnumC3301fa it) {
        s.i(it, "it");
        if (it != EnumC3301fa.EndToStart || g(interfaceC3848i2)) {
            return false;
        }
        h(interfaceC3848i2, true);
        lVar.invoke(kVOfflineOrderEntryUiModel);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(C3286ea c3286ea, t3 SwipeToDismissBox, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(SwipeToDismissBox, "$this$SwipeToDismissBox");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1353911438, i11, -1, "nl.kruidvat.customer.app.ui.cart.OfflineCartItemComposable.<anonymous> (OfflineCartItemComposable.kt:69)");
            }
            InterfaceC3928t5<r1> interfaceC3928t5A = C2207g1.a(b.f29184a[c3286ea.e().ordinal()] == 1 ? ce0.a.k() : ce0.a.c(), null, "", null, interfaceC3901q, 384, 10);
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = e3.r(j.d(x3.f(companion, 0.0f, 1, null), k(interfaceC3928t5A), null, 2, null), 0.0f, 0.0f, i.j(16), 0.0f, 11, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.f(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarR);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            C3559x2.d(s3.a.a(a.b.f62392a), "Delete", companion, ce0.a.C(), interfaceC3901q, 3504, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final long k(InterfaceC3928t5<r1> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(EnumC2024g5 enumC2024g5, final KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel, final p pVar, l lVar, t3 SwipeToDismissBox, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(SwipeToDismissBox, "$this$SwipeToDismissBox");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2133559724, i11, -1, "nl.kruidvat.customer.app.ui.cart.OfflineCartItemComposable.<anonymous> (OfflineCartItemComposable.kt:92)");
            }
            o4.m mVarH = x3.h(j.d(o4.m.INSTANCE, ce0.a.c(), null, 2, null), 0.0f, 1, null);
            boolean z11 = enumC2024g5 == EnumC2024g5.OFFLINE || enumC2024g5 == EnumC2024g5.OFFLINE_MIXED;
            boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.X(kVOfflineOrderEntryUiModel);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: fb0.j7
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return k7.m(pVar, kVOfflineOrderEntryUiModel, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901q.w(objE);
            }
            d.d(mVarH, kVOfflineOrderEntryUiModel, z11, (l) objE, lVar, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(p pVar, KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel, boolean z11) {
        pVar.invoke(Boolean.valueOf(z11), kVOfflineOrderEntryUiModel);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(o4.m mVar, String str, KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel, EnumC2024g5 enumC2024g5, l lVar, p pVar, l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, str, kVOfflineOrderEntryUiModel, enumC2024g5, lVar, pVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
