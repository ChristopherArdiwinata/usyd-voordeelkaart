package u;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n.BannerData;
import s.m;
import s.o;
import s.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\f\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0014\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0010\u001a!\u0010\u001a\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001b\u001a5\u0010!\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b!\u0010\"\u001a#\u0010%\u001a\u00020\u0003*\u00020\u00002\u0006\u0010$\u001a\u00020#2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b%\u0010&\u001a;\u0010+\u001a\u00020\u0003*\u00020\u00002\u0006\u0010(\u001a\u00020'2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,\u001a5\u0010+\u001a\u00020\u0003*\u00020\u00002\u0006\u0010(\u001a\u00020'2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010-\u001a\u00020)2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b+\u0010.\u001a\u001b\u00100\u001a\u00020\u0003*\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b0\u0010\u0010\u001a\u001b\u00102\u001a\u00020\u0003*\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b2\u0010\u0010¨\u00063"}, d2 = {"Landroid/widget/TextView;", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "globalUIProperty", "Ll30/j0;", "applyLinkUnderline", "(Landroid/widget/TextView;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;)V", "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;", "buttonProperty", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "applyTextPropertyFromButtonRules", "(Landroid/widget/TextView;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)V", "html", "renderHtmlText", "(Landroid/widget/TextView;Ljava/lang/String;)V", "text", "", "visibility", "setAdditionalDescText", "(Landroid/widget/TextView;Ljava/lang/String;I)V", "actionDescription", "setCustomActionDescriptionForLink", "layoutDirection", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "setGravity", "(Landroid/widget/TextView;II)V", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/LinkProperty;", "linkProperty", "otGlobalUIProperty", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "bannerData", "setLinkViewProperty", "(Landroid/widget/TextView;Lcom/onetrust/otpublishers/headless/UI/UIProperty/LinkProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)V", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/FontProperty;", "titleFontProperty", "setOTTypeFace", "(Landroid/widget/TextView;Lcom/onetrust/otpublishers/headless/UI/UIProperty/FontProperty;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)V", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "titleProperty", "", "applyingText", "setProperty", "(Landroid/widget/TextView;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Z)V", "isTitle", "(Landroid/widget/TextView;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Ljava/lang/String;ZLcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;)V", "alignment", "setTextAlignmentIfNotNullOrEmpty", "size", "setTextSizeIfNotNullOrEmpty", "OTPublishersHeadlessSDK_release"}, k = 2, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final void a(TextView textView, String str) {
        s.i(textView, "<this>");
        if (str == null || str.length() == 0) {
            OTLogger.a(3, "UIUtils", "renderHtmlText called with 'null' text content.");
            return;
        }
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str == null ? "" : str).matches()) {
            textView.setText(str);
            return;
        }
        OTLogger.a(3, "UIUtils", "Rendering html content");
        Context context = textView.getContext();
        s.h(context, "context");
        s.i(str, "<this>");
        s.i(context, "context");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        s.h(spannedFromHtml, "{\n        Html.fromHtml(…M_HTML_MODE_LEGACY)\n    }");
        SpannableStringBuilder strBuilder = new SpannableStringBuilder(spannedFromHtml);
        URLSpan[] urls = (URLSpan[]) strBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        s.h(urls, "urls");
        for (URLSpan span : urls) {
            s.h(span, "span");
            s.i(context, "context");
            s.i(strBuilder, "strBuilder");
            s.i(span, "span");
            strBuilder.setSpan(new b(context, span), strBuilder.getSpanStart(span), strBuilder.getSpanEnd(span), strBuilder.getSpanFlags(span));
            strBuilder.removeSpan(span);
        }
        textView.setText(strBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void b(TextView textView, s.c titleProperty, String str, OTConfiguration oTConfiguration, boolean z11, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            oTConfiguration = null;
        }
        boolean z12 = true;
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        s.i(textView, "<this>");
        s.i(titleProperty, "titleProperty");
        m mVar = titleProperty.f66728a;
        s.h(mVar, "titleProperty.fontProperty");
        d(textView, mVar, oTConfiguration);
        h(textView, mVar.f66789b);
        if (z11) {
            textView.setText(titleProperty.f66732e);
        }
        String str2 = titleProperty.f66730c;
        if (str2 != null && str2.length() != 0) {
            z12 = false;
        }
        String str3 = z12 ? null : str2;
        if (str3 != null) {
            str = str3;
        }
        textView.setTextColor(Color.parseColor(str));
        g(textView, titleProperty.f66729b);
    }

    public static final void c(TextView textView, s.c titleProperty, String str, boolean z11, OTConfiguration oTConfiguration) {
        s.i(textView, "<this>");
        s.i(titleProperty, "titleProperty");
        m mVar = titleProperty.f66728a;
        s.h(mVar, "titleProperty.fontProperty");
        d(textView, mVar, oTConfiguration);
        h(textView, mVar.f66789b);
        g(textView, titleProperty.f66729b);
        if (str != null && str.length() != 0) {
            textView.setTextColor(Color.parseColor(str));
        }
        ViewCompat.k0(textView, z11);
    }

    public static final void d(TextView textView, m titleFontProperty, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        s.i(textView, "<this>");
        s.i(titleFontProperty, "titleFontProperty");
        String str = titleFontProperty.f66791d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = titleFontProperty.f66790c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        String str2 = titleFontProperty.f66788a;
        textView.setTypeface((str2 == null || str2.length() == 0) ? Typeface.create(textView.getTypeface(), style) : Typeface.create(titleFontProperty.f66788a, style));
    }

    public static final void e(TextView textView, o linkProperty, v vVar, BannerData bannerData, OTConfiguration oTConfiguration) {
        s.i(textView, "<this>");
        s.i(linkProperty, "linkProperty");
        s.i(bannerData, "bannerData");
        s.c textProperty = linkProperty.f66793a;
        s.h(textProperty, "linkProperty.linkTextProperty");
        String linkColor = bannerData.bannerLinksTextColor;
        if (linkColor == null) {
            linkColor = "";
        }
        s.i(textProperty, "textProperty");
        s.i(linkColor, "linkColor");
        String str = textProperty.f66730c;
        boolean z11 = true;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            String str2 = vVar != null ? vVar.f66839b : null;
            if (str2 != null && str2.length() != 0) {
                z11 = false;
            }
            String str3 = z11 ? null : str2;
            if (str3 != null) {
                linkColor = str3;
            }
        } else {
            linkColor = str;
        }
        c(textView, textProperty, linkColor, false, oTConfiguration);
        f(textView, vVar);
    }

    public static final void f(TextView textView, v vVar) {
        s.i(textView, "<this>");
        if (vVar == null || vVar.f66838a) {
            textView.setPaintFlags(textView.getPaintFlags() | 8);
        }
    }

    public static final void g(TextView textView, String str) {
        s.i(textView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        Context context = textView.getContext();
        s.h(context, "context");
        s.i(context, "<this>");
        if ((context.getApplicationInfo().flags & 4194304) != 0) {
            textView.setTextAlignment(Integer.parseInt(str));
            return;
        }
        int layoutDirection = textView.getContext().getResources().getConfiguration().getLayoutDirection();
        int i11 = Integer.parseInt(str);
        s.i(textView, "<this>");
        int i12 = 8388613;
        int i13 = 8388611;
        if (layoutDirection != 1) {
            i13 = 8388613;
            i12 = 8388611;
        }
        if (i11 == 2) {
            textView.setGravity(3);
            return;
        }
        if (i11 == 3) {
            textView.setGravity(5);
            return;
        }
        if (i11 == 4) {
            textView.setGravity(1);
        } else if (i11 == 5) {
            textView.setGravity(i12);
        } else {
            if (i11 != 6) {
                return;
            }
            textView.setGravity(i13);
        }
    }

    public static final void h(TextView textView, String str) {
        s.i(textView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str));
    }
}
