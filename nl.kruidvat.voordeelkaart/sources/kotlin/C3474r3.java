package kotlin;

import b40.a;
import com.adyen.threeds2.R;
import f40.k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.collections.r0;
import l30.j0;
import l6.i;
import n5.e0;
import n5.h;
import o4.m;
import z30.l;

/* JADX INFO: renamed from: v3.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0017\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lv3/r3;", "Lo4/m$c;", "Ln5/h;", "Ln5/e0;", "<init>", "()V", "", "sizePx", "Ll5/s1;", "placeable", "Ll30/j0;", "c3", "(ILl5/s1;)V", "", "Ll5/a;", "a3", "()Ljava/util/Map;", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "Ljava/util/Map;", "alignmentLinesCache", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3474r3 extends m.c implements h, e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Map<AbstractC2370a, Integer> alignmentLinesCache;

    private final Map<AbstractC2370a, Integer> a3() {
        Map<AbstractC2370a, Integer> map = this.alignmentLinesCache;
        if (map != null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(2);
        this.alignmentLinesCache = linkedHashMap;
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b3(int i11, AbstractC2444s1 abstractC2444s1, int i12, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, a.e((i11 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2.0f), a.e((i12 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2.0f), 0.0f, 4, null);
        return j0.f45804a;
    }

    private final void c3(int sizePx, AbstractC2444s1 placeable) {
        Map<AbstractC2370a, Integer> mapA3 = a3();
        mapA3.put(C3279e3.f(), Integer.valueOf(k.f(Math.round((sizePx - placeable.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2.0f), 0)));
        mapA3.put(C3279e3.g(), Integer.valueOf(k.f(Math.round((sizePx - placeable.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2.0f), 0)));
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        float f11 = 0;
        float fJ = i.j(k.e(((i) n5.i.a(this, C3279e3.e())).getValue(), i.j(f11)));
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        boolean z11 = getIsAttached() && !Float.isNaN(fJ) && i.i(fJ, i.j(f11)) > 0;
        int iO0 = Float.isNaN(fJ) ? 0 : interfaceC2461x0.O0(fJ);
        final int iMax = z11 ? Math.max(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), iO0) : abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        final int iMax2 = z11 ? Math.max(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iO0) : abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        if (z11) {
            c3(iO0, abstractC2444s1N0);
        }
        Map<AbstractC2370a, Integer> mapI = this.alignmentLinesCache;
        if (mapI == null) {
            mapI = r0.i();
        }
        return interfaceC2461x0.R0(iMax, iMax2, mapI, new l() { // from class: v3.q3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3474r3.b3(iMax, abstractC2444s1N0, iMax2, (AbstractC2444s1.a) obj);
            }
        });
    }
}
