package xc0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVUtils;
import x5.TextStyle;
import x5.u3;
import x5.v3;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\t\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "image", "c", "(Ljava/lang/String;Lz3/q;I)Ljava/lang/String;", "", "texts", "Lx5/b4;", "style", "Ll6/i;", "a", "(Ljava/util/List;Lx5/b4;Lz3/q;I)F", "text", "b", "(Ljava/lang/String;Lx5/b4;Lz3/q;I)F", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x1 {
    public static final float a(List<String> texts, TextStyle style, InterfaceC3901q interfaceC3901q, int i11) {
        float value;
        kotlin.jvm.internal.s.i(texts, "texts");
        kotlin.jvm.internal.s.i(style, "style");
        if (C3804c0.m()) {
            C3804c0.q(-1002621851, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.measureMultipleTextWidth (Utils.kt:21)");
        }
        if (texts.isEmpty()) {
            interfaceC3901q.Y(-1904881665);
            interfaceC3901q.R();
            value = l6.i.INSTANCE.c();
        } else {
            interfaceC3901q.Y(-1904844589);
            Iterator<T> it = texts.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            String str = (String) it.next();
            int i12 = i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            l6.i iVarD = l6.i.d(b(str, style, interfaceC3901q, i12));
            while (it.hasNext()) {
                l6.i iVarD2 = l6.i.d(b((String) it.next(), style, interfaceC3901q, i12));
                if (iVarD.compareTo(iVarD2) < 0) {
                    iVarD = iVarD2;
                }
            }
            value = iVarD.getValue();
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return value;
    }

    public static final float b(String text, TextStyle style, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(text, "text");
        kotlin.jvm.internal.s.i(style, "style");
        if (C3804c0.m()) {
            C3804c0.q(1429896514, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.measureTextWidth (Utils.kt:31)");
        }
        float fI1 = ((l6.e) interfaceC3901q.Q(androidx.compose.ui.platform.c1.h())).I1((int) (u3.b(v3.a(0, interfaceC3901q, 0, 1), text, style, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize() >> 32));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fI1;
    }

    public static final String c(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(462717925, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.rememberImageUrl (Utils.kt:12)");
        }
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(str)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = KVUtils.b(context, str);
            interfaceC3901q.w(objE);
        }
        String str2 = (String) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return str2;
    }
}
