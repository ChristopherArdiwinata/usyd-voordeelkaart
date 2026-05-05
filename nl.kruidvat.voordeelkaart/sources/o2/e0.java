package o2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import v4.t1;

/* JADX INFO: compiled from: ContextMenuUi.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a#\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\r\u001a\u00020\u000b*\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u000b*\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u000b*\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lo2/j;", "b", "(Lz3/q;I)Lo2/j;", "", "backgroundStyleId", "foregroundStyleId", "a", "(IILz3/q;I)Lo2/j;", "Landroid/content/Context;", "resId", "attrId", "Lv4/r1;", "defaultColor", "e", "(Landroid/content/Context;IIJ)J", "Landroid/content/res/ColorStateList;", "f", "(Landroid/content/Context;II)Landroid/content/res/ColorStateList;", "d", "(Landroid/content/res/ColorStateList;J)J", "c", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 {
    public static final ContextMenuColors a(int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        if (C3804c0.m()) {
            C3804c0.q(1689505294, i13, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:41)");
        }
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        Object obj = (Configuration) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.c());
        boolean zX = interfaceC3901q.X(obj) | interfaceC3901q.X(context);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            long jE = e(context, i11, android.R.attr.colorBackground, d0.v().getBackgroundColor());
            ColorStateList colorStateListF = f(context, i12, android.R.attr.textColorPrimary);
            long jD = d(colorStateListF, d0.v().getTextColor());
            long jC = c(colorStateListF, d0.v().getDisabledTextColor());
            Object contextMenuColors = new ContextMenuColors(jE, jD, jD, jC, jC, null);
            interfaceC3901q.w(contextMenuColors);
            objE = contextMenuColors;
        }
        ContextMenuColors contextMenuColors2 = (ContextMenuColors) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return contextMenuColors2;
    }

    public static final ContextMenuColors b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1428061410, i11, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:32)");
        }
        ContextMenuColors contextMenuColorsA = a(android.R.style.Widget.PopupMenu, android.R.style.TextAppearance.Widget.PopupMenu.Large, interfaceC3901q, 54);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return contextMenuColorsA;
    }

    private static final long c(ColorStateList colorStateList, long j11) {
        int iJ = t1.j(j11);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iJ)) : null;
        return (numValueOf == null || numValueOf.intValue() == iJ) ? j11 : t1.b(numValueOf.intValue());
    }

    private static final long d(ColorStateList colorStateList, long j11) {
        int iJ = t1.j(j11);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{android.R.attr.state_enabled}, iJ)) : null;
        return (numValueOf == null || numValueOf.intValue() == iJ) ? j11 : t1.b(numValueOf.intValue());
    }

    private static final long e(Context context, int i11, int i12, long j11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, new int[]{i12});
        int iJ = t1.j(j11);
        int color = typedArrayObtainStyledAttributes.getColor(0, iJ);
        typedArrayObtainStyledAttributes.recycle();
        return color == iJ ? j11 : t1.b(color);
    }

    private static final ColorStateList f(Context context, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, new int[]{i12});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }
}
