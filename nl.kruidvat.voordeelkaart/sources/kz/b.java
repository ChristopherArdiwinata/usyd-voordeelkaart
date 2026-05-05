package kz;

import android.graphics.Color;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCategoryFeatureComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;
import v4.r1;
import v4.t1;

/* JADX INFO: compiled from: CategoryFeatureMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCategoryFeatureComponent;", "Lsz/b;", "b", "(Lcom/ovolab/aswgandalf/model/GandalfCategoryFeatureComponent;)Lsz/b;", "", "code", "Lv4/r1;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfCategoryFeatureComponent;Ljava/lang/String;)Lv4/r1;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    private static final r1 a(GandalfCategoryFeatureComponent gandalfCategoryFeatureComponent, String str) {
        try {
            s.f(str);
            return r1.j(t1.b(Color.parseColor(str)));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final sz.b b(GandalfCategoryFeatureComponent gandalfCategoryFeatureComponent) {
        s.i(gandalfCategoryFeatureComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = iz.k.a(gandalfCategoryFeatureComponent);
        String category = gandalfCategoryFeatureComponent.getCategory();
        String categoryUrl = gandalfCategoryFeatureComponent.getCategoryUrl();
        GandalfImage media = gandalfCategoryFeatureComponent.getMedia();
        return new sz.b(gandalfUIComponentPropertiesA, category, categoryUrl, media != null ? jz.d.a(media) : null, gandalfCategoryFeatureComponent.getUrlLink(), a(gandalfCategoryFeatureComponent, gandalfCategoryFeatureComponent.getBackgroundColor()), a(gandalfCategoryFeatureComponent, gandalfCategoryFeatureComponent.getHeaderColor()), null);
    }
}
