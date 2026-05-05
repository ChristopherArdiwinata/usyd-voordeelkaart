package o4;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import l30.j0;
import n5.e0;
import o4.m;

/* JADX INFO: renamed from: o4.u, reason: from toString */
/* JADX INFO: compiled from: ZIndexModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Lo4/u;", "Ln5/e0;", "Lo4/m$c;", "", "zIndex", "<init>", "(F)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "", "toString", "()Ljava/lang/String;", "p", "F", "Z2", "()F", "a3", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ZIndexModifier extends m.c implements e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private float zIndex;

    /* JADX INFO: renamed from: o4.u$a */
    /* JADX INFO: compiled from: ZIndexModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f56144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ZIndexModifier f56145c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC2444s1 abstractC2444s1, ZIndexModifier zIndexModifier) {
            super(1);
            this.f56144b = abstractC2444s1;
            this.f56145c = zIndexModifier;
        }

        public final void a(AbstractC2444s1.a aVar) {
            aVar.v(this.f56144b, 0, 0, this.f56145c.getZIndex());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    public ZIndexModifier(float f11) {
        this.zIndex = f11;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    public final void a3(float f11) {
        this.zIndex = f11;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC2444s1N0, this), 4, null);
    }

    public String toString() {
        return "ZIndexModifier(zIndex=" + this.zIndex + ')';
    }
}
