package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.c;
import n5.e0;
import o4.m;
import z30.q;

/* JADX INFO: renamed from: l5.k0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: LayoutModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R:\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Ll5/k0;", "Ln5/e0;", "Lo4/m$c;", "Lkotlin/Function3;", "Ll5/x0;", "Ll5/u0;", "Ll6/c;", "Ll5/w0;", "measureBlock", "<init>", "(Lz30/q;)V", "measurable", "constraints", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "", "toString", "()Ljava/lang/String;", "p", "Lz30/q;", "getMeasureBlock", "()Lz30/q;", "Z2", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class LayoutModifierImpl extends m.c implements e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private q<? super InterfaceC2461x0, ? super InterfaceC2451u0, ? super c, ? extends InterfaceC2458w0> measureBlock;

    public LayoutModifierImpl(q<? super InterfaceC2461x0, ? super InterfaceC2451u0, ? super c, ? extends InterfaceC2458w0> qVar) {
        this.measureBlock = qVar;
    }

    public final void Z2(q<? super InterfaceC2461x0, ? super InterfaceC2451u0, ? super c, ? extends InterfaceC2458w0> qVar) {
        this.measureBlock = qVar;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        return this.measureBlock.invoke(interfaceC2461x0, interfaceC2451u0, c.a(j11));
    }

    public String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.measureBlock + ')';
    }
}
