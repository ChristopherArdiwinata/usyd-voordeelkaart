package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfIconComponent;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfQuickLinksComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3830f5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PromoShortcutComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a?\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a[\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfQuickLinksComponent;", "component", "", "creativeSlotPrefix", "Lkotlin/Function1;", "Ll30/j0;", "onClick", "l", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfQuickLinksComponent;Ljava/lang/String;Lz30/l;Lz3/q;II)V", "text", "imageUrl", "Lz4/c;", "painterImage", "Ll5/l;", "contentScale", "Ll6/i;", "imageSize", "Lkotlin/Function0;", "h", "(Ljava/lang/String;Lo4/m;Ljava/lang/String;Lz4/c;Ll5/l;FLz30/a;Lz3/q;II)V", "", "isVisible", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x5 {

    /* JADX INFO: compiled from: PromoShortcutComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.PromoShortcutComposableKt$PromoShortcutComposable$2$1$1$1$1", f = "PromoShortcutComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f53950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ GandalfIconLinkComponent f53951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GandalfQuickLinksComponent f53952d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f53953e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f53954f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, GandalfIconLinkComponent gandalfIconLinkComponent, GandalfQuickLinksComponent gandalfQuickLinksComponent, int i11, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53950b = str;
            this.f53951c = gandalfIconLinkComponent;
            this.f53952d = gandalfQuickLinksComponent;
            this.f53953e = i11;
            this.f53954f = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f53950b, this.f53951c, this.f53952d, this.f53953e, this.f53954f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53949a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a aVar = d80.a.f23479a;
            String strC = aVar.c(this.f53950b);
            String name = this.f53951c.getName();
            if (name == null) {
                name = this.f53952d.getName();
            }
            String str = name;
            int i11 = this.f53953e;
            String str2 = this.f53954f;
            GandalfIconComponent icon = this.f53951c.getIcon();
            aVar.m(strC, str, i11, str2, aVar.a(icon != null ? icon.getImage() : null));
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final java.lang.String r62, o4.m r63, java.lang.String r64, z4.c r65, kotlin.InterfaceC2414l r66, float r67, final z30.a<l30.j0> r68, kotlin.InterfaceC3901q r69, final int r70, final int r71) {
        /*
            Method dump skipped, instruction units count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.x5.h(java.lang.String, o4.m, java.lang.String, z4.c, l5.l, float, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        u5.g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(String str, o4.m mVar, String str2, z4.c cVar, InterfaceC2414l interfaceC2414l, float f11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(str, mVar, str2, cVar, interfaceC2414l, f11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(o4.m r16, final com.ovolab.aswgandalf.model.GandalfQuickLinksComponent r17, java.lang.String r18, final z30.l<? super java.lang.String, l30.j0> r19, kotlin.InterfaceC3901q r20, final int r21, final int r22) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.x5.l(o4.m, com.ovolab.aswgandalf.model.GandalfQuickLinksComponent, java.lang.String, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final l30.j0 m(GandalfQuickLinksComponent gandalfQuickLinksComponent, List list, final String str, final z30.l lVar, t2.p1 p1Var, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        int i13;
        Object aVar;
        Object obj;
        String str2;
        int i14;
        int i15;
        GandalfQuickLinksComponent gandalfQuickLinksComponent2;
        GandalfImage image;
        GandalfQuickLinksComponent gandalfQuickLinksComponent3 = gandalfQuickLinksComponent;
        String str3 = str;
        t2.p1 FlowRow = p1Var;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(FlowRow, "$this$FlowRow");
        int i16 = 2;
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q2.X(FlowRow) ? 4 : 2);
        } else {
            i12 = i11;
        }
        int i17 = 0;
        if (interfaceC3901q2.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-222535906, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.PromoShortcutComposable.<anonymous>.<anonymous> (PromoShortcutComposable.kt:62)");
            }
            InterfaceC3830f5 interfaceC3830f5 = null;
            c7.f(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), gandalfQuickLinksComponent3.getTitle(), null, v4.r1.j(ce0.a.u0()), null, null, interfaceC3901q2, 3078, 52);
            Iterator it = list.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    kotlin.collections.u.x();
                }
                final GandalfIconLinkComponent gandalfIconLinkComponent = (GandalfIconLinkComponent) next;
                String localizedUrl = gandalfIconLinkComponent.getLocalizedUrl();
                if (localizedUrl == null) {
                    localizedUrl = gandalfIconLinkComponent.getUrlLink();
                }
                Object objE = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    objE = C3886n5.e(Boolean.FALSE, interfaceC3830f5, i16, interfaceC3830f5);
                    interfaceC3901q2.w(objE);
                }
                final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
                boolean zN = n(interfaceC3848i2);
                boolean zX = interfaceC3901q2.X(localizedUrl) | interfaceC3901q2.G(gandalfIconLinkComponent) | interfaceC3901q2.G(gandalfQuickLinksComponent3) | interfaceC3901q2.d(i18) | interfaceC3901q2.X(str3);
                Object objE2 = interfaceC3901q2.E();
                if (zX || objE2 == companion.a()) {
                    Object obj2 = interfaceC3830f5;
                    i13 = i18;
                    obj = obj2;
                    str2 = localizedUrl;
                    i14 = i17;
                    i15 = 2;
                    aVar = new a(str2, gandalfIconLinkComponent, gandalfQuickLinksComponent3, i13, str3, null);
                    gandalfQuickLinksComponent2 = gandalfQuickLinksComponent3;
                    interfaceC3901q2.w(aVar);
                } else {
                    obj = interfaceC3830f5;
                    i15 = 2;
                    i13 = i18;
                    aVar = objE2;
                    str2 = localizedUrl;
                    i14 = i17;
                    gandalfQuickLinksComponent2 = gandalfQuickLinksComponent3;
                }
                e7.b(zN, (z30.p) aVar, interfaceC3901q2, i14);
                GandalfIconComponent icon = gandalfIconLinkComponent.getIcon();
                Object url = (icon == null || (image = icon.getImage()) == null) ? obj : image.getUrl();
                Object obj3 = url == null ? "" : url;
                String linkName = gandalfIconLinkComponent.getLinkName();
                String str4 = linkName == null ? "" : linkName;
                final String str5 = str2;
                final int i21 = i13;
                Iterator it2 = it;
                o4.m mVarE = t2.t3.e(FlowRow, o4.m.INSTANCE, 0.5f, false, 2, null);
                Object objE3 = interfaceC3901q2.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.s5
                        @Override // z30.l
                        public final Object invoke(Object obj4) {
                            return x5.p(interfaceC3848i2, ((Boolean) obj4).booleanValue());
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                o4.m mVarV = ee0.l0.v(mVarE, 50, null, (z30.l) objE3, 2, null);
                boolean zX2 = interfaceC3901q2.X(str5) | interfaceC3901q2.G(gandalfIconLinkComponent) | interfaceC3901q2.G(gandalfQuickLinksComponent2) | interfaceC3901q2.d(i21) | interfaceC3901q2.X(str) | interfaceC3901q2.X(lVar);
                Object objE4 = interfaceC3901q2.E();
                if (zX2 || objE4 == companion.a()) {
                    final GandalfQuickLinksComponent gandalfQuickLinksComponent4 = gandalfQuickLinksComponent2;
                    z30.a aVar2 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.t5
                        @Override // z30.a
                        public final Object invoke() {
                            return x5.q(str5, gandalfIconLinkComponent, gandalfQuickLinksComponent4, i21, str, lVar);
                        }
                    };
                    interfaceC3901q2.w(aVar2);
                    objE4 = aVar2;
                }
                h(str4, mVarV, obj3, null, null, 0.0f, (z30.a) objE4, interfaceC3901q2, 0, 56);
                gandalfQuickLinksComponent3 = gandalfQuickLinksComponent;
                str3 = str;
                FlowRow = p1Var;
                interfaceC3901q2 = interfaceC3901q;
                it = it2;
                i18 = i19;
                i17 = 0;
                i16 = i15;
                interfaceC3830f5 = null;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean n(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void o(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        o(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(String str, GandalfIconLinkComponent gandalfIconLinkComponent, GandalfQuickLinksComponent gandalfQuickLinksComponent, int i11, String str2, z30.l lVar) {
        if (str != null) {
            d80.a aVar = d80.a.f23479a;
            String strC = aVar.c(str);
            String name = gandalfIconLinkComponent.getName();
            if (name == null) {
                name = gandalfQuickLinksComponent.getName();
            }
            GandalfIconComponent icon = gandalfIconLinkComponent.getIcon();
            aVar.k(strC, name, i11, str2, aVar.a(icon != null ? icon.getImage() : null));
            lVar.invoke(str);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(o4.m mVar, GandalfQuickLinksComponent gandalfQuickLinksComponent, String str, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, gandalfQuickLinksComponent, str, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
