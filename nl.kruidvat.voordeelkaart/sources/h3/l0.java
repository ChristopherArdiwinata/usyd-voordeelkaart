package h3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010#\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017R$\u0010*\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lh3/l0;", "Landroidx/compose/ui/window/u;", "popupPositionProvider", "<init>", "(Landroidx/compose/ui/window/u;)V", "Ll6/q;", "anchorBounds", "Ll6/s;", "windowSize", "Ll6/u;", "layoutDirection", "popupContentSize", "Ll6/o;", "a", "(Ll6/q;JLl6/u;J)J", "Landroidx/compose/ui/window/u;", "getPopupPositionProvider", "()Landroidx/compose/ui/window/u;", "b", "Ll6/s;", "getPreviousWindowSize-bOM6tXw", "()Ll6/s;", "setPreviousWindowSize-fhxjrPA", "(Ll6/s;)V", "previousWindowSize", "c", "Ll6/u;", "getPreviousLayoutDirection", "()Ll6/u;", "setPreviousLayoutDirection", "(Ll6/u;)V", "previousLayoutDirection", "d", "getPreviousPopupContentSize-bOM6tXw", "setPreviousPopupContentSize-fhxjrPA", "previousPopupContentSize", "e", "Ll6/o;", "getPreviousPosition-JyOPPKE", "()Ll6/o;", "setPreviousPosition-fg0MpWk", "(Ll6/o;)V", "previousPosition", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class l0 implements androidx.compose.ui.window.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final androidx.compose.ui.window.u popupPositionProvider;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l6.s previousWindowSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private l6.u previousLayoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l6.s previousPopupContentSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private l6.o previousPosition;

    public l0(androidx.compose.ui.window.u uVar) {
        this.popupPositionProvider = uVar;
    }

    @Override // androidx.compose.ui.window.u
    public long a(l6.q anchorBounds, long windowSize, l6.u layoutDirection, long popupContentSize) {
        l6.o oVar = this.previousPosition;
        if (oVar != null) {
            l6.s sVar = this.previousWindowSize;
            if ((sVar == null ? false : l6.s.e(sVar.getPackedValue(), windowSize)) && this.previousLayoutDirection == layoutDirection) {
                l6.s sVar2 = this.previousPopupContentSize;
                if (sVar2 != null ? l6.s.e(sVar2.getPackedValue(), popupContentSize) : false) {
                    return oVar.getPackedValue();
                }
            }
        }
        long jA = this.popupPositionProvider.a(anchorBounds, windowSize, layoutDirection, popupContentSize);
        this.previousWindowSize = l6.s.b(windowSize);
        this.previousLayoutDirection = layoutDirection;
        this.previousPopupContentSize = l6.s.b(popupContentSize);
        this.previousPosition = l6.o.c(jA);
        return jA;
    }
}
