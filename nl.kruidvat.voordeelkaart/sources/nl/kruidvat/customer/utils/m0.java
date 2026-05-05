package nl.kruidvat.customer.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.Spanned;
import android.webkit.CookieManager;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.google.zxing.WriterException;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.EnumMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lnl/kruidvat/customer/utils/m0;", "", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: nl.kruidvat.customer.utils.m0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u0011J!\u0010\u001f\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lnl/kruidvat/customer/utils/m0$a;", "", "<init>", "()V", "", "contents", "", "f", "(Ljava/lang/CharSequence;)Ljava/lang/String;", "html", "Landroid/text/Spanned;", "c", "(Ljava/lang/String;)Landroid/text/Spanned;", "Landroid/content/Context;", "context", "Ll30/j0;", "a", "(Landroid/content/Context;)V", "stringName", "d", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/zxing/a;", "format", "", "img_width", "img_height", "Landroid/graphics/Bitmap;", "b", "(Ljava/lang/String;Lcom/google/zxing/a;II)Landroid/graphics/Bitmap;", "e", "phoneNumber", "g", "(Landroid/content/Context;Ljava/lang/String;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String f(CharSequence contents) {
            for (int i11 = 0; i11 < contents.length(); i11++) {
                if (contents.charAt(i11) > 255) {
                    return Constants.ENCODING;
                }
            }
            return null;
        }

        public final void a(Context context) {
            CookieManager.getInstance().removeAllCookies(null);
            CookieManager.getInstance().flush();
        }

        public final Bitmap b(String contents, com.google.zxing.a format, int img_width, int img_height) throws WriterException {
            EnumMap enumMap;
            if (contents == null) {
                return null;
            }
            String strF = f(contents);
            if (strF != null) {
                EnumMap enumMap2 = new EnumMap(com.google.zxing.c.class);
                enumMap2.put(com.google.zxing.c.CHARACTER_SET, strF);
                enumMap = enumMap2;
            } else {
                enumMap = null;
            }
            try {
                gy.b bVarA = new com.google.zxing.d().a(contents, format, img_width, img_height, enumMap);
                kotlin.jvm.internal.s.f(bVarA);
                int i11 = bVarA.i();
                int iE = bVarA.e();
                int[] iArr = new int[i11 * iE];
                for (int i12 = 0; i12 < iE; i12++) {
                    int i13 = i12 * i11;
                    for (int i14 = 0; i14 < i11; i14++) {
                        iArr[i13 + i14] = bVarA.d(i14, i12) ? -16777216 : -1;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, iE, Bitmap.Config.ARGB_8888);
                kotlin.jvm.internal.s.h(bitmapCreateBitmap, "createBitmap(...)");
                bitmapCreateBitmap.setPixels(iArr, 0, i11, 0, 0, i11, iE);
                return bitmapCreateBitmap;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final Spanned c(String html) {
            if (html != null) {
                return m7.b.a(x60.r.P(x60.r.P(html, "</td>", "</td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;", false, 4, null), "</tr>", "</tr><br/>", false, 4, null), 0);
            }
            return null;
        }

        public final String d(Context context, String stringName) {
            kotlin.jvm.internal.s.i(context, "context");
            int identifier = context.getResources().getIdentifier(stringName, "string", context.getPackageName());
            if (identifier == 0) {
                return null;
            }
            return context.getString(identifier);
        }

        public final void e(Context context) {
            kotlin.jvm.internal.s.i(context, "context");
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            intent.addFlags(WXVideoFileObject.FILE_SIZE_LIMIT);
            intent.addFlags(8388608);
            context.startActivity(intent);
        }

        public final void g(Context context, String phoneNumber) {
            if (phoneNumber == null) {
                return;
            }
            Intent intent = new Intent("android.intent.action.DIAL", Uri.fromParts("tel", phoneNumber, null));
            if (context != null) {
                try {
                    context.startActivity(intent);
                } catch (Exception unused) {
                }
            }
        }

        private Companion() {
        }
    }
}
