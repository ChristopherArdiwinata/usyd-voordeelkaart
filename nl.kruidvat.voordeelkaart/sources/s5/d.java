package s5;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ResourceResolutionException;
import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.xmlpull.v1.XmlPullParserException;
import s5.c;
import v4.f3;
import x60.r;
import z4.BitmapPainter;

/* JADX INFO: compiled from: PainterResources.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "id", "Lz4/c;", "c", "(ILz3/q;I)Lz4/c;", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "changingConfigurations", "La5/d;", "b", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILz3/q;I)La5/d;", "", "path", "Lv4/f3;", "a", "(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Lv4/f3;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    private static final f3 a(CharSequence charSequence, Resources resources, int i11) {
        try {
            return b.a(f3.INSTANCE, resources, i11);
        } catch (Exception e11) {
            throw new ResourceResolutionException("Error attempting to load resource: " + ((Object) charSequence), e11);
        }
    }

    private static final a5.d b(Resources.Theme theme, Resources resources, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) throws XmlPullParserException, IOException {
        if (C3804c0.m()) {
            C3804c0.q(21855625, i13, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:87)");
        }
        c cVar = (c) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.e());
        c.Key key = new c.Key(theme, i11);
        c.ImageVectorEntry imageVectorEntryB = cVar.b(key);
        if (imageVectorEntryB == null) {
            XmlResourceParser xml = resources.getXml(i11);
            if (!s.e(b5.c.j(xml).getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            imageVectorEntryB = g.a(theme, resources, xml, i12);
            cVar.d(key, imageVectorEntryB);
        }
        a5.d imageVector = imageVectorEntryB.getImageVector();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return imageVector;
    }

    public static final z4.c c(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        z4.c cVarG;
        if (C3804c0.m()) {
            C3804c0.q(473971343, i12, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:56)");
        }
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        Resources resources = (Resources) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.g());
        TypedValue typedValueB = ((e) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.f())).b(resources, i11);
        CharSequence charSequence = typedValueB.string;
        boolean z11 = true;
        if (charSequence == null || !r.f0(charSequence, ".xml", false, 2, null)) {
            interfaceC3901q.Y(-1771643000);
            Object theme = context.getTheme();
            boolean zX = interfaceC3901q.X(charSequence);
            if ((((i12 & 14) ^ 6) <= 4 || !interfaceC3901q.d(i11)) && (i12 & 6) != 4) {
                z11 = false;
            }
            boolean zX2 = interfaceC3901q.X(theme) | zX | z11;
            Object objE = interfaceC3901q.E();
            if (zX2 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = a(charSequence, resources, i11);
                interfaceC3901q.w(objE);
            }
            BitmapPainter bitmapPainter = new BitmapPainter((f3) objE, 0L, 0L, 6, null);
            interfaceC3901q.R();
            cVarG = bitmapPainter;
        } else {
            interfaceC3901q.Y(-1771798434);
            cVarG = a5.r.g(b(context.getTheme(), resources, i11, typedValueB.changingConfigurations, interfaceC3901q, (i12 << 6) & 896), interfaceC3901q, 0);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return cVarG;
    }
}
