package y5;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: StaticLayoutFactory.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jß\u0001\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0003\u0010\u0013\u001a\u00020\b2\b\b\u0003\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Ly5/e0;", "", "<init>", "()V", "", "text", "Landroid/text/TextPaint;", "paint", "", OTUXParamsKeys.OT_UX_WIDTH, "start", "end", "Landroid/text/TextDirectionHeuristic;", "textDir", "Landroid/text/Layout$Alignment;", "alignment", "maxLines", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "ellipsizedWidth", "", "lineSpacingMultiplier", "lineSpacingExtra", "justificationMode", "", "includePadding", "useFallbackLineSpacing", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "", "leftIndents", "rightIndents", "Landroid/text/StaticLayout;", "a", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IFFIZZIIII[I[I)Landroid/text/StaticLayout;", "layout", "c", "(Landroid/text/StaticLayout;Z)Z", "Ly5/f0;", "b", "Ly5/f0;", "delegate", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f89929a = new e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final f0 delegate = new y();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f89931c = 8;

    private e0() {
    }

    public static /* synthetic */ StaticLayout b(e0 e0Var, CharSequence charSequence, TextPaint textPaint, int i11, int i12, int i13, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i14, TextUtils.TruncateAt truncateAt, int i15, float f11, float f12, int i16, boolean z11, boolean z12, int i17, int i18, int i19, int i21, int[] iArr, int[] iArr2, int i22, Object obj) {
        int[] iArr3;
        e0 e0Var2;
        CharSequence charSequence2;
        TextPaint textPaint2;
        int i23;
        int i24 = (i22 & 8) != 0 ? 0 : i12;
        int length = (i22 & 16) != 0 ? charSequence.length() : i13;
        TextDirectionHeuristic textDirectionHeuristicB = (i22 & 32) != 0 ? p.f89993a.b() : textDirectionHeuristic;
        Layout.Alignment alignmentA = (i22 & 64) != 0 ? p.f89993a.a() : alignment;
        int i25 = (i22 & 128) != 0 ? Integer.MAX_VALUE : i14;
        TextUtils.TruncateAt truncateAt2 = (i22 & 256) != 0 ? null : truncateAt;
        int i26 = (i22 & 512) != 0 ? i11 : i15;
        float f13 = (i22 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? 1.0f : f11;
        float f14 = (i22 & 2048) != 0 ? 0.0f : f12;
        int i27 = (i22 & 4096) != 0 ? 0 : i16;
        boolean z13 = (i22 & 8192) != 0 ? false : z11;
        boolean z14 = (i22 & 16384) != 0 ? true : z12;
        int i28 = (32768 & i22) != 0 ? 0 : i17;
        int i29 = (65536 & i22) != 0 ? 0 : i18;
        int i31 = (131072 & i22) != 0 ? 0 : i19;
        int i32 = (262144 & i22) != 0 ? 0 : i21;
        int[] iArr4 = (524288 & i22) != 0 ? null : iArr;
        if ((i22 & 1048576) != 0) {
            iArr3 = null;
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i23 = i11;
            e0Var2 = e0Var;
        } else {
            iArr3 = iArr2;
            e0Var2 = e0Var;
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i23 = i11;
        }
        return e0Var2.a(charSequence2, textPaint2, i23, i24, length, textDirectionHeuristicB, alignmentA, i25, truncateAt2, i26, f13, f14, i27, z13, z14, i28, i29, i31, i32, iArr4, iArr3);
    }

    public final StaticLayout a(CharSequence text, TextPaint paint, int width, int start, int end, TextDirectionHeuristic textDir, Layout.Alignment alignment, int maxLines, TextUtils.TruncateAt ellipsize, int ellipsizedWidth, float lineSpacingMultiplier, float lineSpacingExtra, int justificationMode, boolean includePadding, boolean useFallbackLineSpacing, int breakStrategy, int lineBreakStyle, int lineBreakWordStyle, int hyphenationFrequency, int[] leftIndents, int[] rightIndents) {
        return delegate.a(new g0(text, start, end, paint, width, textDir, alignment, maxLines, ellipsize, ellipsizedWidth, lineSpacingMultiplier, lineSpacingExtra, justificationMode, includePadding, useFallbackLineSpacing, breakStrategy, lineBreakStyle, lineBreakWordStyle, hyphenationFrequency, leftIndents, rightIndents));
    }

    public final boolean c(StaticLayout layout, boolean useFallbackLineSpacing) {
        return delegate.b(layout, useFallbackLineSpacing);
    }
}
