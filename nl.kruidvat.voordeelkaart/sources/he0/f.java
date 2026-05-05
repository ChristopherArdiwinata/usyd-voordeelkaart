package he0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.OrderWarning;
import da0.QuantityUpdate;
import f70.p0;
import f70.y0;
import ie0.ProductUiState;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.yb;

/* JADX INFO: compiled from: WishlistEntryComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a§\u0001\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lie0/e0;", "productUiState", "", "isScrolling", "", "removalTimeoutMillis", "Lkotlin/Function0;", "Ll30/j0;", "onOpen", "Lkotlin/Function1;", "Lda0/p;", "onUpdateCart", "onRemoveFavorite", "Lda0/k;", "onQuantityWarning", "onFastlaneInfoClick", "onAddNote", "", "onClickUrl", "c", "(Lo4/m;Lie0/e0;ZJLz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz3/q;III)V", "inWishlist", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: compiled from: WishlistEntryComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistEntryComposableKt$WishlistEntryComposable$1$1$1", f = "WishlistEntryComposable.kt", l = {49}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f34991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f34992c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j11, z30.a<l30.j0> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34991b = j11;
            this.f34992c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f34991b, this.f34992c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f34990a;
            if (i11 == 0) {
                l30.v.b(obj);
                long j11 = this.f34991b;
                this.f34990a = 1;
                if (y0.b(j11, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            this.f34992c.invoke();
            return l30.j0.f45804a;
        }
    }

    public static final void c(o4.m mVar, final ProductUiState productUiState, final boolean z11, long j11, final z30.a<l30.j0> onOpen, final z30.l<? super QuantityUpdate, l30.j0> onUpdateCart, final z30.a<l30.j0> onRemoveFavorite, final z30.l<? super OrderWarning, l30.j0> onQuantityWarning, final z30.a<l30.j0> onFastlaneInfoClick, final z30.a<l30.j0> onAddNote, final z30.l<? super String, l30.j0> onClickUrl, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        int i14;
        long j12;
        int i15;
        int i16;
        boolean z12;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar2;
        final long j13;
        long j14;
        kotlin.jvm.internal.s.i(productUiState, "productUiState");
        kotlin.jvm.internal.s.i(onOpen, "onOpen");
        kotlin.jvm.internal.s.i(onUpdateCart, "onUpdateCart");
        kotlin.jvm.internal.s.i(onRemoveFavorite, "onRemoveFavorite");
        kotlin.jvm.internal.s.i(onQuantityWarning, "onQuantityWarning");
        kotlin.jvm.internal.s.i(onFastlaneInfoClick, "onFastlaneInfoClick");
        kotlin.jvm.internal.s.i(onAddNote, "onAddNote");
        kotlin.jvm.internal.s.i(onClickUrl, "onClickUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(82915102);
        int i17 = i13 & 1;
        if (i17 != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i14 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(productUiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        int i18 = i13 & 8;
        if (i18 != 0) {
            i14 |= 3072;
            j12 = j11;
        } else {
            j12 = j11;
            if ((i11 & 3072) == 0) {
                i14 |= interfaceC3901qJ.e(j12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
            }
        }
        if ((i11 & 24576) == 0) {
            i14 |= interfaceC3901qJ.G(onOpen) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onUpdateCart) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onRemoveFavorite) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onQuantityWarning) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onFastlaneInfoClick) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onAddNote) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i15 = i12 | (interfaceC3901qJ.G(onClickUrl) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i14 & 306783379) == 306783378 && (i15 & 3) == 2) {
            i16 = i15;
            z12 = false;
        } else {
            i16 = i15;
            z12 = true;
        }
        if (interfaceC3901qJ.q(z12, i14 & 1)) {
            o4.m mVar3 = i17 != 0 ? o4.m.INSTANCE : mVar;
            final long j15 = i18 != 0 ? 3000L : j12;
            if (C3804c0.m()) {
                C3804c0.q(82915102, i14, i16, "nl.kruidvat.customer.app.ui.wishlist.WishlistEntryComposable (WishlistEntryComposable.kt:33)");
            }
            boolean zX = interfaceC3901qJ.X(productUiState.getProduct());
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3886n5.e(Boolean.TRUE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            int i19 = i16;
            if (objE2 == companion.a()) {
                objE2 = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE2);
            }
            final f70.o0 o0Var = (f70.o0) objE2;
            o4.m mVar4 = mVar3;
            boolean zX2 = interfaceC3901qJ.X(interfaceC3848i2) | interfaceC3901qJ.G(o0Var) | ((i14 & 7168) == 2048) | ((3670016 & i14) == 1048576);
            Object objE3 = interfaceC3901qJ.E();
            if (zX2 || objE3 == companion.a()) {
                z30.a aVar = new z30.a() { // from class: he0.d
                    @Override // z30.a
                    public final Object invoke() {
                        return f.f(o0Var, interfaceC3848i2, j15, onRemoveFavorite);
                    }
                };
                j14 = j15;
                interfaceC3901qJ.w(aVar);
                objE3 = aVar;
            } else {
                j14 = j15;
            }
            yb.E(mVar4, productUiState, false, z11, onOpen, onUpdateCart, (z30.a) objE3, onQuantityWarning, onFastlaneInfoClick, onAddNote, onClickUrl, interfaceC3901qJ, (i14 & R.styleable.AppCompatTheme_windowNoTitle) | ((i14 << 3) & 7168) | (57344 & i14) | (458752 & i14) | (29360128 & i14) | (234881024 & i14) | (1879048192 & i14), i19 & 14, 4);
            interfaceC3901q2 = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
            j13 = j14;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar2 = mVar;
            j13 = j12;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: he0.e
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.g(mVar2, productUiState, z11, j13, onOpen, onUpdateCart, onRemoveFavorite, onQuantityWarning, onFastlaneInfoClick, onAddNote, onClickUrl, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean d(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void e(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(f70.o0 o0Var, InterfaceC3848i2 interfaceC3848i2, long j11, z30.a aVar) {
        e(interfaceC3848i2, !d(interfaceC3848i2));
        if (d(interfaceC3848i2)) {
            p0.e(o0Var, null, 1, null);
        } else {
            f70.k.d(o0Var, null, null, new a(j11, aVar, null), 3, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, ProductUiState productUiState, boolean z11, long j11, z30.a aVar, z30.l lVar, z30.a aVar2, z30.l lVar2, z30.a aVar3, z30.a aVar4, z30.l lVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        c(mVar, productUiState, z11, j11, aVar, lVar, aVar2, lVar2, aVar3, aVar4, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }
}
