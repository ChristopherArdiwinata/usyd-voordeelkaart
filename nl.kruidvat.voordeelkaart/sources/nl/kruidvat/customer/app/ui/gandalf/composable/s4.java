package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfProductRecallComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import j$.time.LocalDateTime;
import j$.time.format.DateTimeFormatter;
import j$.time.format.ResolverStyle;
import java.util.Locale;
import kotlin.C1421b;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: ProductRecallComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aO\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aI\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;", "component", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "k", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;Lz30/a;Lz3/q;II)V", "", OTUXParamsKeys.OT_UX_TITLE, "Lv4/r1;", "titleColor", "text", "j$/time/LocalDateTime", "date", "n", "(Lo4/m;Ljava/lang/String;Lv4/r1;Ljava/lang/String;Lj$/time/LocalDateTime;Lz30/a;Lz3/q;II)V", "", "isTextLarge", "g", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;ZLz3/q;II)V", "i", "(Lo4/m;Ljava/lang/String;Lv4/r1;Ljava/lang/String;ZLj$/time/LocalDateTime;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s4 {

    /* JADX INFO: compiled from: ProductRecallComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.ProductRecallComposableKt$ProductRecallComposable$1$1", f = "ProductRecallComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GandalfProductRecallComponent f53791b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(GandalfProductRecallComponent gandalfProductRecallComponent, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53791b = gandalfProductRecallComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f53791b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53790a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            e90.a.f25306a.a(new s80.f("product_recall - " + this.f53791b.getText(), s80.d.WARNING, "page"));
            return l30.j0.f45804a;
        }
    }

    public static final void g(o4.m mVar, final GandalfProductRecallComponent component, final boolean z11, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        boolean z12;
        final o4.m mVar2;
        kotlin.jvm.internal.s.i(component, "component");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(731989939);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            z12 = z11;
            i13 |= interfaceC3901qJ.b(z12) ? 256 : 128;
        } else {
            z12 = z11;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            o4.m mVar3 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(731989939, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ProductRecallBanner (ProductRecallComposable.kt:127)");
            }
            String title = component.getTitle();
            String titleColor = component.getTitleColor();
            v4.r1 r1VarJ = titleColor != null ? v4.r1.j(C1421b.a(titleColor)) : null;
            String text = component.getText();
            String date = component.getDate();
            i(mVar3, title, r1VarJ, text, z12, date != null ? lc0.i3.b(date) : null, interfaceC3901qJ, (i13 & 14) | (57344 & (i13 << 6)), 0);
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
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.q4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s4.h(mVar2, component, z11, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(o4.m mVar, GandalfProductRecallComponent gandalfProductRecallComponent, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, gandalfProductRecallComponent, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void i(o4.m mVar, final String str, final v4.r1 r1Var, final String str2, final boolean z11, final LocalDateTime localDateTime, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        TextStyle textStyle;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1601701926);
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(r1Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(localDateTime) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i13) != 74898, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1601701926, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ProductRecallBanner (ProductRecallComposable.kt:146)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = DateTimeFormatter.ofPattern("dd-MM-uuuu", Locale.ROOT).withResolverStyle(ResolverStyle.SMART);
                interfaceC3901qJ.w(objE);
            }
            DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) objE;
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            o4.m mVar5 = mVar4;
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            e.c cVarI = companion.i();
            j.f fVarR = jVar.r(l6.i.j(4));
            m.Companion companion3 = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, companion3);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.u3 u3Var = t2.u3.f70811a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_warning_16, interfaceC3901qJ, 6), null, null, r1Var != null ? r1Var.getValue() : v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 48, 4);
            interfaceC3901q2 = interfaceC3901qJ;
            c7.f(null, str, null, r1Var, null, null, interfaceC3901q2, (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | ((i13 << 3) & 7168), 53);
            interfaceC3901q2.y();
            String str3 = str2 == null ? "" : str2;
            if (z11) {
                textStyle = new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null);
            } else {
                textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
            }
            C3423nc.o(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q2, 0, 0, 131070);
            String str4 = localDateTime != null ? dateTimeFormatter.format(localDateTime) : null;
            String str5 = str4 == null ? "" : str4;
            C3423nc.o(str5, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 0, 0, 131070);
            interfaceC3901q2.y();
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
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.r4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s4.j(mVar3, str, r1Var, str2, z11, localDateTime, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, String str, v4.r1 r1Var, String str2, boolean z11, LocalDateTime localDateTime, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, str, r1Var, str2, z11, localDateTime, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void k(o4.m mVar, final GandalfProductRecallComponent component, final z30.a<l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        v4.r1 r1VarJ;
        LocalDateTime localDateTimeB;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(174483170);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(174483170, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ProductRecallComposable (ProductRecallComposable.kt:48)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            boolean zG = interfaceC3901qJ.G(component);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(component, null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901qJ, 6);
            String title = component.getTitle();
            String titleColor = component.getTitleColor();
            if (titleColor != null) {
                r1VarJ = v4.r1.j(C1421b.a(titleColor));
                localDateTimeB = null;
            } else {
                r1VarJ = null;
                localDateTimeB = null;
            }
            String text = component.getText();
            String date = component.getDate();
            if (date != null) {
                localDateTimeB = lc0.i3.b(date);
            }
            boolean zG2 = interfaceC3901qJ.G(component) | ((i13 & 896) == 256);
            Object objE2 = interfaceC3901qJ.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.m4
                    @Override // z30.a
                    public final Object invoke() {
                        return s4.l(component, onClick);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            int i15 = i13 & 14;
            o4.m mVar3 = mVar;
            n(mVar3, title, r1VarJ, text, localDateTimeB, (z30.a) objE2, interfaceC3901qJ, i15, 0);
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
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.n4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s4.m(mVar2, component, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(GandalfProductRecallComponent gandalfProductRecallComponent, z30.a aVar) {
        e90.a.f25306a.a(new s80.e("product_recall - " + gandalfProductRecallComponent.getText(), null, s80.d.WARNING, "page"));
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, GandalfProductRecallComponent gandalfProductRecallComponent, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, gandalfProductRecallComponent, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void n(o4.m mVar, final String str, final v4.r1 r1Var, final String str2, final LocalDateTime localDateTime, final z30.a<l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        LocalDateTime localDateTime2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-297269047);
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(r1Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            localDateTime2 = localDateTime;
            i13 |= interfaceC3901qJ.G(localDateTime2) ? 16384 : 8192;
        } else {
            localDateTime2 = localDateTime;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 131072 : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i13) != 74898, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-297269047, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ProductRecallComposable (ProductRecallComposable.kt:87)");
            }
            e.c cVarI = o4.e.INSTANCE.i();
            j.f fVarR = t2.j.f70622a.r(l6.i.j(16));
            float f11 = 10;
            o4.m mVarA = s4.f.a(mVar4, b3.g.c(l6.i.j(f11)));
            boolean z11 = (i13 & 458752) == 131072;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.o4
                    @Override // z30.a
                    public final Object invoke() {
                        return s4.o(onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVar5 = mVar4;
            o4.m mVarN = t2.e3.n(n2.p.h(ee0.l0.l(mVarA, (z30.a) objE), l6.i.j(1), ce0.a.j(), b3.g.c(l6.i.j(f11))), l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            i(t2.t3.e(t2.u3.f70811a, o4.m.INSTANCE, 1.0f, false, 2, null), str, r1Var, str2, false, localDateTime2, interfaceC3901qJ, (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 24576 | (i13 & 896) | (i13 & 7168) | ((i13 << 3) & 458752), 0);
            interfaceC3901qJ = interfaceC3901qJ;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, interfaceC3901qJ, 6), null, null, ce0.a.B(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.p4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s4.p(mVar3, str, r1Var, str2, localDateTime, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(o4.m mVar, String str, v4.r1 r1Var, String str2, LocalDateTime localDateTime, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(mVar, str, r1Var, str2, localDateTime, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
