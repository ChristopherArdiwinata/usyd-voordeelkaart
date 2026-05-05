package k8;

import android.os.Build;
import android.text.ParcelableSpan;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.C1920h;
import kotlin.C1942o0;
import kotlin.C1961w0;
import kotlin.EnumC1951r0;
import kotlin.InsertedViewInfo;
import kotlin.Metadata;
import kotlin.TranslationContext;
import l6.w;
import q8.EmittableText;
import q8.TextStyle;
import q8.d;
import r8.FixedColorProvider;
import r8.ResourceColorProvider;
import v4.t1;

/* JADX INFO: compiled from: TextTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "Lq8/a;", "element", "Ll30/j0;", "c", "(Landroid/widget/RemoteViews;Lf8/m1;Lq8/a;)V", "", "resId", "", "text", "Lq8/i;", "style", "maxLines", "verticalTextGravity", "a", "(Landroid/widget/RemoteViews;Lf8/m1;ILjava/lang/String;Lq8/i;II)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final void a(RemoteViews remoteViews, TranslationContext translationContext, int i11, String str, TextStyle textStyle, int i12, int i13) {
        if (i12 != Integer.MAX_VALUE) {
            androidx.core.widget.l.s(remoteViews, i11, i12);
        }
        if (textStyle == null) {
            remoteViews.setTextViewText(i11, str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        int length = spannableString.length();
        w fontSize = textStyle.getFontSize();
        if (fontSize != null) {
            long packedValue = fontSize.getPackedValue();
            if (!w.j(packedValue)) {
                throw new IllegalArgumentException("Only Sp is currently supported for font sizes");
            }
            remoteViews.setTextViewTextSize(i11, 2, w.h(packedValue));
        }
        ArrayList arrayList = new ArrayList();
        textStyle.g();
        textStyle.d();
        q8.d fontWeight = textStyle.getFontWeight();
        if (fontWeight != null) {
            int value = fontWeight.getValue();
            d.Companion companion = q8.d.INSTANCE;
            arrayList.add(new TextAppearanceSpan(translationContext.getContext(), q8.d.f(value, companion.a()) ? C1961w0.f28276a : q8.d.f(value, companion.b()) ? C1961w0.f28277b : C1961w0.f28278c));
        }
        textStyle.b();
        textStyle.f();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            spannableString.setSpan((ParcelableSpan) it.next(), 0, length, 17);
        }
        remoteViews.setTextViewText(i11, spannableString);
        r8.a color = textStyle.getColor();
        if (color instanceof FixedColorProvider) {
            remoteViews.setTextColor(i11, t1.j(((FixedColorProvider) color).getColor()));
            return;
        }
        if (color instanceof ResourceColorProvider) {
            if (Build.VERSION.SDK_INT >= 31) {
                androidx.core.widget.l.u(remoteViews, i11, ((ResourceColorProvider) color).getResId());
                return;
            } else {
                remoteViews.setTextColor(i11, t1.j(color.a(translationContext.getContext())));
                return;
            }
        }
        if (!(color instanceof l8.b)) {
            Log.w("GlanceAppWidget", "Unexpected text color: " + color);
            return;
        }
        if (Build.VERSION.SDK_INT < 31) {
            remoteViews.setTextColor(i11, t1.j(color.a(translationContext.getContext())));
        } else {
            l8.b bVar = (l8.b) color;
            androidx.core.widget.l.t(remoteViews, i11, t1.j(bVar.b()), t1.j(bVar.c()));
        }
    }

    public static /* synthetic */ void b(RemoteViews remoteViews, TranslationContext translationContext, int i11, String str, TextStyle textStyle, int i12, int i13, int i14, Object obj) {
        if ((i14 & 32) != 0) {
            i13 = 48;
        }
        a(remoteViews, translationContext, i11, str, textStyle, i12, i13);
    }

    public static final void c(RemoteViews remoteViews, TranslationContext translationContext, EmittableText emittableText) {
        InsertedViewInfo insertedViewInfoD = C1942o0.d(remoteViews, translationContext, EnumC1951r0.Text, emittableText.getModifier());
        b(remoteViews, translationContext, insertedViewInfoD.getMainViewId(), emittableText.getText(), emittableText.getStyle(), emittableText.getMaxLines(), 0, 32, null);
        C1920h.e(translationContext, remoteViews, emittableText.getModifier(), insertedViewInfoD);
    }
}
