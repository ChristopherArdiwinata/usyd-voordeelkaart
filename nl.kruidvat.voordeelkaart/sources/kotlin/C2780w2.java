package kotlin;

import b40.a;
import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import l30.j0;
import l6.l;
import n5.e0;
import n5.h;
import n5.i;
import o4.m;

/* JADX INFO: renamed from: p3.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lp3/w2;", "Lo4/m$c;", "Ln5/h;", "Ln5/e0;", "<init>", "()V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2780w2 extends m.c implements h, e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f60771p = m.c.f56071o;

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a3(int i11, AbstractC2444s1 abstractC2444s1, int i12, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, a.e((i11 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2.0f), a.e((i12 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2.0f), 0.0f, 4, null);
        return j0.f45804a;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        boolean z11 = getIsAttached() && ((Boolean) i.a(this, C2743q2.d())).booleanValue();
        long j12 = C2743q2.f60676c;
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        final int iMax = z11 ? Math.max(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), interfaceC2461x0.O0(l.j(j12))) : abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        final int iMax2 = z11 ? Math.max(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), interfaceC2461x0.O0(l.i(j12))) : abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        return InterfaceC2461x0.U1(interfaceC2461x0, iMax, iMax2, null, new z30.l() { // from class: p3.v2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2780w2.a3(iMax, abstractC2444s1N0, iMax2, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }
}
