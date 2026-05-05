package wd0;

import android.media.ToneGenerator;
import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.g1;
import f70.o0;
import kotlin.C3042h7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import t2.x;
import t2.x3;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: SearchByScanSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u001as\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001ai\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lo4/m;", "modifier", "Lwd0/h;", "state", "Lkotlin/Function1;", "", "Ll30/j0;", "onScanDone", "Lkotlin/Function0;", "onManualInput", "onClearError", "onDismiss", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onOpenProduct", "k", "(Lo4/m;Lwd0/h;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz3/q;II)V", "error", "errorSubtext", "", "isLoading", "g", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;ZLz30/l;Lz30/a;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: compiled from: SearchByScanSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.search.SearchByScanSheetKt$SearchByScanSheet$1$1$1", f = "SearchByScanSheet.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f84073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SearchByScanState f84074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<g1> f84075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c5.a f84076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ToneGenerator f84077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l<Product, j0> f84078f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(SearchByScanState searchByScanState, z30.a<? extends g1> aVar, c5.a aVar2, ToneGenerator toneGenerator, l<? super Product, j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f84074b = searchByScanState;
            this.f84075c = aVar;
            this.f84076d = aVar2;
            this.f84077e = toneGenerator;
            this.f84078f = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f84074b, this.f84075c, this.f84076d, this.f84077e, this.f84078f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f84073a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Product product = this.f84074b.getProduct();
            if (product != null) {
                z30.a<g1> aVar = this.f84075c;
                c5.a aVar2 = this.f84076d;
                ToneGenerator toneGenerator = this.f84077e;
                l<Product, j0> lVar = this.f84078f;
                if (aVar != null) {
                    aVar.invoke();
                }
                aVar2.a(c5.b.INSTANCE.f());
                toneGenerator.startTone(44, 150);
                lVar.invoke(product);
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(o4.m r27, java.lang.String r28, java.lang.String r29, final boolean r30, final z30.l<? super java.lang.String, l30.j0> r31, final z30.a<l30.j0> r32, final z30.a<l30.j0> r33, kotlin.InterfaceC3901q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd0.g.g(o4.m, java.lang.String, java.lang.String, boolean, z30.l, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(final boolean z11, final l lVar, x xVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1750323939, i11, -1, "nl.kruidvat.customer.app.ui.search.SearchByScanScreen.<anonymous>.<anonymous> (SearchByScanSheet.kt:100)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_scan_title, interfaceC3901q, 6);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_scan_message, interfaceC3901q, 6);
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: wd0.f
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return g.i(z11, lVar, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eb0.b.b(strB, strB2, (l) objE, interfaceC3901q, 0);
            if (z11) {
                interfaceC3901q.Y(-1297083199);
                interfaceC3901q2 = interfaceC3901q;
                C3042h7.b(xVar.j(o4.m.INSTANCE, o4.e.INSTANCE.e()), 0L, l6.i.j(40), 0.0f, interfaceC3901q2, 384, 10);
            } else {
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.Y(-1300964833);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(boolean z11, l lVar, String it) {
        s.i(it, "it");
        if (!z11) {
            lVar.invoke(it);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(o4.m mVar, String str, String str2, boolean z11, l lVar, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, str, str2, z11, lVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void k(o4.m mVar, final SearchByScanState state, final l<? super String, j0> onScanDone, final z30.a<j0> onManualInput, final z30.a<j0> onClearError, final z30.a<j0> onDismiss, final l<? super Product, j0> onOpenProduct, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        s.i(state, "state");
        s.i(onScanDone, "onScanDone");
        s.i(onManualInput, "onManualInput");
        s.i(onClearError, "onClearError");
        s.i(onDismiss, "onDismiss");
        s.i(onOpenProduct, "onOpenProduct");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1953749939);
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
            i13 |= interfaceC3901qJ.G(state) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onScanDone) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onManualInput) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onClearError) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onDismiss) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenProduct) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i13) != 599186, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1953749939, i13, -1, "nl.kruidvat.customer.app.ui.search.SearchByScanSheet (SearchByScanSheet.kt:38)");
            }
            final c5.a aVar = (c5.a) interfaceC3901qJ.Q(c1.l());
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new ToneGenerator(3, 100);
                interfaceC3901qJ.w(objE);
            }
            final ToneGenerator toneGenerator = (ToneGenerator) objE;
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar5 = mVar4;
            a9.p(x3.f(mVar4, 0.0f, 1, null), null, null, null, ce0.a.k0(), 0L, null, null, 0L, 0.0f, false, 0.0f, true, null, null, onDismiss, null, null, null, null, h4.m.e(305410901, true, new r() { // from class: wd0.a
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return g.l(state, aVar, toneGenerator, onOpenProduct, onScanDone, onManualInput, onClearError, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 24960, (458752 & i13) | 384, 6, 1011690);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: wd0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g.n(mVar3, state, onScanDone, onManualInput, onClearError, onDismiss, onOpenProduct, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(SearchByScanState searchByScanState, c5.a aVar, ToneGenerator toneGenerator, l lVar, l lVar2, final z30.a aVar2, z30.a aVar3, o4.m unused$var$, final z30.a aVar4, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        Object aVar5;
        s.i(unused$var$, "$unused$var$");
        if ((i11 & 48) == 0) {
            i12 = i11 | (interfaceC3901q.G(aVar4) ? 32 : 16);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(305410901, i12, -1, "nl.kruidvat.customer.app.ui.search.SearchByScanSheet.<anonymous> (SearchByScanSheet.kt:52)");
            }
            boolean zG = interfaceC3901q.G(searchByScanState);
            int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean zG2 = (i13 == 32) | zG | interfaceC3901q.G(aVar) | interfaceC3901q.G(toneGenerator) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zG2 || objE == InterfaceC3901q.INSTANCE.a()) {
                aVar5 = new a(searchByScanState, aVar4, aVar, toneGenerator, lVar, null);
                interfaceC3901q.w(aVar5);
            } else {
                aVar5 = objE;
            }
            C3833g1.f(searchByScanState, (p) aVar5, interfaceC3901q, 0);
            String errorTitle = searchByScanState.getErrorTitle();
            String errorSubtext = searchByScanState.getErrorSubtext();
            boolean isLoading = searchByScanState.getIsLoading();
            boolean zX = interfaceC3901q.X(aVar2) | (i13 == 32);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: wd0.c
                    @Override // z30.a
                    public final Object invoke() {
                        return g.m(aVar4, aVar2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            g(null, errorTitle, errorSubtext, isLoading, lVar2, (z30.a) objE2, aVar3, interfaceC3901q, 0, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(z30.a aVar, z30.a aVar2) {
        if (aVar != null) {
        }
        aVar2.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(o4.m mVar, SearchByScanState searchByScanState, l lVar, z30.a aVar, z30.a aVar2, z30.a aVar3, l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, searchByScanState, lVar, aVar, aVar2, aVar3, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
