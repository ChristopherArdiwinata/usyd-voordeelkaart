package dz;

import android.content.Context;
import android.util.Base64;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: GandalfUIMessageHtmlTemplate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJU\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ldz/f;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", OTUXParamsKeys.OT_UX_FONT_NAME, "", "fontRes", "a", "(Landroid/content/Context;Ljava/lang/String;I)Ljava/lang/String;", "message", OTUXParamsKeys.OT_UX_TEXT_COLOR, "fontFamily", OTUXParamsKeys.OT_UX_FONT_SIZE, "customFontRes", "customFontName", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f24610a = new f();

    private f() {
    }

    private final String a(Context context, String fontName, int fontRes) {
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(fontRes);
            s.h(inputStreamOpenRawResource, "openRawResource(...)");
            byte[] bArrC = v30.a.c(inputStreamOpenRawResource);
            inputStreamOpenRawResource.close();
            String strEncodeToString = Base64.encodeToString(bArrC, 2);
            String str = r.F(fontName, ".ttf", true) ? "truetype" : "opentype";
            return r.n("\n            @font-face {\n                font-family: '" + fontName + "';\n                src: url(data:font/" + str + ";base64," + strEncodeToString + ") format('" + str + "');\n            }\n            ");
        } catch (Exception unused) {
            return "";
        }
    }

    public final String b(Context context, String message, String textColor, String fontFamily, String fontSize, Integer customFontRes, String customFontName) {
        String strA;
        s.i(context, "context");
        s.i(textColor, "textColor");
        s.i(fontFamily, "fontFamily");
        s.i(fontSize, "fontSize");
        if (message != null) {
            if (customFontRes != null && customFontName != null) {
                try {
                    strA = customFontName.length() == 0 ? "" : f24610a.a(context, customFontName, customFontRes.intValue());
                } catch (Exception unused) {
                }
            }
            return r.P(r.P(r.P(r.P(r.P("<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n    <title>Styled Page</title>\n    <style>\n        {{FONT_FACE_PLACEHOLDER}}\n        \n        html, body {\n            background-color: transparent;\n            color: {{COLOR_PLACEHOLDER}};\n            font-size: {{FONT_SIZE_PLACEHOLDER}};\n            font-family: {{FONT_FAMILY_PLACEHOLDER}};\n            margin: 0;\n            padding: 0;\n            overflow: hidden;\n            user-select: none;\n        }\n        div {\n            user-select: none;\n            overflow: hidden;\n        }\n        a {\n            color: {{COLOR_PLACEHOLDER}};\n            user-select: none;\n        }\n    </style>\n</head>\n<body>\n<div>\n    {{DETAIL_PLACEHOLDER}}\n</div>\n</body>\n</html>", "{{FONT_FACE_PLACEHOLDER}}", strA, false, 4, null), "{{COLOR_PLACEHOLDER}}", textColor, false, 4, null), "{{FONT_FAMILY_PLACEHOLDER}}", fontFamily, false, 4, null), "{{FONT_SIZE_PLACEHOLDER}}", fontSize, false, 4, null), "{{DETAIL_PLACEHOLDER}}", message, false, 4, null);
        }
        return null;
    }
}
