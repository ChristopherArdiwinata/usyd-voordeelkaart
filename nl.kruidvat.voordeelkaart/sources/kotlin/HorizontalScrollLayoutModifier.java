package kotlin;

import c6.TransformedText;
import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2407j0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.c;
import l6.u;
import z30.a;
import z30.l;

/* JADX INFO: renamed from: c3.x2, reason: from toString */
/* JADX INFO: compiled from: TextFieldScroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lc3/x2;", "Ll5/j0;", "Lc3/r5;", "scrollerPosition", "", "cursorOffset", "Lc6/c1;", "transformedText", "Lkotlin/Function0;", "Lc3/y5;", "textLayoutResultProvider", "<init>", "(Lc3/r5;ILc6/c1;Lz30/a;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lc3/r5;", "getScrollerPosition", "()Lc3/r5;", "e", "I", "getCursorOffset", "f", "Lc6/c1;", "getTransformedText", "()Lc6/c1;", "g", "Lz30/a;", "getTextLayoutResultProvider", "()Lz30/a;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class HorizontalScrollLayoutModifier implements InterfaceC2407j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final r5 scrollerPosition;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int cursorOffset;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final TransformedText transformedText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final a<y5> textLayoutResultProvider;

    public HorizontalScrollLayoutModifier(r5 r5Var, int i11, TransformedText transformedText, a<y5> aVar) {
        this.scrollerPosition = r5Var;
        this.cursorOffset = i11;
        this.transformedText = transformedText;
        this.textLayoutResultProvider = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b(HorizontalScrollLayoutModifier horizontalScrollLayoutModifier, InterfaceC2461x0 interfaceC2461x0, AbstractC2444s1 abstractC2444s1, int i11, AbstractC2444s1.a aVar) {
        int i12 = horizontalScrollLayoutModifier.cursorOffset;
        TransformedText transformedText = horizontalScrollLayoutModifier.transformedText;
        y5 y5VarInvoke = horizontalScrollLayoutModifier.textLayoutResultProvider.invoke();
        horizontalScrollLayoutModifier.scrollerPosition.o(EnumC2622y1.Horizontal, l5.e(aVar, i12, transformedText, y5VarInvoke != null ? y5VarInvoke.getValue() : null, interfaceC2461x0.getLayoutDirection() == u.Rtl, abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), i11, abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        AbstractC2444s1.a.M(aVar, abstractC2444s1, Math.round(-horizontalScrollLayoutModifier.scrollerPosition.h()), 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC2407j0
    public InterfaceC2458w0 d(final InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        long j12;
        if (interfaceC2451u0.m0(c.k(j11)) < c.l(j11)) {
            j12 = j11;
        } else {
            j12 = j11;
            j11 = c.d(j12, 0, Integer.MAX_VALUE, 0, 0, 13, null);
        }
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        final int iMin = Math.min(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), c.l(j12));
        return InterfaceC2461x0.U1(interfaceC2461x0, iMin, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new l() { // from class: c3.w2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return HorizontalScrollLayoutModifier.b(this.f12092a, interfaceC2461x0, abstractC2444s1N0, iMin, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HorizontalScrollLayoutModifier)) {
            return false;
        }
        HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = (HorizontalScrollLayoutModifier) other;
        return s.e(this.scrollerPosition, horizontalScrollLayoutModifier.scrollerPosition) && this.cursorOffset == horizontalScrollLayoutModifier.cursorOffset && s.e(this.transformedText, horizontalScrollLayoutModifier.transformedText) && s.e(this.textLayoutResultProvider, horizontalScrollLayoutModifier.textLayoutResultProvider);
    }

    public int hashCode() {
        return (((((this.scrollerPosition.hashCode() * 31) + Integer.hashCode(this.cursorOffset)) * 31) + this.transformedText.hashCode()) * 31) + this.textLayoutResultProvider.hashCode();
    }

    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.scrollerPosition + ", cursorOffset=" + this.cursorOffset + ", transformedText=" + this.transformedText + ", textLayoutResultProvider=" + this.textLayoutResultProvider + ')';
    }
}
